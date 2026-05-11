# 1. General Information
- **Class Name:** `WeatherReport`
- **Type:** Activity
- **Purpose:** Fetches the weather forecast for tomorrow at 12:00 PM for a specific location. It can handle queries by city name or by GPS coordinates.
- **Interaction:** Uses OpenWeatherMap's 5-day/3-hour forecast API.

# 3. Class Methods
### Method name: `fetchWeather`
- **What it does:** Depending on the input type, it constructs the correct URL for either GPS or city search. It searches the long list of forecast results for the specific entry corresponding to tomorrow at noon.

# 8. Simplified explanation
**Explanation in simple words:**
`WeatherReport` is like a "Tomorrow's News" paper for the weather. It looks ahead in time and picks out the exact information for tomorrow at lunchtime so you can plan your day.
