import java.util.*;
public class Stack1 {
    public static void main(String args[]){
        //creation of stack
        Stack<String> names= new Stack<>();

        //Insertion in stack using push() 
        names.push("Sai");
        names.push("Venkat");
        names.push("Vivek");
        names.push("Tagore");
        names.push("Rishi");
        System.out.println(names);

        //Retrieval peek() 
        System.out.println("top element is "+names.peek());

        //Deletion pop()
        System.out.println("deleting element :"+names.pop());
        System.out.println("after deleting stack is: "+names);

        //Verification isEmpty()
        System.out.println("is stack empty: "+names.isEmpty());

        //updating element
        System.out.println("befor updating value stack is "+names);
        names.set(0,"Srinivas");
        System.out.println("after updating value is "+names);
        
        //get the size of the stack
        System.out.println("size of stack:"+names.size());

        //searching element 
        String searchElement= "Vivek";
        int position = names.search(searchElement);
        if(position!=-1){
            System.out.println("Element " + searchElement + " found at position: " + position);
        }
        else{
            System.out.println("Element " + searchElement + " not found in the stack ");
        }

        //clearing stack
        names.clear();
        System.out.println(names);
    }
}
