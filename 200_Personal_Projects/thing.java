import java.util.Random;
import java.util.Scanner;
    import java.awt.Desktop;
    import java.net.URI;
    import java.io.IOException;
    import java.net.URISyntaxException;

class thing{
    public static void main(String args[]) {

        
   if (Desktop.isDesktopSupported()) {
            try {
                Desktop desktop = Desktop.getDesktop();
                String urlString = "https://www.youtube.com/watch?v=QX43QTYyV-8";
                URI uri = new URI(urlString); // moved inside try block
                desktop.browse(uri);
            } catch (IOException e) {
                System.err.println("Error opening URL: " + e.getMessage());
            } catch (URISyntaxException e) {
                System.err.println("Invalid URL syntax: " + e.getMessage());
            }
        } else {
            System.out.println("Desktop API is not supported on this platform.");
        }
		
		
		
    }
}