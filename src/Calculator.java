void main() {
    IO.println("Hello this is my first project : CALCULATOR! ");
    IO.println("=====JAVA CALCULATOR=====");

    IO.println("1. Addition +  " );
    IO.println("2. Substracion - ");
    IO.println("3. Multiplication * ");
    IO.println("4. Division / ");

    int choice = Integer.parseInt(IO.readln("Choose an operation: "));

    if (choice < 1 || choice > 4) {
        IO.println("Invalid operation! Exiting calculator...");
        return;
    }

    var num1 = Double.parseDouble(IO.readln("Enter first number: "));
    var num2 = Double.parseDouble(IO.readln("Enter second number: "));

    double result;

switch (choice){
    case 1 -> result = num1 + num2;
    case 2 -> result = num1 - num2;
    case 3 -> result = num1 * num2;
    case 4 -> { if (num2 == 0){
        IO.println("Cannot divide by zero!");
        return;
    }
        result = num1 / num2;
    }
    default -> {
        IO.println("Invalid operation!");
return;
    }
}
 IO.println("Result: " + result);
}