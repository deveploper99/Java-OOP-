
public static class ThisKeyWord {

    String name;
    public void changeName(String newName){
        name= newName;
    }


}

public static void main(String[] args){

    ThisKeyWord thisKeyWord = new ThisKeyWord();
    thisKeyWord.name = "rassel";
    System.out.println(thisKeyWord.name);
    System.out.println("==================");
    thisKeyWord.changeName("Abir");
    System.out.println(thisKeyWord.name);

}
