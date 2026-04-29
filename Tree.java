
import java.util.Stack;

public class Tree {
	
	static Stack<Character> stack = new Stack<Character>();
	
	static Node Root=null;
	
	static int TotalNodes=0, StackSize;
	static int Height=0;
	static int levelCount=0;

	
	public static char[][] Tree2D; 
	
	//receives postfix notation and separates is char by char and assigns each char value to a stack
	public static Node buildTree(String postfix) {	
		
		for(int i=0; i<postfix.length(); i++) {
			stack.add(postfix.charAt(i));
		}
		
		StackSize=stack.size();
		
		//until we empty our stack we will call buildTree(Node CurrentNode) to build our tree
		while(!stack.isEmpty()) {
			Root=buildTree(Root);
		}
		
		return Root;
	
	}
	
	
	//we if we find a null node we will create a new node with popping a character from our stack and check if our character is an operand or not insert
	//we first go as much right as possible from our tree is we insert a operand to our right node. we wont go any further from that node and return
	//if a nodes right child is a operand we wont insert a new node to our right sub tree instead we will insert the node to our left sub tree
	//we have a static CheckOperationDone() to check if a parent node's left and right child is checked as operand or not
	//if both child are true we will make the parent true so that we won't traverse that part of the tree anymore 
	//else our parent we set our parent as false that means we can traverse and insert a node to that part of  the tree
	public static Node buildTree(Node CurrentNode) {
		
		if(CurrentNode==null) {
			
			boolean isOperand=true;
			if(stack.lastElement()=='+'||stack.lastElement()=='-'||stack.lastElement()=='*'||stack.lastElement()=='/'){
				isOperand=false;
			}
			
			Node tempNode= new Node(stack.pop());
			tempNode.isFull=isOperand;
			
			return tempNode;
		}

		//if current node is not a operand first try to insert a node to our left  
		if(!CurrentNode.isFull) {
			CurrentNode.right=buildTree(CurrentNode.right);
			if(CurrentNode.right.isFull) {//if our left node is an operand insert a node to our left sub three
				CurrentNode.left=buildTree(CurrentNode.left);
				//CurrentNode.isFull=true;
			}
		}
		
		CurrentNode.CheckOperationDone();
		
		return CurrentNode;
	}
	
	//creates a 2D char array and fills it according to our tree
	public static void printTree(Node Root) {
		
		Height=height(Root);
		
		//we create a 2D array and 
		//it's row length equals to height of out tree
		//it's column length equals to our number of elements in the postfix notation
		Tree2D = new char[Height+1][StackSize]; 
		
		//this for loop fills the tree with ' ' characters 
		for(int i=0; i<Tree2D.length;i++) {
			for(int j=0; j<Tree2D[i].length;j++) {
				Tree2D[i][j]=' ';
			}
		}
		
		fillTree(Root);
		
		//this for loop prints the tree to the screen
		for(int i=0; i<Tree2D.length;i++) {
			for(int j=0; j<Tree2D[i].length;j++) {
				System.out.print(Tree2D[i][j]); 
			}
			System.out.println();
		}
		
	}

	//we will insert a character from our tree to the 2D char array by traversing our tree with in order
	//an wee keep track of the row number by receiving level information of our current node
	//and every time we insert a char to our array we move to the left column 
	public static void fillTree(Node CurrentNode) {
		levelCount++;
		
		if(CurrentNode!=null) {
			fillTree(CurrentNode.left);
			Tree2D[levelCount][TotalNodes++]=CurrentNode.c;
			fillTree(CurrentNode.right);
		}
		levelCount--;
	}
	
	//to find the height of the tree
	private static int height(Node root) {
    	
        if (root == null) {
            return 0;
        } else {
        	
            // both check the left and right sub trees height to find the longest path
            int leftHeight = height(root.left);
            int rightHeight = height(root.right);
            
            // Return 1 plus the maximum height of left and right subtrees
            return 1 + Math.max(leftHeight, rightHeight);
        }
      }
	
}
