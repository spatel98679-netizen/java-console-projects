import java.util.*;
public class EmployeeManagement {//main class
    static class E { int id; String name; double sal;//mini class and 
        E(int i,String n,double s){ id=i; name=n; sal=s; }//constructor so that we don't need to write more line for making objects
    }
    static ArrayList<E> list = new ArrayList<>();
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.Add 2.Show 3.Search 4.Delete 5.Exit");
            int ch = sc.nextInt();
            if (ch == 1) {
                list.add(new E(sc.nextInt(), sc.next(), sc.nextDouble()));
                System.out.println("Added");
            }
            else if (ch == 2) {
                if (list.isEmpty()) System.out.println("Empty");
                else for (E e : list) System.out.println(e.id+" "+e.name+" "+e.sal);//for each loop
            }
            else if (ch == 3) {
                int id = sc.nextInt(); boolean f=false;//initially let no employee will be found
                for (E e : list) if (e.id==id){ System.out.println(e.id+" "+e.name+" "+e.sal); f=true; }//comparision b/t current employee id in 'e'and input employee id
                if(f) System.out.println("Found");
            }
            else if (ch == 4) {
                int id = sc.nextInt();
                list.removeIf(e -> e.id == id);//using lambda expression where left side is input and right side is condition it's urgent because in the function syntax is (parameter->condition)
                System.out.println("Deleted");
            }
            else if (ch == 5) break;
        }
    }
}
