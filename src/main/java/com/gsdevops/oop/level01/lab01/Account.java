package com.gsdevops.oop.level01.lab01;

public class Account {
    private final int accountNumber;
    private final String accountHolderName;
    private double currentBalance;

    public Account(int theAccountNumber, String theAccountHolderName, double theCurrentBalance){
        this.accountNumber = theAccountNumber;
        this.accountHolderName = theAccountHolderName;
        this.currentBalance = theCurrentBalance;
    }

    public void depositMoney(double theAmount){
        this.currentBalance += theAmount;
    }

    public void withdrawMoney(double theAmount){
        this.currentBalance -= theAmount;
    }

    public String getAccountInformation(){
        return """
                Account Name: %s
                Account Number: %s
                Current Balance: $%.2f
                """.formatted(this.accountHolderName, this.accountNumber, this.currentBalance);
    }

    @Override
    public boolean equals(Object obj){
      if(!(obj instanceof Account)){
            return false;
      }
      //if obj is null, the above comparison convers it

      else if (this == obj){
            return true;
        }

      Account other = (Account) obj;
      return this.accountNumber == other.accountNumber;

    }

}
