package com.rays.autowiring.byName;

public class Order {

	private Payment payment;
	private Inventry inventry;

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public Inventry getInventry() {
		return inventry;
	}

	public void setInventry(Inventry inventry) {
		this.inventry = inventry;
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
