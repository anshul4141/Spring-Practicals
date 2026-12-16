package com.rays.ioc;

public class Inventry {

	private int bookStock;

	public int getBookStock() {
		return bookStock;
	}

	public void setBookStock(int bookStock) {
		this.bookStock = bookStock;
	}

	public int sold(int items) {

		this.bookStock = this.bookStock - items;

		return this.bookStock;

	}

}
