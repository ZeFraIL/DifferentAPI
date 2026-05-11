# 1. General Information
- **Class Name:** `AirportResultsActivity`
- **Type:** Activity
- **Purpose:** Fetches airport information for two cities using the "Aerodatabox" API. It performs two sequential requests to avoid hitting API rate limits.
- **Interaction:** Uses `X-RapidAPI-Key` for authentication.

# 3. Class Methods
### Method name: `fetchAllAirportsSequentially`
- **What it does:** This method ensures that the two network requests (one for the origin city and one for the destination) are not sent too fast. It uses `Thread.sleep(1100)` to wait for 1.1 seconds between requests, as the API allows only one request per second.

# 8. Simplified explanation
**Explanation in simple words:**
`AirportResultsActivity` is like a "Flight Information Screen". It takes the two cities you named and looks up all the airports they have. Because the data provider is a bit slow, it waits a second between checking the first city and the second city to make sure it doesn't get "shouted at" (blocked) for asking too quickly.
