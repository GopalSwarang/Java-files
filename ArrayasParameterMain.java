public class ArrayasParameterMain {

    public static void main(String[] args) {
        Book[] books = new Book[5];
        books[0] = new Book(); // Assuming default constructor exists
        books[1] = new Book("The old Man see", "Ernest Hemingway", 1050);
        books[2] = new Book("Two States", "Chetan Bhagat", 1205);
        books[3] = new Book("Java Projects", "Thomas", 1350);
        books[4] = new Book("Thinking in Java", "James", 1020);
        
        // Calling the method
        String[] authorNames = getAuthorNames(books);
        
        for(String authorName : authorNames) {
            // Added a null check just in case the default constructor leaves author null
            if(authorName != null) {
                System.out.println(authorName.toUpperCase());
            }
        }
    } // End of main method

    // This method must be OUTSIDE main, but INSIDE the class
    private static String[] getAuthorNames(Book[] booksCopy) {
        int arraySize = booksCopy.length;
        String[] authors = new String[arraySize];
        int index = 0;
        
        for(Book currentBook : booksCopy) {
            authors[index] = currentBook.getAuthor();
            index++;
        }
        return authors;
    }
}