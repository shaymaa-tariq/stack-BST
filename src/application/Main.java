package application;

import java.util.Scanner;
import java.text.*;
import java.util.Date;

public class Main {
	private static BST bst = new BST();

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		boolean continueProgram = true;
		while (continueProgram) {
			System.out.println("\nChoose an operation (1-11):");
			System.out.println("1. Insert Item");
			System.out.println("2. Find Item by Code");
			System.out.println("3. List Expired Items");
			System.out.println("4. List All Items");
			System.out.println("5. Delete Item");
			System.out.println("6. Delete Expired Items");
			System.out.println("7. Create Expired Item Tree");
			System.out.println("8. Save Stock to File");
			System.out.println("9. Count Total Nodes");
			System.out.println("10. Find Item Level");
			System.out.println("0. Exit");

			int choice = scan.nextInt();
			switch (choice) {
			case 1:
				insertItem(scan);
				break;
			case 2:
				findItemByCode(scan);
				break;
			case 3:
				listExpiredItems();
				break;
			case 4:
				listAllItems();
				break;
			case 5:
				deleteItem(scan);
				break;
			case 6:
				deleteExpiredItems();
				break;
			case 7:
				createExpiredItemTree();
				break;
			case 8:
System.out.println("   f           ");		break;
			case 9:
				countTotalNodes();
				break;
			case 10:
				findItemLevel(scan);
				break;
			case 0:
				continueProgram = false;
				System.out.println("Exiting program.");
				break;
			default:
				System.out.println("Invalid option, please try again.");
			}
		}
	}

	private static void insertItem(Scanner scan) {
		System.out.println("Enter Item Code:");
		String code = scan.next();
		System.out.println("Enter Item Name:");
		String name = scan.next();
		System.out.println("Enter Item Price:");
		double price = scan.nextDouble();
		System.out.println("Enter Item Amount:");
		int amount = scan.nextInt();
		System.out.println("Enter Item received date (d/M/Y):");
		String receivedDateStr = scan.next();
		Date receivedDate = parseDate(receivedDateStr);
		System.out.println("Enter Item expiration date (d/M/Y):");
		String expirationDateStr = scan.next();
		Date expirationDate = parseDate(expirationDateStr);

		Item item = new Item(code, name, price, amount, receivedDate, expirationDate);
		bst.insert(item);
		System.out.println("Item inserted: " + item);
	}

	private static void findItemByCode(Scanner scan) {
		System.out.println("Enter code item to search:");
		String searchCode = scan.next();
		BSTNode foundNode = bst.search(searchCode);
		if (foundNode != null) {
			System.out.println("Found Item: " + foundNode.getData());
		} else {
			System.out.println("Item not found.");
		}
	}

	private static void listExpiredItems() {
		BST expiredItemsBST = new BST();
		bst.createExpiredDateTree(expiredItemsBST);
		expiredItemsBST.inorder();
	}

	private static void listAllItems() {
		bst.inorder();
	}

	private static void deleteItem(Scanner scan) {
		System.out.println("Enter code item to delete:");
		String code = scan.next();
		bst.delete(code);
		System.out.println("Item with code " + code + " deleted.");
	}

	private static void deleteExpiredItems() {
		bst.deleteExpiredDate();
		System.out.println("Expired items deleted.");
	}

	private static void createExpiredItemTree() {
		BST expiredItemsBST = new BST();
		bst.createExpiredDateTree(expiredItemsBST);
		expiredItemsBST.inorder();
	}



	private static void countTotalNodes() {
		int totalNodes = bst.countNodes();
		System.out.println("Total nodes in the tree: " + totalNodes);
	}

	private static void findItemLevel(Scanner scan) {
		System.out.println("Enter item code to find its level:");
		String code = scan.next();
		int level = bst.getNodeLevel(code);
		if (level == -1) {
			System.out.println("Item not found.");
		} else {
			System.out.println("Level of item with code " + code + ": " + level);
		}
	}

	private static Date parseDate(String dateStr) {
		try {
			return new SimpleDateFormat("dd/MM/yyyy").parse(dateStr);
		} catch (ParseException e) {
			System.out.println("Error parsing date: " + dateStr);
			return null;
		}
	}
}
