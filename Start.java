/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.banking;

/**
 *
 * @author Dipu
 */
public class Start {
    public static void main(String[] args) {
        // Create SavingsAccount
        SavingsAccount sa = new SavingsAccount();
        sa.setAccountNumber("11111111");
        sa.setAccountHolderName("OOP1");
        sa.setBalance(10000);
        sa.setInterestRate(7.5);

        // Create FixedAccount
        FixedAccount fa = new FixedAccount();
        fa.setAccountNumber("11111112");
        fa.setAccountHolderName("OOP1");
        fa.setBalance(100000);
        fa.setTenureYear(10);

        // Create Bank
        Bank b = new Bank();
        b.setName("DBBL");
        b.setSavingsAccount(sa);
        b.setFixedAccount(fa);

        // Print all details using get methods
        System.out.println("Bank Name: " + b.getName());
        System.out.println("---------");
        
        System.out.println("Savings Account No: " + b.getSavingsAccount().getAccountNumber());
        System.out.println("Holder: " + b.getSavingsAccount().getAccountHolderName());
        System.out.println("Balance: " + b.getSavingsAccount().getBalance());
        System.out.println("Interest Rate: " + b.getSavingsAccount().getInterestRate());

        System.out.println("----------------");

        System.out.println("Fixed Account No: " + b.getFixedAccount().getAccountNumber());
        System.out.println("Holder: " + b.getFixedAccount().getAccountHolderName());
        System.out.println("Balance: " + b.getFixedAccount().getBalance());
        System.out.println("Tenure Year: " + b.getFixedAccount().getTenureYear());
    }
}