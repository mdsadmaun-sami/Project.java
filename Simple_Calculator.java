void main()
{
    double a,b;
    String op = IO.readln("Type any operator = ").trim();     // Read operator and remove whitespace
    a = Double.parseDouble(IO.readln("First number = ").trim());        // Read first number, (Double.parseDouble converts String to double)
    b = Double.parseDouble(IO.readln("Second number = ").trim());
    switch(op)
    {
        case "+":
            IO.println("Addition = " + (a+b));
            break;
        case "-":
            IO.println("Subtraction = " + (a-b));
            break;
        case "*":
            IO.println("Multiplication = " + (a*b));
            break;
        case "/":
            IO.println("Division = " + (a/b));
            break;
        default:
            IO.println("Invalid operator");
    }
}
