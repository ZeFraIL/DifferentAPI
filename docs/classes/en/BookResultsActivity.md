# 1. General Information
- **Class Name:** `BookResultsActivity`
- **Type:** Activity
- **Purpose:** Fetches a list of free books from the Gutendex (Project Gutenberg) API based on a genre and displays them in a list.
- **Interaction:** Receives genre from `BookSearchFragment`. Uses `BookAdapter` to show items. Opens web browser on click.

# 3. Class Methods
### Method name: `fetchBooks`
- **What it does:** Searches for books on `gutendex.com`. It filters only those that have an HTML version for easy reading.

### Method name: `onItemClick`
- **What it does:** When the user taps a book, this method opens the book's URL in the phone's web browser.

# 8. Simplified explanation
**Explanation in simple words:**
`BookResultsActivity` is like the "Search Results" page. It takes your request, goes to the big digital library, and brings back a list of books you can read for free. If you see something you like, you tap it, and it "opens" the book for you in your browser.
