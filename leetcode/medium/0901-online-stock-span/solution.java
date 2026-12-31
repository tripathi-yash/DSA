class StockSpanner {

    List<Integer> prices;
    Stack<Integer> stack;
    public StockSpanner() {
        this.prices = new ArrayList<>();
        this.stack = new Stack<>();
    }
    
    public int next(int price) {
        
        prices.add(price);
        int i = prices.size()-1;

        // pop only when current price spans left prices
        while(  !stack.isEmpty() && prices.get(i) >= prices.get(stack.peek())){
            stack.pop();
        }

        int span = (stack.isEmpty()) ? i+1 : // adds 1 if current price is the greatest and spans no one
        i-stack.peek(); // adds the diff i.e., how many prices were spanned

        stack.push(i); 

        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */