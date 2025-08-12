package Interface;


interface MusicPlayer{
    void play();
    void stop();
    void change();
}

class Spotify implements MusicPlayer{
    public void play(){
        System.out.println("Play Music");
    }
    public void stop(){
        System.out.println("JioSavan : Stop the Music");
    }
    public void change(){
        System.out.println("Change the Music");
    }
    public void podcast(){
        System.out.println("Spotify play podcast");
    }
}
    
class jioSavan implements MusicPlayer{
    public void play(){
        System.out.println("Play Music");
    }
    public void stop(){
        System.out.println("JioSavan : Stop the Music");
    }
    public void change(){
        System.out.println("jioSavan : Change the Music");
    }
    public void shuffle(){
        System.out.println("Shuffle");
    }

}


public class Interface1 {
    public static void main(String[] args) {
        MusicPlayer spot = new Spotify();    //object creation of class spotify using Interface
        spot.play();
        spot.stop();
        spot.change();
        //spot.podcast(); - can not use this method as it is not in interface MusicPlaayer

        Spotify sp = new Spotify();    //Object creation of Spotify class using Spotify class only
        sp.play();
        sp.stop();
        sp.change();
        sp.podcast();   //This method is also Accessible beacuse we are amking object using Spotify class 

    }

}
