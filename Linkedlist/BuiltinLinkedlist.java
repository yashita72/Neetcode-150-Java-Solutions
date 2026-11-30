import java.util.LinkedList;
public class BuiltinLinkedlist{
    public static void main(String[] args){
        LinkedList<String> List=new LinkedList<>();
        List.add("A");
        List.addFirst("B");
        List.addLast("C");
        System.out.println("First Element: "+List.getFirst());
        System.out.println("Last Element: "+List.getLast());
        System.out.println("Size of the LinkedList: "+List.size());
        System.out.println("Elements in the LinkedList: "+List);
        System.out.println("Index of Element 'B': "+List.indexOf("B"));
        System.out.println("Does the LinkedList contain 'A'? "+List.contains("A"));
        System.out.println("Removing First Element: "+List.removeFirst());
        System.out.println("Removing Last Element: "+List.removeLast());

        
    }


}
