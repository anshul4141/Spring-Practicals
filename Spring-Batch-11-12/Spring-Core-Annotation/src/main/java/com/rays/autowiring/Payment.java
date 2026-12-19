package com.rays.autowiring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("payment")
public class Payment {

	@Value("5000")
	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double pay(double amt) {

		if (amt > this.balance) {
			throw new RuntimeException("balance not available");
		}

		this.balance = this.balance - amt;

		return this.balance;

	}

}
