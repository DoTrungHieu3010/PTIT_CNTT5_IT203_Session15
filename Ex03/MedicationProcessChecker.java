package Ex03;

import java.util.Stack;

public class MedicationProcessChecker {
    private final Stack<String> stack = new Stack<>();

    public void checkProcess(String[] actions) {
        stack.clear();

        for (String a : actions) {
            if (a.equals("push")) stack.push("m");
            else if (a.equals("pop")) {
                if (stack.isEmpty()) {
                    System.out.println("pop rỗng");
                    return;
                }
                stack.pop();
            } else {
                System.out.println("sai lệnh");
                return;
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("chưa xong");
            return;
        }

        System.out.println("Hợp lệ");
    }
}
