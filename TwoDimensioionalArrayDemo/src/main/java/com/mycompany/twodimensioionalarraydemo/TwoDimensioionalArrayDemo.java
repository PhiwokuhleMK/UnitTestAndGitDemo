/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.twodimensioionalarraydemo;

/**
 *
 * @author lab_services_student
 */
public class TwoDimensioionalArrayDemo {

    public static void main(String[] args) {
       //declare a empty 2D array 
       //declare a populated 2D array(Hint: for 1D int [] 1D = {1,2,3})
       //move / transvers through the empty Array and populate ( with same value )
       //create a method that prints an array format => 1, 2 <= first row
       //                                           3, 4 <= second row 
       // call print method and pass an array to that method
       
       int [][] arr1 = new int[4][4];
       
       int [][] arr2 = {{1,2,3,4},
                        {5,6,7,8}};
/**
 * Breath first traversal
 * move through the columns of a row before you move down 
 */

for (int i = 0; i < arr1.length ; i++){
    for (int j = 0;j < arr1[0].length ; j++ ){
        arr1[i][j] = 1;
    }
    }
    PrintArray(arr2);
    System.out.println("----------");
    PrintArray(arr1);
    
    
    //get thr total of each roe
    for( int row = 0 ; row < arr2.length; row++ ){
        int total = 0;
        for ( int col = 0; col < arr2[0].length;col ++){
            total += arr2[row][col];
        }
        System.out.println("total for row "+ row + " is "+total);
    }
    for ( int col = 0; col < arr2.length; col++){
        int total = 0;
        for( int row = 0; row < arr2.length; row++){
            total+= arr2[row][col];
        }
        System.out.println("total for col " + col + " is "+ total);
    }
}
public static void PrintArray(int[][] arr ){
    for (int i = 0 ; i < arr.length ; i++){
        for ( int j = 0; j< arr[0].length;j++){
            System.out.print(arr[i][j] + ",");
        }
        System.out.println("\n");
    }
   
    }

}                   

