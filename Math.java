public class Math {
    private double number1;
    private double number2;
    private double number3;

    public Math(double number1, double number2, double number3) {
        this.number1 = number1;
        this.number2 = number2;
        this.number3 = number3;
    }

    public double add() {
        return number1 + number2 + number3;
    }

    public double devide() {
        return (number1 + number2) / number3;
    }

    public double multiple() {
        return number1 * number2 * number3;
    }

    public double getNumber1() { return number1; }
    public double getNumber2() { return number2; }
    public double getNumber3() { return number3; }
}
