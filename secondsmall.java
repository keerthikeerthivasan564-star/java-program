class SecondLargest {
    public static void main(String[] args) {

        int a[] = {10, 50, 30, 20, 40};

        // Sorting the array
        for(int i = 0; i < 5; i++) {
            for(int j = i + 1; j < 5; j++) {

                if(a[i] < a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }

        System.out.println("Second largest number = " + a[1]);
    }
}