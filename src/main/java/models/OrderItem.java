package models;

import enums.MenuItem;

public class OrderItem {
    private MenuItem menuItem;
    private int quantity;

    public OrderItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public double getSubTotal()
    {
        return menuItem.getPrice() * quantity;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }
    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return String.format("%-25s x%d TK .2f", menuItem.getName(), quantity, getSubTotal());
    }
}
