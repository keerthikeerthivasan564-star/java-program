class ThirdSmallest {
    public static void main(String[] args) {

        int a[] = {50, 10, 30, 20, 40};

        // Sorting the array
        for(int i = 0; i < 5; i++) {
            for(int j = i + 1; j < 5; j++) {

                if(a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }

        System.out.println("Third smallest number = " + a[2]);
    }
}