//package demo1;
//import java.util.*;
//public class Collectframework {
//	public static void main (String []args) {
//		 List<Integer> list = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
//
//	        Set<Integer> set = new HashSet<>(list);   // removes duplicates
//	        List<Integer> uniqueList = new ArrayList<>(set);
//
//	        System.out.println(uniqueList);
//	}
//}
//
//	public static void main(String[] args) {
//
//        List<Integer> list = Arrays.asList(1, 2, 2, 3, 3, 3, 4);
//
//        Map<Integer, Integer> map = new HashMap<>();
//
//        for (Integer num : list) {
//            map.put(num, map.getOrDefault(num, 0) + 1);
//        }
//
//        System.out.println(map);
//    }
//}
	
	
	
//
//	    public static void main(String[] args) {
//
//	        List<String> list = new ArrayList<>();
//	        list.add("John,85");
//	        list.add("Asha,92");
//	        list.add("John,90");
//	        list.add("Abc,87");
//	        list.add("Pqr,67");
//	        list.add("Asha,98");
//
//	        Map<String, Integer> map = new HashMap<>();
//
//	        
//	        for (String s : list) {
//	            String[] parts = s.split(",");
//
//	            String name = parts[0].trim().toLowerCase();
//	            name = name.substring(0, 1).toUpperCase() + name.substring(1);
//
//	            try {
//	                int score = Integer.parseInt(parts[1].trim());
//	                map.put(name, Math.max(map.getOrDefault(name, 0), score));
//	            } catch (NumberFormatException e) {
//	               
//	            }
//	        }
//
//	        
//	        List<String> students = new ArrayList<>(map.keySet());
//	        Collections.sort(students);
//	        System.out.println("Students: " + students);
//
//	        
//	        String high = null, low = null;
//	        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
//
//	        for (String s : map.keySet()) {
//	            int sc = map.get(s);
//	            if (sc > max) { max = sc; high = s; }
//	            if (sc < min) { min = sc; low = s; }
//	        }
//
//	        System.out.println("Highest: " + high + "- " + max + "");
//	        System.out.println("Lowest: " + low + "- " + min + "");
//
//	        
//	        List<String> above90 = new ArrayList<>();
//	        for (String s : map.keySet()) {
//	            if (map.get(s) > 90) {
//	                above90.add(s);
//	            }
//	        }
//
//	        System.out.println("Above 90: " + above90);
//	    }
//	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	    public static void main(String[] args) {
//
//	        ArrayList<String> input = new ArrayList<>();
//	        input.add("Fiction:Harry Potter");
//	        input.add("Science:A Brief History of Time");
//	        input.add("Fiction:Harry Potter");   
//	        input.add("Science:Cosmos");
//	        input.add("History:Sapiens");
//	        input.add("Fiction:Sapiens");        
//
//	        HashMap<String, Set<String>> bookMap = new HashMap<>();
//	        HashSet<String> globalBooks = new HashSet<>();
//
//	        int totalProcessed = 0;
//	        int discarded = 0;
//
//	        for (String record : input) {
//	            totalProcessed++;
//
//	            if (!record.contains(":")) {
//	                discarded++;
//	                continue;
//	            }
//
//	            String[] parts = record.split(":", 2);
//	            String category = parts[0];
//	            String book = parts[1];
//
//	            
//	            if (globalBooks.contains(book)) {
//	                discarded++;
//	                continue;
//	            }
//
//	           
//	            bookMap.putIfAbsent(category, new HashSet<>());
//
//	            bookMap.get(category).add(book);
//	            globalBooks.add(book);
//	        }
//
//	        ArrayList<String> categories = new ArrayList<>(bookMap.keySet());
//	        Collections.sort(categories);
//
//	        System.out.println("Books grouped by category:");
//	        for (String cat : categories) {
//	            ArrayList<String> books = new ArrayList<>(bookMap.get(cat));
//	            Collections.sort(books);
//	            System.out.println(cat + " -> " + books);
//	        }
//
//	        System.out.println("Sorted Categories: " + categories);
//	        System.out.println("Total records processed: " + totalProcessed);
//	        System.out.println("Total records discarded: " + discarded);
//	    }
//	}
//










