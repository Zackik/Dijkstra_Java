public class Mystack {
    Node[] a;
    int top,max;
    public Mystack(int max){
        this.max = max;
        top = -1;
        a = new Node[max];
    }
    public boolean isEmpty(){
        return top ==-1;
    }
    public boolean isFull(){
        return top==max-1;
    }
    public void push(Integer x){
        if(isFull()){
            System.out.println("Stack is full");
            return;
        }

//        top++;
//        a[top]=x;
    }
    public Node pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return null;
        }
        Node x = a[top];
        top--;
        return x;
    }
    public void print(){
        for(int i =0; i<=top; i++){
            a[i].printlnNode();
        }
    }
}
