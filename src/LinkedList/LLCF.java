package LinkedList;

import java.util.LinkedList;

public class LLCF {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
//        Add element

        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.add(6);
//        Add element in first
        list.addFirst(23);
//      Add element at last
        list.addLast(100);
//        Access Element
        System.out.println( list.get(2));
        // Get the first element
        System.out.println(list.getFirst());
        //Get the last element
        System.out.println(list.getLast());

        //to change the element
        System.out.println("Before change " + list );
        list.set(2,50);
        System.out.println("After change "+ list);

        list.remove(2);
        list.removeFirst();
        list.removeLast();
        System.out.println("After remove element "+ list    );
        System.out.println(list.size());

        //Traverse a linekd list
        for(int i =0 ;i<list.size();i++){
            System.out.println(i + "th element is " + list.get(i));
        }
        //Using for Each list
        for(int item:list){
            System.out.println(item);
        }

//        contains()
//        Element আছে কি না চেক করে
//
//
//        clear()
//
//
//        সব Element Delete করে
//
//        isEmpty()
//
//
//        List খালি কি না চেক করে
    }
}
