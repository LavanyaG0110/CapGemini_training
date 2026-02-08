package Strings;
import java.util.*;
public class task1 {
	
	////1. A registration system accepts usernames
	//public static void main (String []args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("enter username");
//		String username=sc.nextLine();
//		
//		String regex="^[A-Za-z]{5,12}$";
//		System.out.println(
//                username.matches(regex) ? "Valid username": "Invalid username");}}
		
	
	////or 
	

//	    public static void main(String[] args) {
//	        Scanner sc = new Scanner(System.in);
//
//	        System.out.print("Username: ");
//	        String username = sc.nextLine();
//
//	        if (username.length() < 5 || username.length() > 12) {
//	            System.out.println("Invalid Username: Length must be 5 to 12 characters");
//	            return;
//	        }
//
//	        for (int i = 0; i < username.length(); i++) {
//	            char ch = username.charAt(i);
//	            int ascii = ch;
//
//	            if (ascii >= 48 && ascii <= 57) {
//	                System.out.println("Invalid Username: Contains digits");
//	                return;
//	            }
//	            else if (ascii == 32) {
//	                System.out.println("Invalid Username: Contains space");
//	                return;
//	            }
//	            else if (!((ascii >= 65 && ascii <= 90) ||
//	                       (ascii >= 97 && ascii <= 122))) {
//	                System.out.println("Invalid Username: Contains special characters");
//	                return;
//	            }
//	        }
//
//	        System.out.println("Valid Username");
//	    }
//	}

	
	
	
	
	
	
	


////2. password verification
//		public static void main (String []args) {
//Scanner sc=new Scanner(System.in);
//String storedpass="Admin@123";
//System.out.println("enter pasword: ");
//String entered=sc.nextLine();
//
//
//if(storedpass.equals(entered)) {
//	System.out.println("Login successful");
//}
//else if(storedpass.equalsIgnoreCase(entered))
//{
//	System.out.println("Invalid pasword(case-mismatch)");
//}else {
//	System.out.println("Invalid pass");
//}
//}}
	
	
	
	
	
	
	
	
	
	
	
	
	////3. Orderid spilt
//	public static void main (String []args) {
//		
//		String orderdetail = "ORDERID-123|PRODUCT-Mobile|PRICE-15000";
//		String[] parts = orderdetail.split("\\|");
//		String orderId = parts[0].split("-")[1];
//        String product = parts[1].split("-")[1];
//        String price = parts[2].split("-")[1];
//        System.out.println("Order ID = " + orderId);
//        System.out.println("Product = " + product);
//        System.out.println("Price = " + price);
//	}
//	}
//	
//	
	
	
	
	
	
	////4.    
//	public static void main (String []args) {
//		String originalFile = "resume.pdf";
//        String timestamp = "20260129";
//        String newfile=timestamp + "_" + originalFile  ;
//        System.out.println(newfile);
//        
//	}}
	
	
	
	
	
	
	
	////5. String Reversal Scenario
//	public static void main (String []args) {
//		 String accnum = "1234567890";
//		 StringBuilder sb=new StringBuilder(accnum);
//		 String str1=sb.substring(0,6);
//		 String str2=sb.substring(6,sb.length());
//		 String rev=new StringBuilder(str2).reverse().toString();
//		 String masked=str1+rev;
//		 System.out.println(masked);
//	}}
	
	
	
	
	
	
	
	
	
	////6. String Frequency Scenario (Interview Favorite)
	
//	public static void main (String []args) {
//		Scanner sc = new Scanner(System.in);
//        System.out.print("Enter text: ");
//        String text = sc.nextLine();
//        Map<Character, Integer> freq = new LinkedHashMap<>();
//        for(int i=0;i<text.length();i++) {
//        	 Character ch=text.charAt(i);
//        	 freq.put(ch,freq.getOrDefault(ch,0)+1);
//        }
//        System.out.println(freq);}}
////       
////        for (char ch : text.toCharArray()) {
////		    freq.put(ch, freq.getOrDefault(ch, 0) + 1);
////		}
////		for (char key : freq.keySet()) {
////		    System.out.println(key + " = " + freq.get(key));
////		}
////        
////	}}
	
	
	
	
	


	
	////7.  String Palindrome Scenario
//	public static void main (String []args) {
//		Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a string: ");
//        String input = sc.nextLine();
//        String rev=new StringBuilder(input).reverse().toString();
//        String result = input.equals(rev) ? "Palindrome" : "Not Palindrome";
//        System.out.println( result);
//
//	}
//	}
	
	
	
	
	
	////8.String Tokenization Scenario (Real World)
//	public static void main (String []args) {
//		String ErrorCodes = "E101,E205,E404,E500";
//		String[] tokens = ErrorCodes.split(",");
//		for (String str : tokens) {
//            System.out.println("Processing error code: " + str);
//        }
//		}
//	}
	
	
	
	
	
	
	
	
	
	////9. String Trimming & Cleanup Scenario
//	public static void main (String []args) {
//		Scanner sc = new Scanner(System.in);
//        System.out.print("Enter name: ");
//        String name = sc.nextLine();
//        String cleanName = name.trim();
//        System.out.println("Clean Name = " + cleanName);
//	}
//	}
	
	
	
	
	
	
	
	
	
	////10.String Immutability Scenario (Conceptual – Very Important)
//	public static void main (String []args) {
////		String status = "Start";
////
////		for (int i = 0; i < 10000; i++) {
////		    status = status + " updated";
////		}
////	
//
/////// everytime it creates new object, old string becomes garbage  ,   high memory usage and low performance
///// leads to memory overhead and performance degradation
//StringBuilder status = new StringBuilder("Start");
//
//for (int i = 0; i < 10000; i++) {
//    status.append(" updated");
//}
//
//String finalStatus = status.toString();
//
//	}}
	
//	
//	public static void main (String []args) {
//		String status = "Start";
//
//        for (int i = 1; i <= 1000; i++) {
//            status = status + " updated";
//        }
//
//        System.out.println("Final Status Length: " + status.length());
//        
//	}
//	}
	
	
	
	
	
	
	
	
	
	
	
//	public static void main(String[] args) {
//
//        StringBuilder status = new StringBuilder("Start");
//
//        for (int i = 1; i <= 10000; i++) {
//            status.append(" updated");
//        }
//
//        System.out.println("Final Status Length: " + status.length());
//    }
//}
	
	
	
	
	
//	 public static void main(String[] args) {
//
//	        StringBuffer status = new StringBuffer("Start");
//
//	        for (int i = 1; i <= 10000; i++) {
//	            status.append(" updated");
//	        }
//
//	        System.out.println("Final Status Length: " + status.length());
//	        
//	    }
//	}



public static void main(String[] args) {
	
}
}
