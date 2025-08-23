package consolGame;

public class Randoms {
    public static int randomNumber(int start, int end){
        return (((int)(Math.random()*100)+start)%(end+1));
    }

    public static int randomNumber(int end){
        return (((int)(Math.random()*100))%(end+1));
    }

}
