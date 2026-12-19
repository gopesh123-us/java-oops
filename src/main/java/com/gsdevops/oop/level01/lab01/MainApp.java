package com.gsdevops.oop.level01.lab01;

public class MainApp {
    public static void main(String[] args) {
        Account acc1 = new Account(1001, "John", 5000.00);
        acc1.depositMoney(1000.00);
        acc1.withdrawMoney(500.00);
        String acc1Info = acc1.getAccountInformation();
        System.out.println(acc1Info);
        Account acc2 = new Account(1002, "David", 3000.00);
        acc2.depositMoney(2000.00);
        acc2.withdrawMoney(1000.00);
        String acc2Info = acc2.getAccountInformation();
        System.out.println(acc2Info);

        AccountExperiments.referenceReassignment();
    }

}
