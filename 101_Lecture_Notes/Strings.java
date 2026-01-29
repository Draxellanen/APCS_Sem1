class Strings{
    
    public static void main(String args[]) {
        // Strings have many methods
        String example = "Hello World!";
        example.length(); // Will return the length of 12
        
        example.equals(); // Will return true or false 
        
        example.indexOf("l"); // Will return the index of 3
        example.indexOf("World!"); // Will return the index of 7, the first letter of the word
        example.indexOf("Test"); // Will return -1, as the word is not found
        example.indexOf("l", 7); // Will return the index of 10, as it starts looking for l at index 7
        
        example.substring(4); // Will return "lo World!"
        example.substring(7,11); // Will return "World"
        
        
        
        
        
        
        
        
    }
}