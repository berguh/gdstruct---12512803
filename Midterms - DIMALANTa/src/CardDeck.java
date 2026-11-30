public class CardDeck {
    private Player[] stack;
    private int top;

    public CardDeck(int capacity) {
        stack = new Player [capacity];
    }

    public void push(Player card){
        stack [top++] = card;
    }

    public Player pop(){
        Player card = stack [--top];
        stack [top ] = null;
        return card;
    }

    public boolean isEmpty(){ return top == 0;}
    public int size() { return top;}

}