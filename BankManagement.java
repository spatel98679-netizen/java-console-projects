import java.util.*;
class Account {
    long accNo;
    String name;
    double balance;
    Account(long a, String n, double b) {accNo = a;name = n;balance = b;}
}
class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Account> list = new ArrayList<>();
        while (true) {
            System.out.println("\n1 Add  2 Show  3 Search  4 Delete  5 Exit");
            int ch = sc.nextInt();
            if (ch == 1) {
                long a = sc.nextLong();
                String n = sc.next();
                double b = sc.nextDouble();
                list.add(new Account(a, n, b));
                System.out.println("Added");
            }
            else if (ch == 2) {
                if (list.isEmpty()) System.out.println("Empty");
                else
                    for (Account ac : list)
                        System.out.println(ac.accNo + " " + ac.name + " " + ac.balance);
            }
            else if (ch == 3) {
                long no = sc.nextLong();
                boolean f = false;
                for (Account ac : list)
                    if (ac.accNo == no) {
                        System.out.println(ac.accNo + " " + ac.name + " " + ac.balance);
                        f = true;
                    }
                if (!f) System.out.println("Not Found");
            }
            else if (ch == 4) {
                long no = sc.nextLong();
                list.removeIf(ac -> ac.accNo == no);
                System.out.println("Deleted");
            }
            else if (ch == 5) break;
        }
    }
}