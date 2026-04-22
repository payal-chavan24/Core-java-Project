package com.entity;

public class Customer {
	private int id;
	private String name;
	private int product_id;
	private String address;
	private long mobNo;

	public Customer(int id, String name, int product_id, String address, long mobNo) {
		super();
		this.id = id;
		this.name = name;
		this.product_id = product_id;
		this.address = address;
		this.mobNo = mobNo;
		
	}

	public Customer() {
		super();

	}
	public Customer(String name,int id) {
		this.name=name;
		this.id=id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getProduct_id() {
		return product_id;
	}

	public void setProduct_id(int product_id) {
		this.product_id = product_id;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public long getMobNo() {
		return mobNo;
	}

	public void setMobNo(long mobNo) {
		this.mobNo = mobNo;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", product_id=" + product_id + ", address=" + address
				+ ", mobNo=" + mobNo + "]";
	}

}
