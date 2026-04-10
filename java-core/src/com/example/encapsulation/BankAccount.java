package com.example.encapsulation;

public class BankAccount {

    private String accountHolder;
    private double balance;

    public void setAccountHolder(String accountHolder){

        this.accountHolder = accountHolder;
    }

    public void setBalance(double balance){

        if(balance<0){
            System.out.println("Invalid balance");
        }

        else{
            this.balance = balance;
        }
    }

    public double getBalance(){

        return balance;
    }

    public String getAccountHolder(){

        return accountHolder;
    }

}


class BankAccountTest{

    public static void main(String[] args) {
        
        BankAccount ba = new BankAccount();

        ba.setAccountHolder("Chaitanya");
        ba.setBalance(1000);

        System.out.println(ba.getAccountHolder());
        System.out.println(ba.getBalance());

        ba.setBalance(-500);

        System.out.println(ba.getBalance());
    }
}