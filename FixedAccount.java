/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banking;

/**
 *
 * @author Dipu
 */
public class FixedAccount extends Account {
    private int tenureYear;

    public FixedAccount() {}

    public void setTenureYear(int tenureYear) { this.tenureYear = tenureYear; }
    public int getTenureYear() { return tenureYear; }

    @Override
    public void setAccountNumber(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
