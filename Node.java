
class Node {
	
	char c;
	Node left, right;
	boolean isFull;
	int CurrentNodeLevel;
	
	public Node(char c) {
		this.c = c;
		this.left = this.right = null;
		isFull=false;
	}
	
	//if our left and right nodes has operands that means this subtree is done we don't need to traverse it
	public void CheckOperationDone() {
		
		if(this.left!=null && this.right!=null) {
			if(this.left.isFull && this.right.isFull) {
				this.isFull=true;
			}else {
				this.isFull=false;
			}
		}
		
	}
	
}
