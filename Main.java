package leenj;
import java.util.* ;
class MyArrayList{
   private Integer[] element ; // null 
    private int size ; // 0 
     private static final int capacity = 10 ; 
     //equals

     int size(){
        return size ; 
     }

     boolean isEmpty(){
        return size == 0 ; // if yes return true . 
     }

     private void ensurecapacity(){
        Integer[] temp = new Integer[element.length] ;
         for(int i = 0 ; i < size ; i++){
            temp[i] = element[i] ; 
         } 
         element = temp ; 
     }

     

      void add(Integer value){
        if(size == capacity){
            ensurecapacity();
        }
        element[size++] = value ; 
      }

        void add(int index , Integer value){
            if(index > size || index < 0){
                 throw new ArrayIndexOutOfBoundsException("error outofbound");
            }else if(size == index){add(value);}
            else{
                if(size == element.length){ensurecapacity();}
                else{
                    for(int i = 0 ; i < size ; i++){
                        element[i+1] = element[i] ; 
                    }
                    element[index] = value ; 
                    size++ ; 
                }
            }
        }

        Integer get(Integer index){
             if(index > size || index < 0){throw new ArrayIndexOutOfBoundsException("error outofbound");}
             return element[index] ; 
        }

        void set(int index , Integer value){
             if(index > size || index < 0){throw new ArrayIndexOutOfBoundsException("error outofbound");}
             element[index] = value ; 
        }

        int lastIndexOf(Integer value){
            int index = -1 ; 
          for(int i = 0 ; i < size ; i++){
            if(element[i] == value){
                index = i ; 
            }
          }
            return index ; 
        }

        int indexOf(Integer value){
            int index = -1 ; 
            for(int i = 0 ; i < size ; i++){
            if(element[i] == value){
                index = i ; 
                break;
            }
          }
          return index ; 
        }

        // linear search 
         boolean contains(Integer value){
            for(int i = 0 ; i < size ; i++){
                if(value == element[i]){
                    return true ; 
                }
            }
            return false ; 
        }


        boolean containsAll(ArrayList<Integer> o){
            if(o == null || o.size() == 0){
                return true ; 
            }
            if(o.size() > size){
                return false ; 
            }

            for(int i = 0 ; i < size ;i++){
                boolean res = false ; 
                 for(int j = 0 ; j < size ; j++){
                    if(element[i] == o.get(i)){
                        res = true ; 
                        break ; 
                    }
                 }
                 if(!res){ return false ; }
            }
            return true ; 
        }

        boolean equals(ArrayList<Integer> o){
            if(o == null || o.size() == 0){
                return true ; 
            }
            if(o.size() > size){
                return false ; 
            }

            for(int i = 0 ; i < size ; i++){
                if(element[i] != o.get(i)){
                    return false ; 
                }
            }
            return true ; 
        }

}
public class Main{
    public static void main(String[] args) {
        ArrayList<Integer> m1 = new ArrayList<>() ;
        m1.add(1);
        m1.add(2);
        m1.add(3);
        ArrayList<Integer> m2 = new ArrayList<>() ;
        m2.add(1) ; 
        m2.add(2) ; 
        m2.add(3) ; 
         
         
         System.out.println( m1.size());

         System.out.println( m1.isEmpty());

         m1.ensureCapacity(0);

         System.out.println( m1.add(4));

         m1.add(0, 9);

         System.out.println( m1.get(2));

         m1.set(2, 6);

         System.out.println( m1.lastIndexOf(m2));

         System.out.println( m1.indexOf(m2));

         System.out.println( m1.contains(m2));

         System.out.println( m1.containsAll(m2));

         System.out.println( m1.equals(m2));

    }
}
