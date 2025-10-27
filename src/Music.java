interface Playable{
        public void play();
    }
     class Guitar implements Playable{
        public void play(){
            System.out.println("This is guitar");
        }
    }
   class Piano implements Playable{
        public void play(){
            System.out.println("This is Piano");
        }
    }
    public class Music {
    public static void main(String [] args){
        Playable p = new Guitar();
        Playable p1 = new Piano();
        p.play();
        p1.play();

    }
}
