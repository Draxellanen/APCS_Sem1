import java.io.*;
import java.util.*;


class prescript {
	static ArrayList<String> location = new ArrayList<String>();
    static ArrayList<String> time = new ArrayList<String>();
    static ArrayList<String> task = new ArrayList<String>();
    static ArrayList<String> condition = new ArrayList<String>();
    
    
    public static void main(String[] args)  {
        populateTaskList();
        populateConditionList();
        populateTimeList();
        populateLocationList();
        String a = getLocation();
        String b = "";
        if (a.equals("In The Library")) {
        	b = getTask(7,1);
        }
        if (a.equals("In a WARP Train")) {
        	b = getTask(6,9);
        }
        if (a.equals("In Refraction Railway")) {
        	b = getTask(17,16);
        }
        if (a.equals("In Lobotomy Corporation Branch")) {
        	b = getTask(11,34);
        }
        if (a.equals("In an Unknown Reigon") || a.equals("In The City") || a.equals("In NITBS")) {
        	b = getTask(14,46);
        }
        String c = getCondition();
        String d = getTime();
        System.out.println(a + ", " + b + " " + c + " " + d);
        
        
        
        
    }
    
    private static void populateLocationList(){
		File f = new File("location.txt");
		try(Scanner fsc = new Scanner(f)){
			while(fsc.hasNextLine()){
				location.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
    }
    
    
    private static void populateTaskList(){
		File f = new File("tasks.txt");
		try(Scanner fsc = new Scanner(f)){
			while(fsc.hasNextLine()){
				task.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
	}
    
    private static void populateConditionList(){
		File f = new File("conditions.txt");
		try(Scanner fsc = new Scanner(f)){
			while(fsc.hasNextLine()){
				condition.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
	}
	
    private static void populateTimeList(){
		File f = new File("times.txt");
		try(Scanner fsc = new Scanner(f)){
			while(fsc.hasNextLine()){
				time.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
	}
	
	public static String getLocation(){
		populateLocationList();
		int rand = (int)(Math.random()*6);
		return location.get(rand);
	}
	
	public static String getTask(int a, int b){
		populateTaskList();
		int rand = (int)(Math.random()*a + b);
		return task.get(rand);
	}
	
	public static String getCondition(){
		populateConditionList();
		int rand = (int)(Math.random()*15);
		return condition.get(rand);
	}
	
	public static String getTime(){
		populateTimeList();
		int rand = (int)(Math.random()*10);
		return time.get(rand);
	}
}