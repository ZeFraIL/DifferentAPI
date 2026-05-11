# 1. General Information
- **Class Name:** `JokeFragment`
- **Type:** Fragment
- **Purpose:** Fetches a random joke from the "JokeAPI" in multiple languages (English, German, Spanish, French).
- **Interaction:** Hosted in `SomethingOriginal`.

# 3. Class Methods
### Method name: `fetchRandomJoke`
- **Type:** `private`
- **What does it do:** 
    1. Gets the selected language code from a Spinner.
    2. Opens a connection to `v2.jokeapi.dev`.
    3. Handles both "single" jokes and "two-part" (setup/delivery) jokes.
    4. Displays the joke on the screen.

# 7. General logic
Select language -> Click button -> Fetch JSON -> Display setup and punchline.

# 8. Simplified explanation
**Explanation in simple words:**
`JokeFragment` is like a multi-lingual comedian. You tell him which language you prefer, and he goes to his "joke book" (the API) to find something funny for you.
