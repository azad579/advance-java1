/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banking;

/**
 *
 * @author Dipu
 */
public class Bank {
    private String name;
    private SavingsAccount sa;
    private FixedAccount fa;

    public Bank() {}

    public void setName(String name) { this.name = name; }
    public void setSavingsAccount(SavingsAccount sa) { this.sa = sa; }
    public void setFixedAccount(FixedAccount fa) { this.fa = fa; }

    public String getName() { return name; }
    public SavingsAccount getSavingsAccount() { return sa; }
    public FixedAccount getFixedAccount() { return fa; }

    void setName(String dbbl) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
