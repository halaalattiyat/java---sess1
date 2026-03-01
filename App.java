public class App {
    public static void main(String[] args) {
        double n1, n2, n3;
        if (args.length >= 3) {
            try {
                n1 = Double.parseDouble(args[0]);
                n2 = Double.parseDouble(args[1]);
                n3 = Double.parseDouble(args[2]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid arguments. Using default values.");
                n1 = 6;
                n2 = 3;
                n3 = 2;
            }
        } else {
            n1 = 6;
            n2 = 3;
            n3 = 2;
        }

        Math math = new Math(n1, n2, n3);
        System.out.println("add: " + math.add());
        System.out.println("devide: " + math.devide());
        System.out.println("multiple: " + math.multiple());
    }
}
