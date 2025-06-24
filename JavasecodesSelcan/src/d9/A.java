package d9;

public class A {
    public static void main(String[] args) {
        int[] a = {4, 1, 7, 3, 5};

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] < a[j]) {
                    int r = a[i];
                    a[i] = a[j];
                    a[j] = r;
                }
            }
        }

        for (int x : a)
            System.out.println(x);
    }
}
