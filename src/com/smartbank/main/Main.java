package com.smartbank.main;

import java.util.Scanner;

import com.smartbank.model.Customer;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Customer custobj =new Customer();
		custobj.register(sc);
		custobj.login(sc );
		
	}
}
