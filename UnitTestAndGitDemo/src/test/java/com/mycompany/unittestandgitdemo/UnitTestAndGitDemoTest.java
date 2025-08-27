/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.unittestandgitdemo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;

/**
 *
 * @author lab_services_student
 */
public class UnitTestAndGitDemoTest {
   
    public static UnitTestAndGitDemo ut;
   
   
   
    @BeforeAll
    public static void setUpTest(){
        ut = new UnitTestAndGitDemo();
    }

   

    @Test
    public void testCalculateCityTotals() {
       
        String [] Cities = {"Cape Town", "Johannesburg", "Port Elizabeth"};
   
        String [] VehicleTypes = {"Car", "Motorbike"};
       
        int [][] accid = {{2, 4},{3, 3},{4,6}}; // Total of 6 for two rows and 10 for the last
       
        int [] expected = {6, 6, 10};
       
        int [] actual = ut.calculateCityTotals(Cities, VehicleTypes, accid);
       
        assertEquals(expected, actual);
       
    }

    @Test
    public void testGetHighCity() {
       
        String [] Cities = {"Cape Town", "Johannesburg", "Port Elizabeth"};
       
        int[] cityTtals = {18, 87, 16};
       
        String expected = "Johannesburg";
       
        String actual = ut.getHighCity(Cities, cityTtals);
       
        assertEquals(expected, actual);

       
    }
   
   
}