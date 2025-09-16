public class TestLength {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4, 5};
        int count = 0, i = 0, n;

        try {
            while (true) {
                int temp = a[i];
                count++;
                i++;
            }
        } catch (Exception e) {
            System.out.println("Number of elements in array (by counting) - Keshav Kumar: " + count);
        }

        n = a.length;
        System.out.println("Number of elements (Using inbuilt method length) - Keshav Kumar: " + n);
    }
}