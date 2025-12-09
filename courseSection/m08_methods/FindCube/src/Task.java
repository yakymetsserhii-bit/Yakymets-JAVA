public class Task {
    public static void main(String[] args) {
        cube(5);
    }

    public static void cube(int n){
        int result = n * n * n;
        System.out.println(n + " * " + n + " * " + n + " = " + result);
    }

}