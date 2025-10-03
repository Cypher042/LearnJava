import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		
	Scanner reader = new Scanner(System.in);
	
	int maxa = 0;
	String maxn = "";
	int sum = 0;
	Double len = 0.0;
	
	while(true) {
		
		String input = reader.nextLine();
		
		if(input == "") {
			break;
		}
		len++;
		
		String[] parts = input.split(",");
		
		if(parts[0].length() > maxa) {
			maxa = parts[0].length();
			maxn = parts[0];
		}
		
		sum += Integer.valueOf(parts[1]);
//		System.out.println(Integer.valueOf(parts[1]));
		
	}
	
	System.out.println("Longest name: "+ maxn);
	System.out.println("Avg: " + sum/len);
		
}


}