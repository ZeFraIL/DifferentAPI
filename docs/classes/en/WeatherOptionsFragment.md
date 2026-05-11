# 1. General Information
- **Class Name:** `WeatherOptionsFragment`
- **Type:** Fragment
- **Purpose:** Provides the user with different ways to check the weather: by entering a city name (for forecast or detailed info) or by using their current GPS location.
- **Interaction:** Uses `FusedLocationProviderClient` for GPS and starts `WeatherReport` or `DetailedWeatherActivity`.

# 3. Class Methods
### Method name: `getCurrentLocation`
- **What it does:** Asks the phone for its last known GPS coordinates. If successful, it sends these coordinates as a query to the weather report activity.

# 8. Simplified explanation
**Explanation in simple words:**
`WeatherOptionsFragment` is like a "Weather Hub". It asks you: "Do you want to know about a specific city, or should I just check where you are standing right now using GPS?". Once you decide, it passes that information to the right "weather expert" screen.
