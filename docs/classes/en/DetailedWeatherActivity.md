# 1. General Information
- **Class Name:** `DetailedWeatherActivity`
- **Type:** Activity
- **Purpose:** Fetches and displays comprehensive weather data from "OpenWeatherMap", including wind speed, cloudiness, rain info, and sunrise/sunset times.
- **Interaction:** Uses `API_KEY` to talk to OpenWeatherMap servers.

# 3. Class Methods
### Method name: `fetchDetailedWeather`
- **What it does:** Downloads weather data in JSON format, parses advanced fields (wind, clouds, rain, sys), and also downloads the official weather icon (e.g., a sun or a cloud image).

### Method name: `formatTime`
- **What it does:** Converts "Unix time" (a long number of seconds) into a readable HH:mm:ss format for sunrise and sunset.

# 8. Simplified explanation
**Explanation in simple words:**
`DetailedWeatherActivity` is like a "Weather Scientist". Instead of just saying "It's cold", he tells you how fast the wind is blowing, how many clouds are in the sky, and exactly what time the sun will set tonight. He also shows you a picture of today's weather icon.
