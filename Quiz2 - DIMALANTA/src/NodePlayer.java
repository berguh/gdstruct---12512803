public class NodePlayer {

    private Player player;
    private NodePlayer nextPlayer;
    private NodePlayer previousPlayer;

    public NodePlayer(Player player)
    {
        this.player = player;
    }

    public Player getPlayer()
    {
        return player;
    }

    public void setPlayer(Player player)
    {
        this.player = player;
    }

    public NodePlayer getNextPlayer()
    {
        return nextPlayer;
    }

    public void setNextPlayer(NodePlayer nextPlayer)
    {
        this.nextPlayer = nextPlayer;
    }

    public NodePlayer getPreviousPlayer()
    {
        return previousPlayer;
    }

    public void setPreviousPlayer(NodePlayer previousPlayer)
    {
        this.previousPlayer = previousPlayer;
    }

}
