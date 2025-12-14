
public static class House {
    public int window;
    public int door;

    public void showInfo(){
        System.out.println(window +" Window\n"+door+" Door");
    }

    public void IncreesDoor(int iDor) {
        door+=iDor;
        System.out.println(door +" Door");
    }
    public void deleteWindow(int delete){
        window-=delete;
        System.out.println("Delete window: "+delete +" total window: "+window );
    }
}

public static void main(String[] args){
    House h1 = new House();
    h1.window = 10;
    h1.door = 5;
    h1.showInfo();
    System.out.println("==================");
    h1.IncreesDoor(5);
    System.out.println("end h1===========");


    House h2 = new House();
    h2.window= 2;
    h2.door = 22;
    h2.showInfo();
    h2.IncreesDoor(8);
    System.out.println("end h2===========");

    h2.deleteWindow(1);


}
