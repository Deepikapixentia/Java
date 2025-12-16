package controlflow_loopingstatements;

import java.util.Scanner;

public class DoWhileLoop {
	
  // Character Counter
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int charcount = 0;
        int vowelcount = 0;
        char ch;  
        
        do {
            System.out.print("Enter some string values: ");
            ch = input.next().charAt(0); 
            
            char lch = Character.toLowerCase(ch);
            
            if (lch != 'x') {
                charcount++;
                
                if (lch == 'a' || lch == 'e' || lch == 'i' || lch == 'o' || lch == 'u') {
                    vowelcount++;
                }
            }
        } 
        
        while (ch != 'x' && ch != 'X'); 

        
        System.out.println("The characters entered count is " + charcount);
        System.out.println("The vowels entered count is " + vowelcount);
        input.close();   
        }
}
