package application;

public class BSTNode {
	BSTNode left, right;
	Item data;

	public BSTNode(Item element) {
		left = null;
		right = null;
		data = new Item(element.code, element.name, element.price, element.amount, element.receivedDate,
				element.expirationDate);
	}

	public void setLeft(BSTNode n) {
		left = n;
	}

	public void setRight(BSTNode n) {
		right = n;
	}

	public BSTNode getLeft() {
		return left;
	}

	public BSTNode getRight() {
		return right;
	}

	public void setData(Item d) {
		data = d;
	}

	public Item getData() {
		return data;
	}
}
