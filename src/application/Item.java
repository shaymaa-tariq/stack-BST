package application;

import java.util.Date;

public class Item {
	String code;
	String name;
	double price;
	int amount;
	Date receivedDate;
	Date expirationDate;

	public Item(String code, String name, double price, int amount, Date receivedDate, Date expirationDate) {
		this.code = code;
		this.name = name;
		this.price = price;
		this.amount = amount;
		this.receivedDate = receivedDate;
		this.expirationDate = expirationDate;
	}

	@Override
	public String toString() {
		return "Item{" + "code='" + code + '\'' + ", name='" + name + '\'' + ", price=" + price + ", amount=" + amount
				+ ", receivedDate=" + receivedDate + ", expirationDate=" + expirationDate + '}';
	}

}
