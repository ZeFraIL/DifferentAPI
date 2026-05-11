# 1. General Information
- **Class Name:** `RickAndMortyFragment`
- **Type:** Fragment
- **Purpose:** Displays information and a picture of a random character from the "Rick and Morty" show.
- **Interaction:** Communicates with `rickandmortyapi.com`.

# 3. Class Methods
### Method name: `fetchRandomCharacter`
- **What it does:**
    1. First, it asks the API for the total count of characters.
    2. Then, it picks a random ID between 1 and that total.
    3. Fetches the data for that specific ID.
    4. Downloads the character's image.
    5. Updates the UI with name, status, and species.

# 8. Simplified explanation
**Explanation in simple words:**
`RickAndMortyFragment` is like a "Character Generator". It pulls a random lever, and a character from the multiverse appears on your screen with their photo and bio.
