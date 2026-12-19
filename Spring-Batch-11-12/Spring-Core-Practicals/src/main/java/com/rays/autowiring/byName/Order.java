package com.rays.autowiring.byName;

public class Order {

	private Payment payment;
	private Inventry inventry;

	public Order(Payment p, Inventry i) {
		this.payment = p;
		this.inventry = i;
	}

	public void order(int item) {

		double perBook = 100.0;

		double payAmt = item * perBook;

		int remainingStock = inventry.sold(item);
		double remainingBalance = payment.pay(payAmt);

		System.out.println("perBook amt is: " + perBook);
		System.out.println("total item to be order: " + item);
		System.out.println("total payAmt is: " + payAmt);
		System.out.println("remaining balance is: " + remainingBalance);
		System.out.println("remainingStock is: " + remainingStock);
		System.out.println("order confirmed");

	}

}
