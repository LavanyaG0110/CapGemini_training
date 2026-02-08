package assignmnet1;
import java.util.*;
//public class assign1 {
//	public static void main (String[] args) {
//		// Check Two String which are reverse of each other or not
//		Scanner sc=new Scanner(System.in);
//		String s1=sc.nextLine();
//		String s2=sc.nextLine();
//		
//		String rev="";
//		for (int i=s1.length()-1;i>=0;i--) {
//			rev=rev+s1.charAt(i);
//		}
//		if(rev.equals(s2)) {
//			System.out.println("reverse");
//		}else {
//			System.out.println("not reverse");
//		}
//	}
//
//}

	
	
	// 2 Find the Smallest Sum of consecutive Number from given Array
//	public static void main (String[] args) {
//		int[] arr= {1,2,3,-4,-5};
//		
//		int cursum=0;
//		int minsum=0;
//		for (int i = 0; i < arr.length; i++) {
//            cursum = cursum + arr[i];
//
//            if (cursum < minsum) {
//                minsum = cursum;
//            }
//
//            if (cursum > 0) {
//                cursum = 0;
//            }
//        }
//
//        System.out.println("Smallest consecutive sum = " + minsum);
//    }
//	}
	
	
	
	
	
	// 3 Find the Power without using math.pow function.
	
	
//	public static void main (String args[]) {
//		Scanner sc=new Scanner(System.in);
//		int base=sc.nextInt();
//		int pow=sc.nextInt();
//		System.out.println("Power= "+power(base,pow) );
//		
//	}
//	static int power(int base, int pow) {
//		if (pow==0)
//			return 1;
//		return base*power(base,pow-1);
//			
//	}
//		
//	}
	
	
	
	
	
	// 4 Find the negative Power without using math.pow function.Reverse the String  without recursion
	
//	public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        double base = sc.nextDouble();
//        int exp = sc.nextInt();
//
//        double result = 1;
//
//        int power = Math.abs(exp);  
//
//        for (int i = 1; i <= power; i++) {
//            result = result * base;
//        }
//
//        if (exp < 0) {
//            result = 1 / result;    
//        }
//        System.out.println("Result = " + result);
//	}}
	
	
	
	
	
	// String rev with recurssion
	
//	public static void main (String[] args) {
//		Scanner sc=new Scanner(System.in);
//		String str=sc.nextLine();
//		System.out.println( reverse(str));
//	}
//	static String reverse(String str) {
//		if (str.isEmpty())
//			return str;
//		return reverse(str.substring(1)) + str.charAt(0);
//	}
//	}
	
	
	// 5 Find the unique Character in the String
//	 public static void main(String[] args) {
//
//	        Scanner sc = new Scanner(System.in);
//	        String str = sc.nextLine();
//
//	        HashMap<Character, Integer> map = new HashMap<>();
//
//	        for (int i = 0; i < str.length(); i++) {
//	            char ch = str.charAt(i);
//	            map.put(ch, map.getOrDefault(ch, 0) + 1);
//	        }
//
//	        System.out.print("Unique characters: ");
//	        for (char ch : map.keySet()) {
//	            if (map.get(ch) == 1) {
//	                System.out.print(ch + " ");
//	            }
//	        }
//	    }
//	}

	
	
	
	// 6 Print the repeated characters in a String
	
	
	//nested loop
//	    public static void main(String[] args) {
//
//	        Scanner sc = new Scanner(System.in);
//	        String str = sc.nextLine();
//
//	        System.out.print("Repeated ch : ");
//
//	        for (int i = 0; i < str.length(); i++) {
//	            int count = 0;
//
//	            for (int j = 0; j < str.length(); j++) {
//	                if (str.charAt(i) == str.charAt(j)) {
//	                    count++;
//	                }
//	            }
//
//	            // Print only once
//	            if (count > 1 && str.indexOf(str.charAt(i)) == i) {
//	                System.out.print(str.charAt(i) + " ");
//	            }
//	        }
//	    }
//	}
	
	//hashmap
