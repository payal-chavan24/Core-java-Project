package com.controller;

import java.util.Scanner;

import com.entity.Customer;
import com.service.CustomerService;

public class CustomerController {
	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			System.out.println("------------------------");
			System.out.println("Enter 1 for Insert Record");
			System.out.println("Enter 2 for GetById Record");
			System.out.println("Enter 3 for GetAll Record");
			System.out.println("Enter 4 for Update Record");
			System.out.println("Enter 5 for Delete Record");
			System.out.println("Enter 6 for Exit From Loop");
			System.out.println("------------------------");
			choice = sc.nextInt();
			if (choice == 1) {
				sc.nextLine();
				System.out.println("Enter Customer id");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter Customer name ");
				String name = sc.nextLine();
				System.out.println("Enter Product id");
				int pId = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter customer Address");
				String addre = sc.nextLine();
				System.out.println("Enter mobile no ");
				long mob = sc.nextLong();
				Customer cu = new Customer(id, name, pId, addre, mob);
				CustomerService cs = new CustomerService();

				cs.insertRecord(cu);

			} else if (choice == 2) {
				System.out.println("Enter customer id ");
				int id = sc.nextInt();
				CustomerService cs = new CustomerService();
				cs.getByRecord(id);

			} else if (choice == 3) {
				Customer c = new Customer();
				CustomerService cs = new CustomerService();
				cs.getAllRecord(c);
			} else if (choice == 5) {
				System.out.println("Enter Customer id");
				int id = sc.nextInt();
				CustomerService cs = new CustomerService();
				cs.deleteRecord(id);

			} else if (choice == 4) {
				sc.nextLine();

				System.out.println("Enter Customer name  ");
				String name = sc.nextLine();
				System.out.println("Enter a customer id");
				int id = sc.nextInt();
				Customer cu = new Customer(name, id);
				CustomerService cs = new CustomerService();

				cs.updateRecord(cu);
			} else if (choice == 6) {
				System.out.println("Exit...!");
				break;

			}

		} while (true);

	}
}