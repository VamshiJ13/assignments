package language.basics;

public class DebugProgram {
/*
 * Breakpoints : Ass a breakpoint by double clicking on the left margin next to a line number
 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int i =1;
       System.out.println("Step 1: Program starts");
       System.out.println("Step 1: Preparing to execute next step");
       System.out.println("Step 3: Performing calculations");
       
       int j = i -1;
       System.out.println(i / j);
       System.out.println("Step 5: Program execution completed");
	}

}
