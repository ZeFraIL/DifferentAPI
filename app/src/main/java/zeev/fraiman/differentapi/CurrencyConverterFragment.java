package zeev.fraiman.differentapi;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CurrencyConverterFragment extends Fragment {

    private Spinner fromCurrencySpinner, toCurrencySpinner;
    private EditText amountEditText;
    private TextView resultTextView;
    private Button convertButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_currency_converter, container, false);

        fromCurrencySpinner = view.findViewById(R.id.from_currency_spinner);
        toCurrencySpinner = view.findViewById(R.id.to_currency_spinner);
        amountEditText = view.findViewById(R.id.amount_to_convert);
        resultTextView = view.findViewById(R.id.conversion_result);
        convertButton = view.findViewById(R.id.convert_button);

        fetchCurrencies();

        convertButton.setOnClickListener(v -> performConversion());

        return view;
    }

    private void fetchCurrencies() {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                URL url = new URL("https://api.frankfurter.app/currencies");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String response = in.readLine();
                in.close();

                JSONObject json = new JSONObject(response);
                Iterator<String> keys = json.keys();
                ArrayList<String> currencies = new ArrayList<>();
                while(keys.hasNext()) {
                    currencies.add(keys.next());
                }
                Collections.sort(currencies);

                handler.post(() -> {
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, currencies);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    fromCurrencySpinner.setAdapter(adapter);
                    toCurrencySpinner.setAdapter(adapter);
                });

            } catch (Exception e) {
                handler.post(() -> Toast.makeText(getContext(), "Error fetching currencies: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });
    }

    private void performConversion() {
        String fromCurrency = fromCurrencySpinner.getSelectedItem().toString();
        String toCurrency = toCurrencySpinner.getSelectedItem().toString();
        String amountStr = amountEditText.getText().toString();

        if (amountStr.isEmpty()) {
            Toast.makeText(getContext(), "Please enter an amount", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                String apiUrl = String.format("https://api.frankfurter.app/latest?amount=%f&from=%s&to=%s", amount, fromCurrency, toCurrency);
                URL url = new URL(apiUrl);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String response = in.readLine();
                in.close();

                JSONObject json = new JSONObject(response);
                JSONObject rates = json.getJSONObject("rates");
                double convertedAmount = rates.getDouble(toCurrency);

                handler.post(() -> {
                    resultTextView.setText(String.format(Locale.US, "%.2f %s", convertedAmount, toCurrency));
                });

            } catch (Exception e) {
                handler.post(() -> Toast.makeText(getContext(), "Conversion failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });
    }
}
