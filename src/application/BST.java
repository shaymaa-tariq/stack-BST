package application;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class BST {
	private BSTNode root;

	public BST() {
		root = null;
	}

	public boolean isEmpty() {
		return root == null;
	}

	public void insert(Item data) {
		root = insert(root, data);
	}

	private BSTNode insert(BSTNode node, Item data) {
		if (node == null) {
			return new BSTNode(data);
		}
		BSTNode current = node;
		BSTNode parent = null;
		while (current != null) {
			parent = current;
			if (data.code.compareTo(current.getData().code) <= 0) {
				current = current.left;
			} else {
				current = current.right;
			}
		}
		if (data.code.compareTo(parent.getData().code) <= 0) {
			parent.left = new BSTNode(data);
		} else {
			parent.right = new BSTNode(data);
		}
		return node;
	}

	public void delete(String k) {
		if (isEmpty()) {
			System.out.println("Tree Empty");
		} else if (search(k) == null) {
			System.out.println("Sorry " + k + " is not present");
		} else {
			root = delete(root, k);
			System.out.println(k + " deleted from the tree");
		}
	}

	private BSTNode delete(BSTNode root, String k) {
		BSTNode parent = null;
		BSTNode current = root;
		while (current != null && !current.getData().code.equals(k)) {
			parent = current;
			if (k.compareTo(current.getData().code) < 0) {
				current = current.left;
			} else {
				current = current.right;
			}
		}
		if (current == null) {
			return root;
		}

		if (current.left == null && current.right == null) {
			if (current != root) {
				if (parent.left == current) {
					parent.left = null;
				} else {
					parent.right = null;
				}
			} else {
				root = null;
			}
		}

		else if (current.left != null && current.right != null) {
			BSTNode successor = getMinimum(current.right);
			Item val = successor.getData();
			delete(root, successor.getData().code);
			current.setData(val);
		}

		else {
			BSTNode child = (current.left != null) ? current.left : current.right;
			if (current != root) {
				if (current == parent.left) {
					parent.left = child;
				} else {
					parent.right = child;
				}
			} else {
				root = child;
			}
		}

		return root;
	}

	private BSTNode getMinimum(BSTNode curr) {
		while (curr.left != null) {
			curr = curr.left;
		}
		return curr;
	}

	public int countNodes() {
		return countNodes(root);
	}

	private int countNodes(BSTNode r) {
		if (r == null) {
			return 0;
		}
		int count = 0;
		Stack<BSTNode> stack = new Stack<>();
		BSTNode current = r;

		while (!stack.isEmpty() || current != null) {
			while (current != null) {
				stack.push(current);
				current = current.left;
			}
			current = stack.pop();
			count++;
			current = current.right;
		}
		return count;
	}

	public BSTNode search(String val) {
		return search(root, val);
	}

	private BSTNode search(BSTNode r, String val) {
		BSTNode current = r;
		while (current != null) {
			if (val.compareTo(current.getData().code) < 0) {
				current = current.left;
			} else if (val.compareTo(current.getData().code) > 0) {
				current = current.right;
			} else {
				return current;
			}
		}
		return null;
	}

	public void inorder() {
		inorder(root);
	}

	private void inorder(BSTNode r) {
		if (r == null) {
			return;
		}
		Stack<BSTNode> stack = new Stack<>();
		BSTNode current = r;

		while (!stack.isEmpty() || current != null) {
			while (current != null) {
				stack.push(current);
				current = current.left;
			}
			current = stack.pop();
			System.out.print(current.getData() + "\n");
			current = current.right;
		}
	}

	public void preorder() {
		preorder(root);
	}

	private void preorder(BSTNode r) {
		if (r == null) {
			return;
		}
		Stack<BSTNode> stack = new Stack<>();
		stack.push(r);

		while (!stack.isEmpty()) {
			BSTNode current = stack.pop();
			System.out.print(current.getData() + "\n");

			if (current.right != null) {
				stack.push(current.right);
			}
			if (current.left != null) {
				stack.push(current.left);
			}
		}
	}

	public void postorder() {
		postorder(root);
	}

	private void postorder(BSTNode r) {
		if (r == null) {
			return;
		}
		Stack<BSTNode> stack1 = new Stack<>();
		Stack<BSTNode> stack2 = new Stack<>();
		stack1.push(r);

		while (!stack1.isEmpty()) {
			BSTNode current = stack1.pop();
			stack2.push(current);

			if (current.left != null) {
				stack1.push(current.left);
			}
			if (current.right != null) {
				stack1.push(current.right);
			}
		}

		while (!stack2.isEmpty()) {
			BSTNode current = stack2.pop();
			System.out.print(current.getData() + "\n");
		}
	}

	public int countNodes1() {
		if (root == null) {
			return 0;
		}

		int count = 0;
		Queue<BSTNode> queue = new LinkedList<>();
		queue.add(root);

		while (!queue.isEmpty()) {
			BSTNode currentNode = queue.poll();
			count++;

			// Add left and right children to the queue
			if (currentNode.getLeft() != null) {
				queue.add(currentNode.getLeft());
			}
			if (currentNode.getRight() != null) {
				queue.add(currentNode.getRight());
			}
		}
		return count;
	}

	public int getNodeLevel(String value) {
		return getNodeLevel1(root, value);
	}

	private int getNodeLevel1(BSTNode root, String value) {
		if (root == null) {
			return -1;
		}

		Queue<BSTNode> queue = new LinkedList<>();
		queue.add(root);

		int level = 0;
		while (!queue.isEmpty()) {
			int nodeCount = queue.size();

			while (nodeCount > 0) {
				BSTNode currentNode = queue.poll();
				if (currentNode.getData().code.equals(value)) {
					return level;
				}

				if (currentNode.getLeft() != null) {
					queue.add(currentNode.getLeft());
				}
				if (currentNode.getRight() != null) {
					queue.add(currentNode.getRight());
				}
				nodeCount--;
			}

			level++;
		}

		return -1;
	}

	public void deleteExpiredDate() {
		if (root == null)
			return;

		Stack<BSTNode> stack = new Stack<>();
		BSTNode currentNode = root;

		while (currentNode != null || !stack.isEmpty()) {
			while (currentNode != null) {
				stack.push(currentNode);
				currentNode = currentNode.getLeft();
			}
			currentNode = stack.pop();
			if (currentNode.getData().expirationDate.compareTo(new Date()) < 0) {
				delete(currentNode.getData().code);
			}
			currentNode = currentNode.getRight();
		}
	}

	public void createExpiredDateTree(BST temp) {
		if (root == null)
			return;

		Stack<BSTNode> stack = new Stack<>();
		BSTNode currentNode = root;

		while (currentNode != null || !stack.isEmpty()) {
			while (currentNode != null) {
				stack.push(currentNode);
				currentNode = currentNode.getLeft();
			}
			currentNode = stack.pop();
			if (currentNode.getData().expirationDate.compareTo(new Date()) < 0) {
				temp.insert(currentNode.getData()); 
			}
			currentNode = currentNode.getRight();
		}
	}

	public void insertByName(Item data) {
		if (root == null) {
			root = new BSTNode(data);
			return;
		}

		BSTNode currentNode = root;
		while (true) {
			if (data.name.compareTo(currentNode.getData().name) <= 0) {
				if (currentNode.getLeft() == null) {
					currentNode.setLeft(new BSTNode(data));
					break;
				} else {
					currentNode = currentNode.getLeft();
				}
			} else {
				if (currentNode.getRight() == null) {
					currentNode.setRight(new BSTNode(data));
					break;
				} else {
					currentNode = currentNode.getRight();
				}
			}
		}
	}

	public void createInValidSortedByNameTree(BST temp) {
		if (root == null)
			return;

		Stack<BSTNode> stack = new Stack<>();
		BSTNode currentNode = root;

		while (currentNode != null || !stack.isEmpty()) {
			while (currentNode != null) {
				stack.push(currentNode);
				currentNode = currentNode.getLeft();
			}
			currentNode = stack.pop();
			if (currentNode.getData().expirationDate.compareTo(new Date()) < 0) {
				temp.insertByName(currentNode.getData());
			}
			currentNode = currentNode.getRight();
		}
	}

}
