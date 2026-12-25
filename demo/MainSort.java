package demo;

import sorting.Bubblesort;
import sorting.InsertionSort;
import sorting.LinkedList;
import sorting.MergeSort;
import sorting.Node;
import sorting.QuickSort;
import sorting.SelectionSort;
import sorting.ShellSort;

public class MainSort {
    private static LinkedList buildSample() {
        LinkedList list = new LinkedList();
        int[] values = {42, 17, 8, 99, 23, 5};
        for (int v : values) {
            list.add(v);
        }
        return list;
    }

    public static void main(String[] args) {
        System.out.print("BubbleSort   : ");
        LinkedList.display(Bubblesort.sort(buildSample().getHead()));

        System.out.print("SelectionSort: ");
        LinkedList.display(SelectionSort.sort(buildSample().getHead()));

        System.out.print("InsertionSort: ");
        LinkedList.display(InsertionSort.sort(buildSample().getHead()));

        System.out.print("ShellSort    : ");
        LinkedList.display(ShellSort.sort(buildSample().getHead()));

        System.out.print("MergeSort    : ");
        LinkedList.display(MergeSort.sort(buildSample().getHead()));

        System.out.print("QuickSort    : ");
        Node sorted = QuickSort.sort(buildSample().getHead());
        LinkedList.display(sorted);
    }
}
