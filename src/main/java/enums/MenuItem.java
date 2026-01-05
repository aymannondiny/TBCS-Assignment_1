package enums;

public enum MenuItem {
    CLASSIS_BURGER("Classic Burger", 90.00),
    CHEESE_BURGER("Cheese Burger", 120.00),

    BEEF_PIZZA("Beef Pizza", 450.00),
    PEPPERONI_PIZZA("Pepperoni Pizza", 420.00),

    ALFREDO_PASTA("Alfredo Pasta", 330.00),
    CHICKEN_PASTA("Chicken Pasta", 350.00),

    FRENCH_FRIES("French Fries", 120),
    CHICKEN_NACHOS("Chicken Nachos", 100),

    COCA_COLA("Coca Cola", 60.00),
    SPRITE("Sprite", 60.00),
    BOTTLED_WATER("Bottled Water", 20),

    ICE_CREAM("Ice Cream", 299),
    RED_VELVET_CAKE("Red Velvet Cake", 599);

    private final String name;
    private final double price;
    MenuItem(String name, double price)
    {
        this.name = name;
        this.price = price;
    }

    public String getName()
    {
        return name;
    }
    @Override
    public String toString()
    {
        return String.format("%-25s TK %.2f", name, price);
    }
    public double getPrice()
    {
        return price;
    }

    public static void displayMenu()
    {
        System.out.println("\n=== TASTEBUDS MENU ===");

        System.out.println("BURGERS:");
        for(MenuItem item: values())
        {
            if(item.name().contains("BURGER"))
            {
                System.out.println(" "+ item);
            }
        }

        System.out.println("\nPIZZA:");
        for (MenuItem item : values()) {
            if (item.name().contains("PIZZA")) {
                System.out.println("  " + item);
            }
        }

        System.out.println("\nPASTA:");
        for (MenuItem item : values()) {
            if (item.name().contains("PASTA")) {
                System.out.println("  " + item);
            }
        }

        System.out.println("\nSIDES:");
        for (MenuItem item : values()) {
            if (item.name().contains("FRIES") || item.name().contains("NACHOS")) {
                System.out.println("  " + item);
            }
        }

        System.out.println("\nDRINKS:");
        for (MenuItem item : values()) {
            if (item.name().contains("COLA") || item.name().contains("SPRITE") ||
                    item.name().contains("WATER")) {
                System.out.println("  " + item);
            }
        }

        System.out.println("\nDESSERTS:");
        for (MenuItem item : values()) {
            if (item.name().contains("CAKE") || item.name().contains("ICE_CREAM") || item.name().contains("CHEESECAKE")) {
                System.out.println("  " + item);
            }
        }
        System.out.println();
    }

}
