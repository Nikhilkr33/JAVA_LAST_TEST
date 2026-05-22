package OPPS.String;

import java.util.*;
import java.io.*;

abstract class Person {

    int id;
    String name;
    String phone;

    Person(int id, String name, String phone) {

        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    abstract void show();
}

class Customer extends Person {

    int accNo;
    double balance;
    double salary;
    boolean loan;

    Customer(int id, String name, String phone,
             int accNo, double balance,
             double salary, boolean loan) {

        super(id, name, phone);

        this.accNo = accNo;
        this.balance = balance;
        this.salary = salary;
        this.loan = loan;
    }

    void deposit(double amt) throws Exception {

        if (amt <= 0) {
            throw new Exception("Invalid Amount");
        }

        balance = balance + amt;
    }

    void withdraw(double amt) throws Exception {

        if (amt <= balance) {

            balance = balance - amt;

        } else {

            throw new Exception("Insufficient Balance");
        }
    }

    void show() {

        System.out.println("\nCustomer ID : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Phone       : " + phone);
        System.out.println("Account No  : " + accNo);
        System.out.println("Balance     : " + balance);
        System.out.println("Salary      : " + salary);
        System.out.println("Loan Taken  : " + loan);
    }
}

class Loan {

    String loanId;
    int customerId;
    String type;
    double amount;
    double rate;
    int time;

    Loan(String loanId, int customerId,
         String type, double amount,
         double rate, int time) {

        this.loanId = loanId;
        this.customerId = customerId;
        this.type = type;
        this.amount = amount;
        this.rate = rate;
        this.time = time;
    }

    double simpleInterest() {

        return (amount * rate * time) / 100;
    }

    double compoundInterest() {

        return amount * Math.pow((1 + rate / 100), time) - amount;
    }
}

public class Last_Test {

    static Scanner sc = new Scanner(System.in);

    static HashMap<Integer, Customer> customers =
            new HashMap<Integer, Customer>();

    static ArrayList<Loan> loans =
            new ArrayList<Loan>();

    static LinkedList<String> history =
            new LinkedList<String>();

    public static void main(String[] args) {

        int ch = 0;

        while (ch != 10) {

            System.out.println("\n===== Free Loan Bank =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Create Loan");
            System.out.println("4. Calculate SI");
            System.out.println("5. Calculate CI");
            System.out.println("6. Deposit Money");
            System.out.println("7. Withdraw Money");
            System.out.println("8. View Transactions");
            System.out.println("9. Generate Report");
            System.out.println("10. Exit");

            System.out.print("Enter Choice : ");
            ch = sc.nextInt();

            switch (ch) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    viewCustomers();
                    break;

                case 3:
                    createLoan();
                    break;

                case 4:
                    calculateSI();
                    break;

                case 5:
                    calculateCI();
                    break;

                case 6:
                    depositMoney();
                    break;

                case 7:
                    withdrawMoney();
                    break;

                case 8:
                    showTransactions();
                    break;

                case 9:
                    generateReport();
                    break;

                case 10:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void addCustomer() {

        System.out.print("Enter ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Phone : ");
        String phone = sc.nextLine();

        System.out.print("Enter Account No : ");
        int acc = sc.nextInt();

        System.out.print("Enter Balance : ");
        double bal = sc.nextDouble();

        System.out.print("Enter Salary : ");
        double sal = sc.nextDouble();

        Customer c =
                new Customer(id, name, phone,
                        acc, bal, sal, false);

        customers.put(id, c);

        System.out.println("Customer Added");
    }

    static void viewCustomers() {

        for (Customer c : customers.values()) {
            c.show();
        }
    }

    static void createLoan() {

        try {

            System.out.print("Enter Customer ID : ");
            int id = sc.nextInt();

            if (!customers.containsKey(id)) {

                System.out.println("Customer Not Found");
                return;
            }

            Customer c = customers.get(id);

            sc.nextLine();

            System.out.print("Enter Loan ID : ");
            String lid = sc.nextLine();

            System.out.print("Enter Loan Type : ");
            String type = sc.nextLine();

            System.out.print("Enter Amount : ");
            double amt = sc.nextDouble();

            System.out.print("Enter Rate : ");
            double rate = sc.nextDouble();

            System.out.print("Enter Time : ");
            int time = sc.nextInt();

            Loan l =
                    new Loan(lid, id, type,
                            amt, rate, time);

            loans.add(l);

            c.loan = true;

            history.add("Loan Added : " + amt);

            System.out.println("Loan Created");

        } catch (Exception e) {

            System.out.println("Error");
        }
    }

    static void calculateSI() {

        System.out.print("Enter Principal : ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate : ");
        double r = sc.nextDouble();

        System.out.print("Enter Time : ");
        double t = sc.nextDouble();

        double si = (p * r * t) / 100;

        System.out.println("Simple Interest = " + si);
    }

    static void calculateCI() {

        System.out.print("Enter Principal : ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate : ");
        double r = sc.nextDouble();

        System.out.print("Enter Time : ");
        double t = sc.nextDouble();

        double ci =
                p * Math.pow((1 + r / 100), t) - p;

        System.out.println("Compound Interest = " + ci);
    }

    static void depositMoney() {

        try {

            System.out.print("Enter Customer ID : ");
            int id = sc.nextInt();

            Customer c = customers.get(id);

            System.out.print("Enter Amount : ");
            double amt = sc.nextDouble();

            c.deposit(amt);

            history.add("Deposited : " + amt);

            System.out.println("Money Deposited");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    static void withdrawMoney() {

        try {

            System.out.print("Enter Customer ID : ");
            int id = sc.nextInt();

            Customer c = customers.get(id);

            System.out.print("Enter Amount : ");
            double amt = sc.nextDouble();

            c.withdraw(amt);

            history.add("Withdrawn : " + amt);

            System.out.println("Money Withdrawn");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    static void showTransactions() {

        for (String s : history) {

            System.out.println(s);
        }
    }

    static void generateReport() {

        double totalLoan = 0;
        double totalBalance = 0;

        for (Loan l : loans) {

            totalLoan = totalLoan + l.amount;
        }

        for (Customer c : customers.values()) {

            totalBalance =
                    totalBalance + c.balance;
        }

        System.out.println("Total Customers : "
                + customers.size());

        System.out.println("Total Loan : "
                + totalLoan);

        System.out.println("Total Balance : "
                + totalBalance);
    }
}