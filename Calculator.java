import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== 사칙연산 계산기 ===");

        while (true) {
            System.out.print("\n첫 번째 숫자 입력 (종료: q): ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("q")) break;

            double num1;
            try {
                num1 = Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("올바른 숫자를 입력하세요.");
                continue;
            }

            System.out.print("연산자 입력 (+, -, *, /): ");
            String operator = scanner.nextLine().trim();

            if (!operator.matches("[+\\-*/]")) {
                System.out.println("올바른 연산자를 입력하세요.");
                continue;
            }

            System.out.print("두 번째 숫자 입력: ");
            double num2;
            try {
                num2 = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("올바른 숫자를 입력하세요.");
                continue;
            }

            double result;
            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "/":
                    if (num2 == 0) {
                        System.out.println("0으로 나눌 수 없습니다.");
                        continue;
                    }
                    result = num1 / num2;
                    break;
                default: continue;
            }

            System.out.printf("결과: %.6g%n", result);
        }

        System.out.println("계산기를 종료합니다.");
        scanner.close();
    }
}
