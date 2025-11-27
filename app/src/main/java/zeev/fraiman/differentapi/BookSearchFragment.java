package zeev.fraiman.differentapi;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class BookSearchFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_book_search, container, false);

        EditText genreInput = view.findViewById(R.id.genre_input);
        Button searchButton = view.findViewById(R.id.search_books_button);

        searchButton.setOnClickListener(v -> {
            String genre = genreInput.getText().toString().trim();
            if (genre.isEmpty()) {
                Toast.makeText(getContext(), "Please enter a genre", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(getActivity(), BookResultsActivity.class);
            intent.putExtra("BOOK_GENRE", genre);
            startActivity(intent);
        });

        return view;
    }
}