//
//	package demo1;
//
//	import java.util.*;
//
//	class InvalidInputException extends Exception {
//	    InvalidInputException(String msg) {
//	        super(msg);
//	    }
//	}
//
//	class DataNotFoundException extends Exception {
//	    DataNotFoundException(String msg) {
//	        super(msg);
//	    }
//	}
//
//	public class Collectframework {
//
//	    public static void main(String[] args) {
//
//	        Scanner sc = new Scanner(System.in);
//	        Map<Integer, String> items = new HashMap<>();
//
//	        try {
//	            System.out.print("Enter item id: ");
//	            int id = sc.nextInt();
//
//	            sc.nextLine();   // clear buffer
//
//	            System.out.print("Enter item name: ");
//	            String name = sc.nextLine();
//

//	            if (id <= 0 || name.isEmpty())
//	                throw new InvalidInputException("Invalid input!");
//
//	            items.put(id, name);
//
//	            System.out.print("Enter id to search: ");
//	            int searchId = sc.nextInt();
//
//	            if (!items.containsKey(searchId))
//	                throw new DataNotFoundException("Item not found!");
//
//	            System.out.println("Item Found: " + items.get(searchId));
//
//	        } catch (InvalidInputException | DataNotFoundException e) {
//	            System.out.println(e.getMessage());
//	        } catch (Exception e) {
//	            System.out.println("Wrong input type!");
//	        }
//
//	        sc.close();
//	    }
//	}
//







////LAMBDA EXPRESSION







//package demo1;
//
//	import java.util.*;
//	
//		class Student {
//		    int rollNo;
//		    String name;
//
//		    Student(int rollNo, String name) {
//		        this.rollNo = rollNo;
//		        this.name = name;
//		    }
//		}
//
//		public class Collectframework {
//
//		    static ArrayList<Student> students = new ArrayList<>();
//
//		    static void addStudent(int roll, String name) {
//		        students.add(new Student(roll, name));
//		        System.out.println("Student added successfully");
//		    }
//
//		    static void updateStudent(int roll, String newName) {
//		        for (Student s : students) {
//		            if (s.rollNo == roll) {
//		                s.name = newName;
//		                System.out.println("Student updated successfully");
//		                return;
//		            }
//		        }
//		        System.out.println("Student not found");
//		    }
//
//		    static void deleteStudent(int roll) {
//		        for (Student s : students) {
//		            if (s.rollNo == roll) {
//		                students.remove(s);
//		                System.out.println("Student deleted successfully");
//		                return;
//		            }
//		        }
//		        System.out.println("Student not found");
//		    }
//
//		    static void displayStudents() {
//		        if (students.isEmpty()) {
//		            System.out.println("No student records found");
//		            return;
//		        }
//
//		        System.out.println("Student Records:");
//		        for (Student s : students) {
//		            System.out.println(s.rollNo + " -> " + s.name);
//		        }
//		    }
//
//		    public static void main(String[] args) {
//		        Scanner sc = new Scanner(System.in);
//		        int choice;
//
//		        do {
//		            System.out.println("\n1. Add Student");
//		            System.out.println("2. Update Student");
//		            System.out.println("3. Delete Student");
//		            System.out.println("4. Display Students");
//		            System.out.println("5. Exit");
//		            System.out.print("Enter your choice: ");
//
//		            choice = sc.nextInt();
//
//		            switch (choice) {
//		                case 1:
//		                    System.out.print("Enter Roll Number: ");
//		                    int roll = sc.nextInt();
//		                    sc.nextLine();
//		                    System.out.print("Enter Name: ");
//		                    String name = sc.nextLine();
//		                    addStudent(roll, name);
//		                    break;
//
//		                case 2:
//		                    System.out.print("Enter Roll Number to update: ");
//		                    roll = sc.nextInt();
//		                    sc.nextLine();
//		                    System.out.print("Enter New Name: ");
//		                    name = sc.nextLine();
//		                    updateStudent(roll, name);
//		                    break;
//
//		                case 3:
//		                    System.out.print("Enter Roll Number to delete: ");
//		                    roll = sc.nextInt();
//		                    deleteStudent(roll);
//		                    break;
//
//		                case 4:
//		                    displayStudents();
//		                    break;
//
//		                case 5:
//		                    System.out.println("Exiting program");
//		                    break;
//
//		                default:
//		                    System.out.println("Invalid choice");
//		            }
//
//		        } while (choice != 5);
//
//		        sc.close();
//		    }
//		}




















