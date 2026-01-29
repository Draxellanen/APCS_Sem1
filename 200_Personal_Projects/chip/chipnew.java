import java.io.*;
import java.util.*;
import java.util.Random;
import java.util.Scanner;
    import java.awt.Desktop;
    import java.net.URI;
    import java.io.IOException;
    import java.net.URISyntaxException;

class chipnew{
    public static void main(String args[]) {
        boolean running = true;
    	ArrayList<String> chipframe1 = new ArrayList<String>();
        ArrayList<String> chipframe2 = new ArrayList<String>();
        ArrayList<String> chipframe3 = new ArrayList<String>();
        ArrayList<String> chipframe4 = new ArrayList<String>();
        ArrayList<String> chipframe5 = new ArrayList<String>();
        ArrayList<String> chipframe6 = new ArrayList<String>();
        File frame1 = new File("chipframe1.txt");
        File frame2 = new File("chipframe2.txt");
        File frame3 = new File("chipframe3.txt");
        File frame4 = new File("chipframe4.txt");
        File frame5 = new File("chipframe5.txt");
        File frame6 = new File("chipframe6.txt");
		try(Scanner fsc = new Scanner(frame1)){
			while(fsc.hasNextLine()){
				chipframe1.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
		try(Scanner fsc = new Scanner(frame2)){
			while(fsc.hasNextLine()){
				chipframe2.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
		try(Scanner fsc = new Scanner(frame3)){
			while(fsc.hasNextLine()){
				chipframe3.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
		try(Scanner fsc = new Scanner(frame4)){
			while(fsc.hasNextLine()){
				chipframe4.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
		try(Scanner fsc = new Scanner(frame5)){
			while(fsc.hasNextLine()){
				chipframe5.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
		try(Scanner fsc = new Scanner(frame6)){
			while(fsc.hasNextLine()){
				chipframe6.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
        Scanner input = new Scanner(System.in);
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
            System.out.println("CTRL Click this instead, then press enter: https://www.youtube.com/watch?v=QX43QTYyV-8");
            String buffer = input.nextLine();
        }
    
    
    
    
        while (running == true) {
            try(Scanner fsc = new Scanner(frame1)){
			while(fsc.hasNextLine()){
				System.out.println(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
		try(Scanner fsc = new Scanner(frame2)){
			while(fsc.hasNextLine()){
				System.out.println(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
		try(Scanner fsc = new Scanner(frame3)){
			while(fsc.hasNextLine()){
				System.out.println(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
		try(Scanner fsc = new Scanner(frame4)){
			while(fsc.hasNextLine()){
				System.out.println(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
		try(Scanner fsc = new Scanner(frame5)){
			while(fsc.hasNextLine()){
				System.out.println(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
		try(Scanner fsc = new Scanner(frame6)){
			while(fsc.hasNextLine()){
				System.out.println(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
		
        }

    }
}