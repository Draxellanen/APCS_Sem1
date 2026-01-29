/* 
    Lecture note example - Methods
*/

class LectureMethod{
    
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Numba 1:");
        int num1 = sc.nextInt();
        System.out.println("Numba 2:");
        int num2 = sc.nextInt();
        
        add(num1,num2);
	}
	
	public static int add(int a, int b) {
        // public; Access Modifier
        // static; Data Dependency 
        // int; Return Data Type (String, double, int, boolean, void)
        // add; Name
        // int a, int b; Parameters
        int sum = a + b;
        System.out.printn(sum);
        return;
    }
    
    public static int absvalue(int value) {
        if (value < 0) {
            return value * (-1);
        }
        else {
            return value;
        }
    }
    
    
}