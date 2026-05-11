# 1. General Information
- **Class Name:** `Book`
- **Type:** Normal Class (Data Model)
- **Purpose:** To represent a single book in the application's memory. It acts as a "container" for book details like title, author, and a URL for reading.
- **Interaction:** Used by `BookResultsActivity` to store search results and by `BookAdapter` to display them.

# 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `title` | `String` | Stores the name of the book. | Constructor, `getTitle()` |
| `author` | `String` | Stores the creator of the book. | Constructor, `getAuthor()` |
| `readUrl` | `String` | Link to the online version of the book. | Constructor, `getReadUrl()` |

# 3. Class Methods
### Method name: `Book` (Constructor)
- **Type:** `public`
- **Return value:** New instance of `Book`.
- **Parameters:** Title, Author, readUrl.
- **What does it do:** Assigns the incoming values to the class fields.

### Getters: `getTitle`, `getAuthor`, `getReadUrl`
- **Type:** `public`
- **Return value:** `String`
- **What they do:** Return the value of the respective private variable.

# 4. Lifecycle
N/A (Not an Activity or Fragment).

# 5. Interface Interaction (UI)
Does not interact directly with UI, but its data is shown by the `BookAdapter`.

# 6. Interaction with other components
Used as a data type in lists (e.g., `List<Book>`).

# 7. General logic
This is a "POJO" (Plain Old Java Object). It just holds data so it can be passed around easily between different parts of the app.

# 8. Simplified explanation
**Explanation in simple words:**
`Book` is like an index card in a library. On the front, it has the title and author written down. On the back, it has the shelf location (URL). Instead of carrying a whole physical book through the code, we just pass this small card around.
