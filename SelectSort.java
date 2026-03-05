package javaPack;

import java.util.Scanner;

public class SelectSort {
    private int numertered;
    Scanner allinput = new Scanner(System.in);

    public SelectSort(int numamount) {
        this.numertered = numamount;
    }

    public String EnterNum() {
        String selectvalues;
        int[] selectarray = new int[numertered];

        for (int i = 0; i < selectarray.length; i++) {
            System.out.print("Enter a number: ");
            selectarray[i] = allinput.nextInt();
        }

        selectvalues = PrintArray(selectarray);
        return selectvalues;
    }

    private String PrintArray(int[] selarr) {
        String printvalarray = "";

        for (int j = 0; j < selarr.length; j++) {
            if (j == 0) {
                printvalarray = printvalarray.trim() + selarr[j];
            } else {
                printvalarray = printvalarray + "," + selarr[j];
            }
        }

        String newselectarray = SelectionSort(selarr);

        printvalarray = "Original array: " + printvalarray + "\n" +
                        "Sorted array: " + newselectarray;

        return printvalarray;
    }
    
    private String SelectionSort(int[] arrsel)
    {
        int storeval = 0, storeindex = 0;
        String sortedarray = "";

        for (int k = 0; k < arrsel.length - 1; k++)
        {
            storeindex = k;

            for (int m = k + 1; m <= arrsel.length - 1; m++)
            {
                if (arrsel[m] < arrsel[storeindex])
                {
                    storeindex = m;
                }
            }

            storeval = arrsel[storeindex];
            arrsel[storeindex] = arrsel[k];
            arrsel[k] = storeval;
        }

        for (int j = 0; j <= arrsel.length - 1; j++)
        {
            if (j == 0)
            {
                sortedarray = sortedarray.trim() + arrsel[j];
            }
            else
            {
                sortedarray = sortedarray + " ; " + arrsel[j];
            }
        }

        return sortedarray;
    }
}