class Cashier {
    int count = 1;
    int a = 0;
    int b = 0;
    int[] products;
    int[] prices;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        a = n;
        b = discount;
        this.products = products;
        this.prices = prices;
    }

    public double getBill(int[] product, int[] amount) {
        double sum = 0;

        for (int i = 0; i < product.length; i++) {
            int c = 0;

            for (int j = 0; j < products.length; j++) {
                if (product[i] == products[j]) {
                    c = prices[j] * amount[i];
                    break;
                }
            }

            sum += c;
        }

        if (count % a == 0) {
            sum = sum - (sum * b / 100.0);
        }

        count++;

        return sum;
    }
}