//
//package demo1;
//
//	import java.util.*;
//	import java.util.HashMap;
//	import java.util.Scanner;
//
//	class InvalidInputException extends Exception {
//	    InvalidInputException(String message) {
//	        super(message);
//	    }
//	}
//
//	class DataNotFoundException extends Exception {
//	    DataNotFoundException(String message) {
//	        super(message);
//	    }
//	}
//
//	public class Collectframework {
//
//	    public static void main(String[] args) {
//
//	        HashMap<Integer, String> items = new HashMap<>();
//	        items.put(1, "Pen");
//	        items.put(2, "Book");
//
//	        Scanner sc = new Scanner(System.in);
//
//	        try {
//	            System.out.print("Enter Item ID: ");
//	            String input = sc.nextLine();
//
//	            if (input.isEmpty())
//	                throw new InvalidInputException("ID cannot be empty");
//
//	            int id = Integer.parseInt(input);
//
//	            if (id <= 0)
//	                throw new InvalidInputException("ID must be positive");
//
//	            if (!items.containsKey(id))
//	                throw new DataNotFoundException("Item not found");
//
//	            System.out.println("Item Name: " + items.get(id));
//
//	        } catch (NumberFormatException e) {
//	            System.out.println("Invalid input: ID must be a number");
//	        } catch (InvalidInputException | DataNotFoundException e) {
//	            System.out.println(e.getMessage());
//	        }
//
//	        sc.close();
//	    }
//	}

//



















//
//package demo1;
//
//	import java.util.*;
//@FunctionalInterface
//	interface MathOperation{
//	int operate(int a, int b);
//}
//public class Collectframework{
//	public static void main(String[] args) {
//		MathOperation add=(a,b)->a+b;
//		System.out.println(add.operate(5, 5));
//	}
//	
//}





package demo1;
import java.util.*;

//public class Collectframework {
//
//    public static void main(String[] args) {
//
//        List<Integer> numbers = new ArrayList<>();
//
//        numbers.add(10);
//        numbers.add(-10);
//        numbers.add(20);
//        numbers.add(-20);
//        numbers.add(30);
//        numbers.add(-30);
//
//        numbers.removeIf(n -> n < 0);
//
//        System.out.println(numbers);
//    }
//}










//public class Collectframework {
//	public static void main(String[] args) {
//
//        ArrayList<String> names = new ArrayList<>();
//
//        names.add("John");
//        names.add("Alice");
//        names.add("David");
//        names.add("Bob");
//
//        System.out.println("Before Sorting: " + names);
//
//        Collections.sort(names, (a, b) -> a.compareTo(b));
//
//        System.out.println("After Sorting: " + names);
//    }
//}



//@FunctionalInterface
//interface Greeting {
//    void sayHello(String name);
//}
//
//public class Collectframework {
//    public static void main(String[] args) {
//
//        Greeting greet = name -> System.out.println("Hello, " + name + "!");
//
//        greet.sayHello("John");
//        greet.sayHello("Alice");
//        greet.sayHello("David");
//    }
//}







//@FunctionalInterface
//interface CompareNumbers {
//    boolean compare(int a, int b);
//}
//
//public class Collectframework {
//    public static void main(String[] args) {
//
//        CompareNumbers check = (a, b) -> a > b;
//
//        System.out.println(check.compare(10, 5));
//        System.out.println(check.compare(3, 7));
//        System.out.println(check.compare(8, 8));
//    }
//}