//	 public static void main(String[] args) {
//
//	        Scanner sc = new Scanner(System.in);
//	        String str = sc.nextLine();
//
//	        HashMap<Character, Integer> map = new HashMap<>();
//
//	        for (int i = 0; i < str.length(); i++) {
//	            char ch = str.charAt(i);
//	            map.put(ch, map.getOrDefault(ch, 0) + 1);
//	        }
//
//	        System.out.print("Repeated ch: ");
//	        for (char ch : map.keySet()) {
//	            if (map.get(ch) > 1) {
//	                System.out.print(ch + " ");
//	            }
//	        }
//	    }
//	}
	
	
	
	//7 How many times a particular character is repeated in a string
	
//	    public static void main(String[] args) {
//
//	        Scanner sc = new Scanner(System.in);
//
//	        String str = sc.nextLine();      
//	        char ch = sc.next().charAt(0);   
//
//	        int count = 0;
//
//	        for (int i = 0; i < str.length(); i++) {
//	            if (str.charAt(i) == ch) {
//	                count++;
//	            }
//	        }
//
//	        System.out.println( ch + " repeated " + count + " times");
//	    }
//	}




//8 Count the no of vowels and constants in a string




//    public static void main (String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        String str = sc.nextLine();
//
//        int vowels = 0, consonants = 0;
//
//        str = str.toLowerCase();
//
//        for (int i = 0; i < str.length(); i++) {
//            char ch = str.charAt(i);
//
//            if (ch >= 'a' && ch <= 'z') {
//                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
//                    vowels++;
//                } else {
//                    consonants++;
//                }
//            }
//        }
//
//        System.out.println("Vowels = " + vowels);
//        System.out.println("Consonants = " + consonants);
//    }}






// 9 Convert a String into integer
	
//	public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        String str = sc.nextLine();
//
//        int num = Integer.parseInt(str);
//
//        System.out.println("Integer value = " + num);
//    }
//}




// 10 Write a program to find the difference between equals and ==
//    public static void main (String[] args) {
//    	String a = new String("Java");
//    	String b = new String("Java");
//
//    	System.out.println(a == b);        
//    	System.out.println(a.equals(b));   
//    }
//}




// 11 How to remove characters from the first String which are present in the second String

//public static void main(String[] args) {
//
//    Scanner sc = new Scanner(System.in);
//
//    String s1 = sc.nextLine();
//    String s2 = sc.nextLine();
//
//    HashSet<Character> set = new HashSet<>();
//
//    for (int i = 0; i < s2.length(); i++) {
//        set.add(s2.charAt(i));
//    }
//
//    String result = "";
//
//    for (int i = 0; i < s1.length(); i++) {
//        if (!set.contains(s1.charAt(i))) {
//            result = result + s1.charAt(i);
//        }
//    }
//
//    System.out.println( result);
//}
//}
	
	
	
	
	// 12 . How to print all permutation of a String?
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//13 anagram
//	 public static void main(String[] args) {
//
//	        Scanner sc = new Scanner(System.in);
//
//	        char[] a = sc.nextLine().toLowerCase().toCharArray();
//	        char[] b = sc.nextLine().toLowerCase().toCharArray();
//
//	        Arrays.sort(a);
//	        Arrays.sort(b);
//
//	        System.out.println(Arrays.equals(a, b) ? "Anagram" : "Not Anagram");
//	    }
//	}
	
	
	
	
	
	
	//14 WAP to read name (program) and print letters in ascending order (agmoprr)
	
//	public static void main (String[] args) {
//		Scanner sc=new Scanner(System.in);
//		
//		String str=sc.nextLine();
//		char ch[]=str.toCharArray();
//		Arrays.sort(ch);
//		System.out.println(ch);
//	}
//	}
//	
	
	
	
	
	//15 . WAP to read a number (28156437) and it should print digits order wise(12345678)
//public static void main (String[] args) {
//	Scanner sc=new Scanner(System.in);
//	
//	String num=sc.nextLine();
//	char ch[]=num.toCharArray();
//	Arrays.sort(ch);
//	System.out.println(ch);
	
	
	
	
	
	
	
	
	//16 Take 10 integers from keyboard using loop and print their average value on the screen.
	
