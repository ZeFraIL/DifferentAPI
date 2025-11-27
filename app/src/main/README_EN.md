# Project Description: "DifferentAPI"

This project is a tutorial demonstrating how to fetch and use data from various internet services (APIs) in an Android application. Below is a description of each logical file in the project.

---

## Core Activities

### `Start.java`
*   **Purpose:** The application's start screen.
*   **Logic:** Plays the `api.mp4` video on launch. After the video finishes, it automatically navigates to the main navigation screen (`Junction.java`).

### `Junction.java`
*   **Purpose:** The main navigation hub of the application.
*   **Logic:** Displays an image divided into four invisible clickable areas. Each area corresponds to one of the four main sections of the app: `Education`, `Trips`, `FreeTime`, or `SomethingOriginal`.

### `Trips.java`, `Education.java`, `FreeTime.java`, `SomethingOriginal.java`
*   **Purpose:** Container screens for each of the four main sections.
*   **Logic:** Each of these activities contains a `Spinner` (dropdown list) that allows the user to select a feature within that section. When an item is selected, the activity loads and displays the corresponding **Fragment** in a dedicated area (`FrameLayout`).

---

## "Trips" Section

### `WeatherOptionsFragment.java` & `WeatherReport.java`
*   **Purpose:** Displaying the weather forecast for tomorrow.
*   **API:** Uses the **OpenWeatherMap API**.
*   **Logic:** `WeatherOptionsFragment` provides two buttons: "By Location Name" and "By GPS". `WeatherReport.java` receives the data (city or GPS coordinates), makes a network request using an API key, parses the JSON response to find tomorrow's forecast, and displays the temperature and weather description.

### `CurrencyConverterFragment.java`
*   **Purpose:** A currency converter.
*   **API:** Uses the **Frankfurter.app API** (no key required).
*   **Logic:** On first launch, it fetches a list of all available currencies to populate two spinners. When the "Convert" button is pressed, it makes a second API call with the amount and selected currencies, receives the result, and displays it.

### `AirportSearchFragment.java` & `AirportResultsActivity.java`
*   **Purpose:** Searching for airports in two cities.
*   **API:** Uses the **AeroDataBox API** (via RapidAPI).
*   **Logic:** `AirportSearchFragment` provides two input fields ("From" and "To"). `AirportResultsActivity` receives the city names, makes two **sequential** requests to the API (with a 1-second pause to respect the free tier rate limit), gets the lists of airports for each city, and displays them.

---

## "Education" Section

### `DictionarySearchFragment.java`
*   **Purpose:** An English dictionary.
*   **API:** Uses the **Free Dictionary API** (no key required).
*   **Logic:** Provides an input field for a word. On search, it queries the API, gets the word's definition and part of speech, and displays the result on the same screen.

### `ApodFragment.java`
*   **Purpose:** NASA's "Astronomy Picture of the Day".
*   **API:** Uses the **NASA APOD API**.
*   **Logic:** On button press, it queries the API with a key, gets the URL of the image, its title, and description. It then downloads the image and displays it with the text.

### `PeopleInSpaceFragment.java`
*   **Purpose:** Shows who is currently in space.
*   **API:** Uses the **Open Notify API** (no key required).
*   **Logic:** On button press, it queries the API, gets a JSON list of astronauts and their spacecraft (e.g., ISS), and displays this list.

### `HistoryFragment.java`
*   **Purpose:** "On This Day in History".
*   **API:** Uses the **Wikimedia API** (no key required).
*   **Logic:** On button press, it determines the current date, queries the API, and gets a list of significant events that occurred on this day in different years, then displays the list.

---

## "FreeTime" Section

### `BookSearchFragment.java` & `BookResultsActivity.java`
*   **Purpose:** Searching for free e-books by genre.
*   **API:** Uses the **Gutendex API** (no key required).
*   **Logic:** `BookSearchFragment` provides an input for a genre. `BookResultsActivity` queries the API and displays a list of books (title and author) using a `RecyclerView`. Clicking a book opens its HTML version in the phone's browser.

### `PlacesSearchFragment.java`, `PlacesResultsActivity.java`, `MapPickerActivity.java`
*   **Purpose:** Finding nearby places of interest.
*   **API:** Uses the **Geoapify API**.
*   **Logic:** `PlacesSearchFragment` lets the user select a search radius and category. It then launches `MapPickerActivity`, which shows an interactive **OpenStreetMap**. The user picks a point on the map. `PlacesResultsActivity` receives the coordinates, queries the Geoapify API, and displays a list of found places, their addresses, and distances.

---

## "SomethingOriginal" Section

### `QuoteFragment.java`
*   **Purpose:** A random inspirational quote generator.
*   **API:** Uses the **DummyJSON API** (no key required).
*   **Logic:** On button press, it queries the API, gets a random quote and its author, and displays it.

### `JokeFragment.java`
*   **Purpose:** A random joke generator with language selection.
*   **API:** Uses **JokeAPI** (no key required).
*   **Logic:** Lets the user select a language. On button press, it queries the API, gets a joke (handling both single- and two-part jokes), and displays it.

### `RickAndMortyFragment.java`
*   **Purpose:** A random character generator from "Rick and Morty".
*   **API:** Uses **The Rick and Morty API** (no key required).
*   **Logic:** On button press, it makes a first request to find out the total number of characters, generates a random ID in that range, and makes a second request to get the character by that ID. It then downloads the character's image and displays it with their info (name, status, species).