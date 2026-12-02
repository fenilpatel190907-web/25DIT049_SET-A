import java.util.Scanner;


public class Membership{
    public String memberId;
    public String name;
    public int month;
    public static int count=1;
    public double fee = 0 ;
    public static double total = 0 ;

    public  void receipt(){
        System.out.print("  Member ID: " + this.memberId);
        System.out.print("  Name: " + this.name);
        System.out.print("  Duration: " + this.month + " months");
        System.out.print("  Total Fee : " + this.fee);
    }
    

    public static void main(String[] args){


       
        Scanner sc = new Scanner(System.in);
        System.out.println("----------------------------------------------");
        System.out.println("Welcome to the Fitness Club membership desk");
        System.out.println("----------------------------------------------");
               

       System.out.print("Enter the number of members : ");
        int number = sc.nextInt();
        sc.nextLine();

        Membership m[] = new Membership[number]; 
        for(int i = 0 ; i < number ; i++){
            System.out.println("-----------------------------------------");
            System.out.println("Member " + (i+1) + " :");
            System.out.print("Enter the name of the member : ");
            String name = sc.nextLine();
            System.out.print("Enter the duration of membership in months : ");
            int month = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter the type of membership (basic/premium) : ");
            String type = sc.nextLine();
            if(type.equals("basic")){
                basicMember bm = new basicMember(name, month);
                System.out.println("Member ID: " + bm.memberId);
                System.out.println("Name: " + bm.name);
                System.out.println("Duration: " + bm.month + " months");
                System.out.println("Total Fee : " + bm.fee);

                m[i] = bm;
            }
            else if(type.equals("premium")){
                premiumMember pm = new premiumMember(name, month);
                System.out.println("Member ID: " + pm.memberId);
                System.out.println("Name: " + pm.name);
                System.out.println("Duration: " + pm.month + " months");
                System.out.println("Toal Fee : " + pm.fee);
                m[i] = pm;
            }
            else{
                System.out.println("Invalid membership type");
            }
         }
         System.out.println("-----------------------------------------");
         System.out.println("-----------------------------------------");
     System.out.println("Total Grand Total fee: " + Membership.total);
}

}
class freeMember extends Membership{
    freeMember(String name , int month){
        class InvalidDurationException extends Exception{
            InvalidDurationException(String message){
                super(message);
            }
        }
        if(month > 24){
            InvalidDurationException e = new InvalidDurationException("Invalid month");
            System.out.println(e.getMessage());
            return;
        }
        this.name = name;
        this.month = month;
        this.memberId = "FC00" + count;
        this.fee = 0;
        total += this.fee;
    }
    freeMember(String name){
        this(name, 1);
    }

}
class basicMember extends Membership{
    basicMember(String name , int month){
        class InvalidDurationException extends Exception{
            InvalidDurationException(String message){
                super(message);
            }
        }   
        if(month > 24){
            InvalidDurationException e = new InvalidDurationException("Invalid month");
            System.out.println("Invalid month");
            return;
        }
        this.name = name;
        this.month = month;
        this.memberId = "FC00" + count;
        this.fee = month*1000;
        this.total += this.fee;
    }
    basicMember(String name){
        this(name, 1);
    }

}

class premiumMember extends Membership{
    premiumMember(String name , int month){
        class InvalidDurationException extends Exception{
            InvalidDurationException(String message){
                super(message);
            }
        }
        if(month > 24){
            InvalidDurationException e = new InvalidDurationException("Invalid month");
            System.out.println(e.getMessage());
            return;
        }
        this.name = name;
        this.month = month;
        this.memberId = "FC00" + count;
        if(month >= 6)
        {
            this.fee = month*2500;
            this.fee=fee - (0.10*fee); 
           
        }
        else{
            this.fee = month*2500;
        }
        total += this.fee;
    }
    premiumMember(String name){
        this(name, 1);
    }

}