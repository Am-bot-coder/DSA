class Cashier {

    int discA = 0;
    int n;
    int d;
    Map<Integer,Integer>m = new HashMap<>();
    

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.d = discount;        
        for(int i=0;i<products.length;i++){
            m.put(products[i],prices[i]);
        }

    }
    
    public double getBill(int[] product, int[] amount) {
        discA++;
        int pn = product.length;
        double bill=0.0;
        for(int i=0;i<pn;i++){
            bill = bill+(m.get(product[i])*amount[i]);
        }
        if(discA %n == 0){
            bill = bill * ((100.0-this.d)/100.0);            
        }
        return bill;
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */