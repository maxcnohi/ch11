public class Tile
{
    private char letter;
    private int value;

    public Tile(char letter, int value)
    {
        this.letter = letter;
        this.value = value;
    }

    public char getLetter()
    {
        return letter;
    }

    public int getValue()
    {
        return value;
    }

    public void setLetter(char letter)
    {
        this.letter = letter;
    }

    public void setValue(int value)
    {
        this.value = value;
    }

    public static void printTile(Tile t)
    {
        System.out.println("Letter: " + t.letter + ", Value: " + t.value);
    }

    public String toString()
    {
        return "Letter: " + letter + ", Value: " + value;
    }

    public boolean equals(Object obj)
    {
        if (this == obj)
        {
            return true;
        }
        if (obj == null || !(obj instanceof Tile))
        {
            return false;
        }
        Tile other = (Tile) obj;
        return letter == other.letter && value == other.value;
    }

    public static void main(String[] args)
    {
        Tile t = new Tile('Z', 10);
        printTile(t);
    }
}

