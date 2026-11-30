public class Anställd {
    //variabler
    protected String namn;
    protected int månadsLön;

    //construktor 
    Anställd(int månadsLön, String namn)
    {
        this.månadsLön=månadsLön;
        this.namn=namn;
    }
    public int getMånadslön(){
        return månadsLön;
    }

    //metoder 
    public void arbeta(){
        System.out.println(namn +" arbetar");
    }
}
