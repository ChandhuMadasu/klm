import java.util.*;

public class encrypter{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Give the Data :");
        String data = sc.nextLine();  
        
        StringBuffer Encrypted = new StringBuffer();  
        
        HashMap<Character,Character> hash = new HashMap<>();  
        
        System.out.println("Give the number of {Key - Value} pairs :");
        int n = sc.nextInt();
      
        sc.nextLine();
        
        System.out.println("Enter the {Key - Value} values :");
        
        for(int i = 0; i < n; i++) {
            System.out.print("Enter the Key: ");
            String keyInput = sc.nextLine();
            char key = keyInput.charAt(0);
            
            System.out.print("Value: ");
            String valueInput = sc.nextLine();
            char value = valueInput.charAt(0);  
            
            hash.put(key, value); 
        }
        
        for(char ch : data.toCharArray()) {  
            if(hash.containsKey(ch)) {
                Encrypted.append(hash.get(ch));  
            } else {
                Encrypted.append(ch);
            }
        }
        

        System.out.println("The Encrypted Data is: " + Encrypted.toString());
        sc.close();	
    }
}
