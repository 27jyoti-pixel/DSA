class ProductOfNumbers {
    
    List<Integer> l ;

    public ProductOfNumbers() {
        l = new ArrayList<>();
    }
    
    public void add(int num) {
        l.add(num);
    }
    
    public int getProduct(int k) {
        int prod = 1;
        int x = l.size()-1;
        for(int i=0;i<k;i++){
            prod*=l.get(x);
            x--;
        }
        return prod;
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */