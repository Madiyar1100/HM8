package hm8_1;

public class decorator {
    static abstract class Beverage {
        protected String description = "Unknown Beverage";

        public String getDescription() {
            return description;
        }

        public abstract double cost();
    }

    static abstract class BeverageDecorator extends Beverage {
        protected Beverage beverage;

        public BeverageDecorator(Beverage beverage) {
            this.beverage = beverage;
        }

        @Override
        public String getDescription() {
            return beverage.getDescription();
        }
    }

    static class Espresso extends Beverage {
        public Espresso() {
            description = "Espresso";
        }

        @Override
        public double cost() {
            return 2.00;
        }
    }

    static class Tea extends Beverage {
        public Tea() {
            description = "Tea";
        }

        @Override
        public double cost() {
            return 1.50;
        }
    }

    static class Latte extends Beverage {
        public Latte() {
            description = "Latte";
        }

        @Override
        public double cost() {
            return 3.00;
        }
    }

    static class Mocha extends Beverage {
        public Mocha() {
            description = "Mocha";
        }

        @Override
        public double cost() {
            return 3.50;
        }
    }

    static class Milk extends BeverageDecorator {
        public Milk(Beverage beverage) {
            super(beverage);
        }

        @Override
        public String getDescription() {
            return beverage.getDescription() + ", Milk";
        }

        @Override
        public double cost() {
            return beverage.cost() + 0.40;
        }
    }

    static class Sugar extends BeverageDecorator {
        public Sugar(Beverage beverage) {
            super(beverage);
        }

        @Override
        public String getDescription() {
            return beverage.getDescription() + ", Sugar";
        }

        @Override
        public double cost() {
            return beverage.cost() + 0.10;
        }
    }

    static class WhippedCream extends BeverageDecorator {
        public WhippedCream(Beverage beverage) {
            super(beverage);
        }

        @Override
        public String getDescription() {
            return beverage.getDescription() + ", Whipped Cream";
        }

        @Override
        public double cost() {
            return beverage.cost() + 0.75;
        }
    }

    static class Syrup extends BeverageDecorator {
        private final String flavor;
        private final double price;

        public Syrup(Beverage beverage, String flavor) {
            super(beverage);
            this.flavor = flavor;
            this.price = 0.50;
        }

        @Override
        public String getDescription() {
            return beverage.getDescription() + ", " + flavor + " Syrup";
        }

        @Override
        public double cost() {
            return beverage.cost() + price;
        }
    }

    static class Soy extends BeverageDecorator {
        public Soy(Beverage beverage) {
            super(beverage);
        }

        @Override
        public String getDescription() {
            return beverage.getDescription() + ", Soy";
        }

        @Override
        public double cost() {
            return beverage.cost() + 0.60;
        }
    }

    static class Caramel extends BeverageDecorator {
        public Caramel(Beverage beverage) {
            super(beverage);
        }

        @Override
        public String getDescription() {
            return beverage.getDescription() + ", Caramel";
        }

        @Override
        public double cost() {
            return beverage.cost() + 0.65;
        }
    }

    static class Honey extends BeverageDecorator {
        public Honey(Beverage beverage) {
            super(beverage);
        }

        @Override
        public String getDescription() {
            return beverage.getDescription() + ", Honey";
        }

        @Override
        public double cost() {
            return beverage.cost() + 0.30;
        }
    }

    static class Lemon extends BeverageDecorator {
        public Lemon(Beverage beverage) {
            super(beverage);
        }

        @Override
        public String getDescription() {
            return beverage.getDescription() + ", Lemon";
        }

        @Override
        public double cost() {
            return beverage.cost() + 0.25;
        }
    }

    public static void main(String[] args) {
        Beverage drink1 = new Espresso();
        drink1 = new Milk(drink1);
        drink1 = new Sugar(drink1);
        printOrder(drink1);

        Beverage drink2 = new Latte();
        drink2 = new Soy(drink2);
        drink2 = new Caramel(drink2);
        drink2 = new WhippedCream(drink2);
        printOrder(drink2);

        Beverage drink3 = new Mocha();
        drink3 = new Syrup(drink3, "Chocolate");
        drink3 = new Milk(drink3);
        printOrder(drink3);

        Beverage drink4 = new Tea();
        drink4 = new Lemon(drink4);
        drink4 = new Honey(drink4);
        printOrder(drink4);

        Beverage drink5 = new Latte();
        drink5 = new Syrup(drink5, "Vanilla");
        drink5 = new Syrup(drink5, "Hazelnut");
        drink5 = new WhippedCream(drink5);
        drink5 = new Sugar(drink5);
        drink5 = new Soy(drink5);
        printOrder(drink5);
    }

    private static void printOrder(Beverage beverage) {
        System.out.printf("Order: %s%nTotal cost: $%.2f%n%n", beverage.getDescription(), beverage.cost());
    }
}
