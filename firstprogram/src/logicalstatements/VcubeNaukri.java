package logicalstatements;

import java.util.Scanner;

public class VcubeNaukri {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("welcome to Vcube naukri portal: ");
		System.out.println("what is your name: ");
		String name=sc.next();
		System.out.println("Are you a fresher say true or false: ");
		boolean isFresher=sc.nextBoolean();
		if(isFresher) {
			System.out.println("okay!! then what is your college name");
			String college=sc.next();
			System.out.println("okay in which year are you graduated: ");
			int grad=sc.nextInt();
			if(grad==2024 || grad==2025) {
				System.out.println("now the graduation year has matched can you tell in which stream have you completed your graduation:  ");
	            String stream=sc.next();
	            if(stream.equals("computer science")|| stream.equals("CSE")|| stream.equals("Mechanical engineering") || stream.equals("MECH")) {
	            	System.out.println("yaa okay !! then what is you academic percentage: ");
	            	int percentage=sc.nextInt();
	            	if(percentage>=75 && percentage<=100) {
	            		System.out.println("that's great and how much cgpa have you got : ");
	            		double cgpa=sc.nextDouble();
	            		if(cgpa>=8.0 && cgpa<=10.0) {
	            			System.out.println("thats great . are you willing to relocate say true or false: ");
	            			boolean rel=sc.nextBoolean();
	            			if(rel) {
	            				System.out.println(" congratulations now you have been shortlisted for our company");
	            			}
	            			else {
	            				System.out.println("we are looking for relocation candidates sorry for the inconvinience ");
	            			}
	            		}
	            	}else {
	            		System.out.println(" i think we need a regular employees so we will get back to you!!");
	            	}
	            }
	            else {
	            	System.out.println("your stream doesnt match our requirements");
	            }
			}
			else {
				System.out.println(" you are not eligible for this job");
			}
		}else {
			System.out.println("now we are only looking for freshers !!");
		}

	}

}