//	public static void main (String[] args) {
//		Scanner sc=new Scanner(System.in);
//		
//		System.out.print("Enter 10 integrs:");
//		int sum=0;
//		for(int i=1;i<=10;i++) {
//			int num=sc.nextInt();
//			sum=sum+num;
//			
//		}
//		double avg=sum/10.00;
//		System.out.print(avg);
//	}
//}
	
	// 17 Write a program that reads a set of integers, and then prints the sum of the even and odd integers
//	public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter number of integers: ");
//        int n = sc.nextInt();
//        int evenSum = 0, oddSum = 0;
//
//        System.out.println("Enter the integers:");
//        for (int i = 1; i <= n; i++) {
//            int num = sc.nextInt();
//
//            if (num % 2 == 0) {
//                evenSum = evenSum + num;
//            } else {
//                oddSum = oddSum + num;
//            }
//        }
//        System.out.println("evensum = " + evenSum);
//        System.out.println("oddsum = " + oddSum);
//        
//	}}
	
	
	
	//18 Determine and print the number of times the character ‘a’ appears in the input entered by the user.
	
//	public static void main (String[] args) {
//		Scanner sc=new Scanner(System.in);
//		String str=sc.nextLine();
//		
//		char target='a';
//		int count=0;
//		
//		for (int i=0;i<str.length();i++) {
//			if(str.charAt(i)==target) {
//				count++;
//			}
//		}System.out.println(count);
//	}}
	
	
	//19 Java program to check leap year
	
//	    public static void main(String[] args) {
//
//	        Scanner sc = new Scanner(System.in);
//
//	        System.out.print("Enter a year: ");
//	        int year = sc.nextInt();
//
//	        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
//	            System.out.println(year + "leap year");
//	        } else {
//	            System.out.println(year + " not lrap year");
//	        }
//	    }
//	}
	
	
	
	
	//20 smallest and largest in array
//	    public static void main(String[] args) {
//	        Scanner sc = new Scanner(System.in);
//	        System.out.print("Enter n: ");
//	        int n = sc.nextInt();
//
//	        int[] arr = new int[n];
//
//	        System.out.println("Enter elements:");
//	        for (int i = 0; i < n; i++) {
//	            arr[i] = sc.nextInt();
//	        }
//
//	        int min = arr[0];int max = arr[0];
//	        for (int i = 1; i < n; i++) {
//	            int val = arr[i];
//	            if (val < min) {
//	                min = val;
//	            } else if (val > max) {
//	                max = val;
//	            }}
//
//	        System.out.println("Smallest  = " + min);
//	        System.out.println("Largest   = " + max);
//	    }
	//}

	
	
	
	
	
	//21 . Printing only not-repeated digits in the array.
//	public static void main(String[] args) {
//	    int[] arr = {1, 2, 3, 2, 4, 5, 1};
//
//	    for (int i = 0; i < arr.length; i++) {
//	        int count = 0;
//	        for (int j = 0; j < arr.length; j++) {
//	            if (arr[i] == arr[j]) count++;
//	        }
//	        if (count == 1) System.out.print(arr[i] + " ");
//	    }
//	}
//}
	
	
	//22Printing Second largest no. in the array.
//	public static void main(String[] args) {
//	    int[] arr = {10, 5, 20, 8};
//
//	    int max = Integer.MIN_VALUE;
//	    int second = Integer.MIN_VALUE;
//
//	    for (int n : arr) {
//	        if (n > max) {
//	            second = max;
//	            max = n;
//	        } else if (n > second && n != max) {
//	            second = n;
//	        }
//	    }
//	    System.out.println(second);
//	}
//}
	
	//23 Sorting the array without using built in sort methods. 4. Copy all the elements from one array to another array
	
