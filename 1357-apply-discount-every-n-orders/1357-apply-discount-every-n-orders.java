class Cashier {

    int dist = 0;
    int[] price = new int[2001];
    int n = 0;
    int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        dist = discount;
        this.n = n;
        for(int i=0;i<prices.length;i++){
            price[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        count++;
        for(int i=0;i<product.length;i++){
            bill+=(amount[i]*price[product[i]]);
        }

        if(count%n==0){
            return bill*((100.0-dist)/100.0);
        }
        
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */