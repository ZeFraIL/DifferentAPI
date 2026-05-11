# 1. General Information
- **Class Name:** `BookAdapter`
- **Type:** Adapter (RecyclerView Adapter)
- **Purpose:** To bridge the gap between a list of `Book` objects and a `RecyclerView` (a scrolling list on the screen). It tells Android how to draw each book in the list.
- **Interaction:** Used by `BookResultsActivity` to display the search results.

# 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `books` | `List<Book>` | The data source (list of books to show). | Throughout the class |
| `listener` | `OnItemClickListener` | Callback to handle clicks on list items. | `onBindViewHolder()` |

# 3. Class Methods
### Method name: `onCreateViewHolder`
- **Type:** `public`
- **Return value:** `BookViewHolder`
- **What does it do:** Creates a new visual "container" (the row layout) for a book when the list needs one.

### Method name: `onBindViewHolder`
- **Type:** `public`
- **Return value:** `void`
- **What does it do:** Takes a specific `Book` from the list and "binds" its data (title, author) to the text fields in the visual container.

### Method name: `getItemCount`
- **Type:** `public`
- **Return value:** `int`
- **What does it do:** Tells the list how many books are there in total.

# 4. Lifecycle
N/A.

# 5. Interface Interaction (UI)
- **Layout:** Uses `list_item_book.xml`.
- **Handling:** Sets a click listener on each row.

# 6. Interaction with other components
- **RecyclerView:** Part of the standard Android scrolling list mechanism.
- **Interface:** Defines `OnItemClickListener` to notify the activity when a book is tapped.

# 7. General logic
The adapter works like a factory line. It creates empty "boxes" (`ViewHolder`), fills them with book info, and hands them to the screen to be displayed.

# 8. Simplified explanation
**Explanation in simple words:**
`BookAdapter` is like a translator. The app has a list of books in "computer language" (objects), but the screen only understands "visual language" (pixels/text). The adapter takes one book at a time, translates its info into a visual block, and hands it to the screen.
