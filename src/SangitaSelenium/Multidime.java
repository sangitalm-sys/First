package SangitaSelenium;

import org.testng.annotations.Test;


public class Multidime {
	@Test
	public void f1() {
	//public static void main(String[] args) {
		// TODO Auto-generated method stub
    int [][] studentArray = new int[2][3];
    studentArray[0][0]= 100;
    studentArray[1][1] = 200;
    studentArray[0][2]= 300;
    studentArray[1][0] = 400;
    System.out.println("From first array ="+studentArray[0][0]);
    System.out.println("Lenth of first array ="+studentArray.length);
	
	int [][] studentArray1 ={ {100,200,300},{101,102,103}};
	System.out.println("From second array1 ="+studentArray1[0][0]);
	System.out.println("Lenth of second array ="+studentArray1.length);
	
	for(int i=0;i<studentArray1.length;i++) {
		
		for (int j=0;j<studentArray1[i].length;j++) {
			
				System.out.println("Nested loop output="+studentArray1[i][j]);
	}
	}}
}