//	public static void main(String[] args) {
//	    int[] arr = {5, 3, 1, 4, 2};
//
//	    for (int i = 0; i < arr.length; i++) {
//	        for (int j = i + 1; j < arr.length; j++) {
//	            if (arr[i] > arr[j]) {
//	                int t = arr[i];
//	                arr[i] = arr[j];
//	                arr[j] = t;
//	            }
//	        }
//	    }
//
//	    for (int n : arr) System.out.print(n + " ");
//	}
//}
	
//	
//	public static void main(String[] args) {
//	    int[] a = {1, 2, 3, 4};
//	    int[] b = new int[a.length];
//
//	    for (int i = 0; i < a.length; i++)
//	        b[i] = a[i];
//
//	    for (int n : b) System.out.print(n + " ");
//	}}

	
	
	//24 Printing Odd and Even no. from the array
//	public static void main(String[] args) {
//	    int[] arr = {1, 2, 3, 4, 5};
//
//	    System.out.print("Even: ");
//	    for (int n : arr) if (n % 2 == 0) System.out.print(n + " ");
//
//	    System.out.print("\nOdd: ");
//	    for (int n : arr) if (n % 2 != 0) System.out.print(n + " ");
//	}
//}
	
	
	//25 Merging 2 array into one array
//	public static void main(String[] args) {
//	    int[] a = {1, 2, 3};
//	    int[] b = {4, 5, 6};
//
//	    int[] c = new int[a.length + b.length];
//	    int k = 0;
//
//	    for (int n : a) c[k++] = n;
//	    for (int n : b) c[k++] = n;
//
//	    for (int n : c) System.out.print(n + " ");
//	}}

	
	
	//26 . Finding Prime Factors of a number
//	public static void main(String[] args) {
//	    int n = 28;
//
//	    for (int i = 2; i <= n; i++) {
//	        while (n % i == 0) {
//	            System.out.print(i + " ");
//	            n /= i;
//	        }
//	    }
//	}
//}


//27 . Find Prime number within a given range or between two numbers.

//public static void main(String[] args) {
//    int start = 10, end = 50;
//
//    for (int i = start; i <= end; i++) {
//        int count = 0;
//        for (int j = 2; j <= i / 2; j++)
//            if (i % j == 0) count++;
//
//        if (count == 0 && i > 1) System.out.print(i + " ");
//    }
//}}
	
	
	
	
	
	
	//28 Find Strong number
//	public static void main(String[] args) {
//	    int num = 145, temp = num, sum = 0;
//
//	    while (temp > 0) {
//	        int d = temp % 10;
//	        int fact = 1;
//	        for (int i = 1; i <= d; i++) fact *= i;
//	        sum += fact;
//	        temp /= 10;
//	    }
//
//	    System.out.println(sum == num ? "Strong" : "Not Strong");
//	}
//}
	
	
	//29 Find Perfect number
//	public static void main(String[] args) {
//	    int num = 145, temp = num, sum = 0;
//
//	    while (temp > 0) {
//	        int d = temp % 10;
//	        int fact = 1;
//	        for (int i = 1; i <= d; i++) fact *= i;
//	        sum += fact;
//	        temp /= 10;
//	    }
//
//	    System.out.println(sum == num ? "Strong" : "Not Strong");
//	}}
	
	
	
	
	//30 Perfect Number
	
//	public static void main(String[] args) {
//	    int num = 28, sum = 0;
//
//	    for (int i = 1; i <= num / 2; i++)
//	        if (num % i == 0) sum += i;
//
//	    System.out.println(sum == num ? "Perfect" : "Not Perfect");
//	}
//}
	
	
	//31Armstrong Number
//	public static void main(String[] args) {
//	    int num = 153, temp = num, sum = 0, digits = 0;
//
//	    while (temp > 0) { digits++; temp /= 10; }
//
//	    temp = num;
//	    while (temp > 0) {
//	        int d = temp % 10;
//	        int p = 1;
//	        for (int i = 1; i <= digits; i++) p *= d;
//	        sum += p;
//	        temp /= 10;
//	    }
//
//	    System.out.println(sum == num ? "Armstrong" : "Not Armstrong");
//	}
//}
	
	
	
	//32 Armstrong number in given range
