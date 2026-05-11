# 1. General Information
- **Class Name:** `PlacesSearchFragment`
- **Type:** Fragment
- **Purpose:** Allows the user to search for nearby places by choosing a location on a map, entering a radius (in meters), and selecting a category (e.g., Museum, Cafe).
- **Interaction:** Uses `ActivityResultLauncher` to get coordinates from `MapPickerActivity` and starts `PlacesResultsActivity`.

# 3. Class Methods
### Method name: `proceedWithSearch`
- **What it does:** Validates the radius input (1-10,000 meters) and starts the result activity with the selected parameters (lat, lon, radius, category).

# 8. Simplified explanation
**Explanation in simple words:**
`PlacesSearchFragment` is like a travel planner. You point at a place on a map, tell the planner how far you are willing to walk (radius), and what you are looking for (like a pizza place). It then prepares your request and sends it to the search engine.
