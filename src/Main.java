//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input = new Scanner(System.in).useLocale(Locale.US);

    System.out.print("enter a ");
    double a = input.nextDouble();
    System.out.print("enter b");
    double b = input.nextDouble();
    System.out.print("enter c ");
    double c = input.nextDouble();


    if (a == 0) {
        System.out.print("the variable a cannot be zero ");

    }
    double discriminant = (b * b) - (4 * a * c);
    int rootNumber;
    if (discriminant > 0) {
        rootNumber = 2;

    } else if (discriminant == 0) {
        rootNumber = 1;

    } else {
        rootNumber = 0;

    }
    double x1, x2;
    switch (rootNumber) {

        case 2:
            x1 = (-b - Math.sqrt(discriminant)) / (2 * a);
            x2 = (-b + Math.sqrt(discriminant)) / (2 * a);
            System.out.printf("Two real roots: x1 = %.2f, x2 = %.2f%n", x1, x2);
            break;

        case 1:
            x1 = -b / (2 * a);
            System.out.printf("One real root: x1 = %.2f%n", x1);
            break;

        case 0:
            System.out.println("The equation has no real roots.");
            break;


    }


    RectangleArea ra = new RectangleArea();


    ra.getData();
    ra.computeField();
    ra.fieldDisplay();


    Car myCar = new Car("911 Carrera", "Porsche", 2024, 120000.00, "Red", 5);


    System.out.println("Initial State:");
    System.out.println(myCar.toString());
    System.out.println();


    myCar.sell();


    System.out.println("\nChecking fields individually:");
    System.out.println("Brand: " + myCar.getBrand());
    System.out.println("Model: " + myCar.getModel());
    System.out.println("Year: " + myCar.getYear());
    System.out.println("Price: " + myCar.getPrice());
    System.out.println("Color: " + myCar.getColor());
    System.out.println("Quantity left: " + myCar.getQuantity());


    myCar.setColor("Matte Black");
    myCar.setPrice(125000.00);
    myCar.delivery();


    System.out.println("\nUpdated State:");
    System.out.println(myCar.toString());


    Random numberGenerator = new Random();
    int count = 1;

    int firstNumber = numberGenerator.nextInt(100) + 1;
    int min = firstNumber;
    int max = firstNumber;

    System.out.println("Number 1: " + firstNumber);

    while (count < 10) {
        int current = numberGenerator.nextInt(100) + 1;
        System.out.println("Number " + (count + 1) + ": " + current);

        if (current > max) {
            max = current;
        } else if (current < min) {
            min = current;
        }

        count++;
    }
}












