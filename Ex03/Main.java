package Ex03;

public class Main {
    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();

        String[] case1 = {"push", "push", "pop", "pop"};
        String[] case2 = {"push", "pop", "pop"};
        String[] case3 = {"push", "push", "pop"};

        System.out.println("Test 1:");
        checker.checkProcess(case1);

        System.out.println("Test 2:");
        checker.checkProcess(case2);

        System.out.println("Test 3:");
        checker.checkProcess(case3);
    }
}