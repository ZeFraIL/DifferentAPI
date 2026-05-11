# 1. General Information
- **Class Name:** `MapPickerActivity`
- **Type:** Activity
- **Purpose:** Opens a map (`osmdroid`) to let the user pick a location. It tries to center the map on the user's current GPS location initially.
- **Interaction:** Returns the picked latitude and longitude to the calling fragment.

# 3. Class Methods
### Method name: `centerMapOnUserLocation`
- **What it does:** Uses `FusedLocationProviderClient` to find where the phone is and moves the map "camera" to that spot. Requires GPS permissions.

# 5. Interface Interaction (UI)
- **Elements:** `MapView` (The map itself), `Button` (to confirm the center point).

# 8. Simplified explanation
**Explanation in simple words:**
`MapPickerActivity` is a "Digital Map". It opens a globe, finds your current "blue dot" (GPS position), and lets you move the map until a crosshair is over the place you want to search. When you click "Confirm", it tells the app exactly where that spot is on the planet.