//	public static void main(String[] args) {
//	    for (int num = 100; num <= 500; num++) {
//	        int temp = num, sum = 0, digits = 0;
//
//	        while (temp > 0) { digits++; temp /= 10; }
//
//	        temp = num;
//	        while (temp > 0) {
//	            int d = temp % 10;
//	            int p = 1;
//	            for (int i = 1; i <= digits; i++) p *= d;
//	            sum += p;
//	            temp /= 10;
//	        }
//
//	        if (sum == num) System.out.print(num + " ");
//	    }
//	}}

	
	
	
	
	
	
	//32 Calculate the number of digits in an integer.
//	public static void main(String[] args) {
//	    int num = -12345;
//	    if (num < 0) {
//	        num = -num;
//	    }
//	    int count = 0;
//	    if (num == 0) {
//	        count = 1;
//	    } else {
//	        while (num > 0) {
//	            count++;
//	            num = num / 10;
//	        }
//	    }
//	    System.out.println(count);
//	}}

	
	//33 Smallest and Largest from Array
//	public static void main(String[] args) {
//	    int[] arr = {10, 2, 45, 3};
//
//	    int min = arr[0], max = arr[0];
//
//	    for (int n : arr) {
//	        if (n < min) min = n;
//	        if (n > max) max = n;
//	    }
//
//	    System.out.println("Min=" + min + " Max=" + max);
//	}}
	
	// 34Count EVEN and ODD elements
//	public static void main(String[] args) {
//	    int[] arr = {1, 2, 3, 4, 5};
//	    int even = 0, odd = 0;
//
//	    for (int n : arr)
//	        if (n % 2 == 0) even++;
//	        else odd++;
//
//	    System.out.println("Even=" + even + " Odd=" + odd);
//	}}
	
	
	
	//35 . Left & Right Rotation of Array
//	public static void main(String[] args) {
//	    int[] arr = {1, 2, 3, 4, 5};
//	    int k = 2;
//
//	    // Left rotation
//	    for (int i = 0; i < k; i++) {
//	        int first = arr[0];
//	        for (int j = 0; j < arr.length - 1; j++)
//	            arr[j] = arr[j + 1];
//	        arr[arr.length - 1] = first;
//	    }
//
//	    for (int n : arr) System.out.print(n + " ");
//	}}







//36 Length of String WITHOUT using function
//public static void main(String[] args) {
//    String s = "program";
//    int length = 0;
//
//    for (char c : s.toCharArray())
//        length++;
//
//    System.out.println(length);
//}}

	
	
	
	
	
	//37 Remove Spaces from String (User Input)
//	public static void main(String[] args) {
//	    java.util.Scanner sc = new java.util.Scanner(System.in);
//
//	    String str = sc.nextLine();
//	    String result = "";
//
//	    for (int i = 0; i < str.length(); i++) {
//	        if (str.charAt(i) != ' ') {
//	            result += str.charAt(i);
//	        }
//	    }
//
//	    System.out.println(result);
//	}}
	
	
	
	

// 38 palindrome
//	public static void main(String[] args) {
//	    java.util.Scanner sc = new java.util.Scanner(System.in);
//
//	    String str = sc.nextLine();
//	    int i = 0, j = str.length() - 1;
//	    boolean isPalindrome = true;
//
//	    while (i < j) {
//	        if (str.charAt(i) != str.charAt(j)) {
//	            isPalindrome = false;
//	            break;
//	        }
//	        i++;
//	        j--;
//	    }
//
//	    System.out.println(isPalindrome ? "Palindrome" : "Not Palindrome");
//	}}

	
	
	
	
//input string the output is abcd
	
	
//	public static void main (String []args) {
//		Scanner sc=new Scanner(System.in);
//		String str = sc.nextLine();
//	    char[] ch = str.toCharArray();
//		for (int i = 0; i < ch.length; i++) {
//	        for (int j = i + 1; j < ch.length; j++) {
//	            if (ch[i] > ch[j]) {
//	                char temp = ch[i];
//	                ch[i] = ch[j];
//	                ch[j] = temp;
//	            }
//	        }
//	    }
//
//	    System.out.println(new String(ch));
//	}}
	
	
	
	
	
	
	
