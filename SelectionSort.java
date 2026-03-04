package javaPack;

import java.util.Scanner;

public class SelectionSort {

    static Scanner allInput = new Scanner(System.in);

    public static void main(String[] args) {
        SelectInput();
    }

    public static void SelectInput() {
        System.out.print("How many numbers will you be entering? ");
        int amountnum = allInput.nextInt();

        if (amountnum == 0 || amountnum < 0) {
            System.out.println("Invalid input");
            SelectInput();
        } else {
            SelectSort selsort = new SelectSort(amountnum);
            System.out.print("The sorted array is " + selsort.EnterNum());
        }
    }
}
