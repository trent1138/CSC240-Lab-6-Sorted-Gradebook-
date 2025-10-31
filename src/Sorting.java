public class Sorting {
    public static void selectionSort(Comparable<Student>[] list) {
        int max;
        Comparable<Student> temp;

        for (int index = 0; index < list.length - 1; index++) {
            max = index;
            for (int scan = index + 1; scan < list.length; scan++)
                if (list[scan].compareTo((Student) list[max]) > 0) // Changed to > descending
                    max = scan;

            // Swaps
            temp = list[max];
            list[max] = list[index];
            list[index] = temp;
        }
    }
}