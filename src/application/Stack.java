package application;

public class Stack {
	private int maxSize;
	private int top;
	private int[] stackArray;

	public Stack(int size) {
		maxSize = size;
		stackArray = new int[maxSize];
		top = -1;
	}

	public void push(int value) {
		if (isFull()) {
			System.out.println("Stack is full. Cannot push " + value);
			return;
		}
		stackArray[++top] = value;
	}

	public int pop() {
		if (isEmpty()) {
			System.out.println("Stack is empty. Cannot pop.");
			return -1;
		}
		return stackArray[top--];
	}

	// Check if the stack is full
	public boolean isFull() {
		return top == maxSize - 1;
	}

	public boolean isEmpty() {
		return top == -1;
	}

	public int peek() {
		if (isEmpty()) {
			return -1;
		}
		return stackArray[top];
	}

	public int removeMin() {
		if (isEmpty()) {
			System.out.println("Stack is empty. Cannot remove minimum.");
			return -1;
		}

		Stack tempStack = new Stack(maxSize);
		int min = Integer.MAX_VALUE;

		while (!isEmpty()) {
			int value = pop();
			if (value < min) {
				min = value;
			}
			tempStack.push(value);
		}

		while (!tempStack.isEmpty()) {
			int value = tempStack.pop();
			if (value != min) {
				push(value);
			}
		}

		return min;
	}

	public void reverseStack() {
		Stack tempStack1 = new Stack(maxSize);
		Stack tempStack2 = new Stack(maxSize);

		while (!isEmpty()) {
			tempStack1.push(pop());
		}

		while (!tempStack1.isEmpty()) {
			tempStack2.push(tempStack1.pop());
		}

		while (!tempStack2.isEmpty()) {
			push(tempStack2.pop());
		}
	}

	public void sortStack() {
		Stack tempStack = new Stack(maxSize);

		while (!isEmpty()) {
			int current = pop();

			while (!tempStack.isEmpty() && tempStack.peek() > current) {
				push(tempStack.pop());
			}

			tempStack.push(current);
		}

		while (!tempStack.isEmpty()) {
			push(tempStack.pop());
		}
	}

	public void print() {
		if (isEmpty()) {
			System.out.println("Stack is empty.");
			return;
		}

		System.out.print("");
		for (int i = top; i >= 0; i--) {
			System.out.print(stackArray[i] + " ");
		}
		System.out.println();
	}
}