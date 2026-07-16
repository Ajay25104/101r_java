package loop;

public class UglyNumber {
	    public static void main(String[] args) {
	        int num = 6;
	        int temp = num;

	        if (num <= 0) {
	            System.out.println(num + " is NOT an Ugly number.");
	        } else {
	            while (num % 2 == 0) {
	                num /= 2;
	            }
	            while (num % 3 == 0) {
	                num /= 3;
	            }
	            while (num % 5 == 0) {
	                num /= 5;
	            }

	            if (num == 1) {
	                System.out.println(temp + " is an Ugly number.");
	            } else {
	                System.out.println(temp + " is NOT an Ugly number.");
	            }
	        }
	    }
	}