//	
//
//	    static class Interval {
//	        int start, end;
//	        String pattern;
//
//	        Interval(int s, int e, String p) {
//	            start = s;
//	            end = e;
//	            pattern = p;
//	        }
//	    }
//
//	    public static void findWindows(String S, String[] P) {
//
//	        List<Interval> intervals = new ArrayList<>();
//
//	        // Step 1: Find all pattern occurrences
//	        for (String pat : P) {
//	            int len = pat.length();
//	            for (int i = 0; i <= S.length() - len; i++) {
//	                if (S.substring(i, i + len).equals(pat)) {
//	                    intervals.add(new Interval(i, i + len - 1, pat));
//	                }
//	            }
//	        }
//
//	        // Step 2: Sort intervals by start index
//	        intervals.sort(Comparator.comparingInt(a -> a.start));
//
//	        Map<String, Integer> map = new HashMap<>();
//	        int formed = 0, required = P.length;
//	        int left = 0;
//
//	        String validWindow = "";
//	        String shortestWindow = "";
//	        int minLen = Integer.MAX_VALUE;
//	        boolean validCaptured = false;
//
//	        // Step 3: Sliding window
//	        for (int right = 0; right < intervals.size(); right++) {
//
//	            Interval r = intervals.get(right);
//	            map.put(r.pattern, map.getOrDefault(r.pattern, 0) + 1);
//
//	            if (map.get(r.pattern) == 1)
//	                formed++;
//
//	            // First time all patterns covered → valid window
//	            while (formed == required) {
//
//	                Interval l = intervals.get(left);
//	                int start = l.start;
//	                int end = r.end;
//
//	                // Capture FIRST valid window
//	                if (!validCaptured) {
//	                    validWindow = S.substring(start, end + 1);
//	                    validCaptured = true;
//	                }
//
//	                // Capture SHORTEST window
//	                if (end - start + 1 < minLen) {
//	                    minLen = end - start + 1;
//	                    shortestWindow = S.substring(start, end + 1);
//	                }
//
//	                map.put(l.pattern, map.get(l.pattern) - 1);
//	                if (map.get(l.pattern) == 0)
//	                    formed--;
//
//	                left++;
//	            }
//	        }
//
//	        System.out.println("Valid window: \"" + validWindow + "\"");
//	        System.out.println("Shortest window: \"" + shortestWindow + "\"");
//	    }
//
//	    public static void main(String[] args) {
//	        String S = "abdcabxycabca";
//	        String[] P = {"cab", "xy", "bca"};
//
//	        findWindows(S, P);
//	    }
//	}

	
	
	
	
	
	//39 Capitalize first & last character of each word
//	class assign1 {
//	    public static void main(String[] args) {
//	        String s = "hello world";
//	        String[] words = s.split(" ");
//
//	        for (String w : words) {
//	            if (w.length() == 1)
//	                System.out.print(w.toUpperCase() + " ");
//	            else
//	                System.out.print(
//	                    Character.toUpperCase(w.charAt(0)) +
//	                    w.substring(1, w.length() - 1) +
//	                    Character.toUpperCase(w.charAt(w.length() - 1)) + " "
//	                );
//	        }
//	    }
//	}




//40  Find greatest pair from array
//class assign1 {
//    public static void main(String[] args) {
//        int[] arr = {5, 9, 1, 3};
//        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
//
//        for (int n : arr) {
//            if (n > max1) { max2 = max1; max1 = n; }
//            else if (n > max2) max2 = n;
//        }
//        System.out.println(max1 + max2);
//    }
//}




//Q41. Right angle triangle with numbers
//class assign1 {
//    public static void main(String[] args) {
//        int n = 4;
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= i; j++)
//                System.out.print(j + " ");
//            System.out.println();
//        }
//    }
//}


//Q42. First two characters present at the end
//class assign1 {
//    public static void main(String[] args) {
//        String s = "edited";
//        System.out.println(s.length() >= 2 &&
//                s.startsWith(s.substring(s.length() - 2)));
//    }
//}



