import java.util.*;

class Client{
        String ac_holder;
        int ac_num;
	int ac_id;
        int ac_pin;
        float c_balance;
      
  Client(String ac_holder,int ac_num,int ac_id  ,int ac_pin,float c_balance){
    this.ac_holder = ac_holder;
    this.ac_num = ac_num;
    this.ac_id=ac_id;
    this.ac_pin = ac_pin;
    this.c_balance = c_balance;
}
public String toString() {
        return "Account Holder Name: " +ac_holder + "\nAccunt Number: " + ac_num +"\n Accound id: "+ac_id +"\nPin Number: " + ac_pin+ "\nAvailable Balance: "+c_balance;
}
    
}

public class ATMmachinee{
static ArrayList<Client> clients = new ArrayList<>();
    
static Scanner sc = new Scanner(System.in);
public static void main(String[] args){

while (true) {
            System.out.println("\n------ WELCOME ------\n");
            System.out.println("1. Add Client\n");
            System.out.println("2. To check the Balance\n");
            System.out.println("3. Deposit Money\n");
            System.out.println("4. Withdraw Money\n");
            System.out.println("5. Change Pin\n");
            System.out.println("6. Change Pin\n");

            System.out.println("7. Exit.....Thank you\n");
            
            System.out.print("Enter choice:\n ");
            

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addClient(); break;
                case 2: checkbalance(); break;
                case 3: deposit(); break;
                case 4: withdraw(); break;
                case 5: changepin(); break;
                case 6: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
}
}
static int acc = 1010001110;
static void addClient() {
        System.out.print("Account Holder Name: ");
        String ac_holder = sc.nextLine();

        sc.nextLine();
       
        int ac_num =++acc; 
	int  ac_id=ac_num%10000;


        System.out.print("Pin Number: ");
        int ac_pin = sc.nextInt();
        
        System.out.print("ADD Minimum Balance: ");
        float c_balance = sc.nextFloat();

        System.out.println("Your Account Number is "+ ac_num+"\n\n");
	System.out.println("Your Account id is "+ ac_id+"\n\n");

        clients.add(new Client( ac_holder , ac_num , ac_id , ac_pin , c_balance ));
        System.out.println("Cliet added successfully!"+"\n\n");
       
    }
static Client findClient(int ac_id, int pin) {
        for (Client c : clients) {
            if (c.ac_id == ac_id && c.ac_pin == pin)
                return c;
        }
        return null;
    }

static Client fClient(int ac_num, int pin, int ac_id) {
        for (Client c : clients) {
            if (c.ac_num == ac_num && c.ac_pin == pin && c.ac_id==ac_id)
                return c;
        }
        return null;
    }





static void checkbalance(){
        System.out.print("Accunt Id: ");
        int num = sc.nextInt();


        System.out.print("Pin Number: ");
        int pin = sc.nextInt();

        Client c = findClient(num, pin);

        if (c == null)
            System.out.println("Account Not Found!\n\n");
        else
            System.out.println("Balance: " + c.c_balance+"\n");
    }
                         




static void deposit(){

	System.out.print("Accunt Id: ");
        int num = sc.nextInt();


        System.out.print("Pin Number: ");
        int pin = sc.nextInt();

        Client c = findClient(num, pin);

        if (c == null){
            System.out.println("Account Not Found!\n\n");}
        else
             {
		System.out.println("Enter a Amount to be deposite");

		int add=sc.nextInt();
		c.c_balance += add;
            	System.out.println("The Money is Deposited to ******"+c.ac_id+" Successfully\n");
            	System.out.println("Now the Current_Balance: " + c.c_balance+"\n\n");}
    }


static void withdraw(){

System.out.print("Accunt Id: ");
        int num = sc.nextInt();


        System.out.print("Pin Number: ");
        int pin = sc.nextInt();

        Client c = findClient(num, pin);

        if (c == null){
            System.out.println("Account Not Found!\n\n");}
        else
             {
		System.out.println("Enter a Amount to be WithDraw");

		int add=sc.nextInt();
                if(c.c_balance<add){
			System.out.println("Insufficient Balance\n\n");}
		else{
		c.c_balance -= add;
            	System.out.println("The Money is Withdrawed from ******"+c.ac_id+"  Successfully\n");
            	System.out.println("Now the Current_Balance: " + c.c_balance+"\n\n");}}

}
static void changepin(){



System.out.print("Accunt Number: ");
        int num = sc.nextInt();


        System.out.print("Old Pin Number: ");
        int pin = sc.nextInt();
	System.out.print("Enter your ID: ");
        int id = sc.nextInt();

        Client c = fClient(num, pin, id);

        if (c == null){
            System.out.println("Account Number,Account ID and Old  Pin was Incorrect\n\n");}
        else
             {
		System.out.println("Enter a New Pin: ");

		int add=sc.nextInt();
		c.ac_pin = add;
            	System.out.println("The Pin was Changed Successfully\n\n");
           }

}

}
         