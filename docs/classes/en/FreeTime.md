# 1. General Information
- **Class Name:** `FreeTime`
- **Type:** Activity
- **Purpose:** Manages tools for leisure and recreation, such as searching for books and finding nearby places of interest.
- **Interaction:** Swaps between `BookSearchFragment` and `PlacesSearchFragment`.

# 2. Variables (Class Fields)
Local variables for `Spinner` and `ArrayAdapter`.

# 3. Class Methods
### Method name: `onCreate`
- **Type:** `protected`
- **Return value:** `void`
- **What does it do:** Initializes the UI and manages the selection of leisure fragments.
- **When called:** User clicks "Free Time" in the main menu.

# 4. Lifecycle
Standard Activity lifecycle, handles UI setup in `onCreate`.

# 5. Interface Interaction (UI)
- **Elements:** Spinner for selection, FrameLayout for fragment hosting.

# 6. Interaction with other components
- **Fragments:** `BookSearchFragment`, `PlacesSearchFragment`.

# 7. General logic
Provides a container for fragments that help the user find ways to spend their free time, like reading or exploring locations.

# 8. Simplified explanation
**Explanation in simple words:**
`FreeTime` is like a "What should I do today?" assistant. It gives you two main options: "Stay home and read a book" or "Go out and see interesting places". You pick one, and it shows you the right tool for the job.
