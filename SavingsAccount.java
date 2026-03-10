/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banking;

/**
 *
 * @author Dipu
 */
public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount() {}

    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }
    public double getInterestRate() { return interestRate; }

    public void setAccountNumber(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
