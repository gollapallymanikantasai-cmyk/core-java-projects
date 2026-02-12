package com.gut;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PasswordMatch {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter user name:");
		String userName = sc.next();
		System.out.println("enter password:");
		String password = sc.next();
		boolean upper = false;
		boolean isDigit = false;
		if (password.length() < 8) {
			System.out.println("password must contains atleast 8 characters!!");
		} else if (password.length() >= 8) {
			List<String> l = new ArrayList<>();
		

			for (char e : password.toCharArray()) {

				if (Character.isUpperCase(e)) {
					upper = true;
				} else if (Character.isDigit(e)) {
					isDigit = true;
				}

			}

		}
		if(!upper) {
			System.out.println("first character should be in Upper case");
		}else if(!isDigit) {
			System.out.println("must have number");
		}
	}
}
