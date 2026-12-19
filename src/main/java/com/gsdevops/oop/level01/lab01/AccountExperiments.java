package com.gsdevops.oop.level01.lab01;

public class AccountExperiments {
    public static void referenceReassignment() {
        Account acc1 = new Account(1001,"John", 5000.00);
        Account acc2 = acc1;
        acc2.depositMoney(1000.00);
        System.out.println(acc1.getAccountInformation() );
        System.out.println(acc2.getAccountInformation());

        acc2 = new Account(1002, "David", 3000.00);
        acc2.depositMoney(500.00);
        System.out.println(acc1.getAccountInformation());
        System.out.println(acc2.getAccountInformation());

        Account acc3 = new Account(1001, "John", 6000.00);
        Account acc4 = acc1;

        System.out.println(acc1 == acc3);
        System.out.println(acc1 == acc4);

        System.out.println(acc1.equals(acc3) );
        System.out.println(acc1.equals(acc4));

    }
}
