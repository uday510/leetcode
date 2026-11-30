class Cashier {

    private final int discount;
    private int customer;
    private final int n;
    private final int[] priceFor;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.customer = 0;
        this.discount = discount;
        priceFor = new int[201];
        this.n = n;

        for (int i = 0; i < products.length; i++) {
            priceFor[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customer++;
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += priceFor[product[i]] * amount[i];
        }

        if (customer % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */