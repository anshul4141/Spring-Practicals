package com.rays.autowiring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("order")
public class Order {

	@Autowired
	private Payment payment;

	@Autowired
	private Inventry inventry;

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
