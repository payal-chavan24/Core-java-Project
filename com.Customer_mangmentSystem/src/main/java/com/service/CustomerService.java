package com.service;

import com.entity.Customer;
import com.reposistory.CustomerReposisitory;

public class CustomerService {

	public void insertRecord(Customer c) throws Exception {
		CustomerReposisitory  rep=new CustomerReposisitory() ;
	       rep.inserRecord(c);
		
	}

	public void getByRecord(int s) throws Exception {
		CustomerReposisitory  rep=new CustomerReposisitory() ;
		rep.searchById(s);
	
	}

	public void getAllRecord(Customer c) throws Exception {
		CustomerReposisitory  rep=new CustomerReposisitory() ;
		rep.getAllRecords(c);
	}

	public void deleteRecord(int id) throws Exception {
		CustomerReposisitory  rep=new CustomerReposisitory() ;
		rep.deleteRecord(id);
		
		
	}

	public void updateRecord(Customer cu) throws Exception {
		CustomerReposisitory  rep=new CustomerReposisitory() ;
		rep.updateRecord(cu);
		
	}
	

}
