# 1. General Information
- **Class Name:** `PlacesResultsActivity`
- **Type:** Activity
- **Purpose:** Uses the Geoapify API to find and display places of interest (restaurants, museums, etc.) within a certain radius of a chosen map coordinate.
- **Interaction:** Receives location and category data from `PlacesSearchFragment`. Shows a details dialog when a place is clicked.

# 3. Class Methods
### Method name: `fetchPlaces`
- **What it does:** Sends a request to `api.geoapify.com` with coordinates, category, and radius. Parses the "features" list to extract place names and addresses.

### Method name: `onItemClick`
- **What it does:** Shows an `AlertDialog` with the full address and distance for the selected place.

# 8. Simplified explanation
**Explanation in simple words:**
`PlacesResultsActivity` is like a "Radar". It scans the area you chose on the map and looks for the things you asked for (like parks). It then lists everything it found. If you click on a name in the list, it pops up a small window with the full address and exactly how many meters you'd have to walk.