//Random number (1–7) → Weekday
//import java.util.Random;
//
//class assign1 {
//    public static void main(String[] args) {
//        String[] days = {
//            "Sunday","Monday","Tuesday",
//            "Wednesday","Thursday","Friday","Saturday"
//        };
//        int n = new Random().nextInt(7);
//        System.out.println(days[n]);
//    }
//}



//Q44. Check if two arrays contain same elements
//import java.util.Arrays;
//
//class assign1 {
//    public static void main(String[] args) {
//        int[] a = {1, 2, 3};
//        int[] b = {3, 2, 1};
//
//        Arrays.sort(a);
//        Arrays.sort(b);
//
//        System.out.println(Arrays.equals(a, b));
//    }
//}





//Q46. Array pairs whose sum equals given number
//import java.util.HashSet;
//
//class assign1 {
//    public static void main(String[] args) {
//        int[] arr = {2, 4, 3, 5, 6};
//        int sum = 7;
//
//        HashSet<Integer> set = new HashSet<>();
//        for (int n : arr) {
//            if (set.contains(sum - n))
//                System.out.println(n + " , " + (sum - n));
//            set.add(n);
//        }
//    }
//}


//Q47. Divide string into n equal parts
//class assign1 {
//    public static void main(String[] args) {
//        String s = "abcdefgh";
//        int n = 4;
//
//        if (s.length() % n != 0) {
//            System.out.println("Not possible");
//            return;
//        }
//
//        int part = s.length() / n;
//        for (int i = 0; i < s.length(); i += part)
//            System.out.println(s.substring(i, i + part));
//    }
//}


//Q48. Count & print duplicates in string
//import java.util.HashMap;
//
//class assign1 {
//    public static void main(String[] args) {
//        String s = "programming";
//        HashMap<Character, Integer> map = new HashMap<>();
//
//        for (char c : s.toCharArray())
//            map.put(c, map.getOrDefault(c, 0) + 1);
//
//        for (char c : map.keySet())
//            if (map.get(c) > 1)
//                System.out.println(c + " : " + map.get(c));
//    }
//}




//Q49. Check string starts with another string
//class assign1 {
//    public static void main(String[] args) {
//        String s1 = "hello world";
//        String s2 = "hello";
//        System.out.println(s1.startsWith(s2));
//    }
//}






//50 Q50. Diamond pattern
//class assign1 {
//    public static void main(String[] args) {
//        int n = 4;
//
//        for (int i = 1; i <= n; i++) {
//            System.out.print(" ".repeat(n - i));
//            System.out.println("* ".repeat(i));
//        }
//        for (int i = n - 1; i >= 1; i--) {
//            System.out.print(" ".repeat(n - i));
//            System.out.println("* ".repeat(i));
//        }
//    }
//}



//Q51. Pyramid of characters
//class assign1 {
//    public static void main(String[] args) {
//        char ch = 'A';
//        int n = 3;
//
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= i; j++)
//                System.out.print(ch++ + " ");
//            System.out.println();
//        }
//    }
//}



//Q52. Pyramid of numbers
//class assign1 {
//    public static void main(String[] args) {
//        int n = 4;
//
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= i; j++)
//                System.out.print(i + " ");
//            System.out.println();
//        }
//    }
//}


//Q53. Inverted star pattern
//class assign1 {
//    public static void main(String[] args) {
//        int n = 5;
//        for (int i = n; i >= 1; i--)
//            System.out.println("*".repeat(i));
//    }
//}


//Q54. Right triangle star pattern
//class assign1 {
//    public static void main(String[] args) {
//        int n = 5;
//        for (int i = 1; i <= n; i++)
//            System.out.println("*".repeat(i));
//    }
//}

//Q55. Diamond-like star pattern
//class assign1 {
//    public static void main(String[] args) {
//        int n = 4;
//
//        for (int i = 1; i <= n; i++)
//            System.out.println("*".repeat(i));
//        for (int i = n - 1; i >= 1; i--)
//            System.out.println("*".repeat(i));
//    }
//}