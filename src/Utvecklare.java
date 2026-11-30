public class Utvecklare extends Anställd {
    //variabler 
    private String programmeringsSpråk; 
    private int antalRaderKod;

    //construktor
    Utvecklare(String namn, int månadsLön, String programmeringsSpråk)
    {
        super(månadsLön, namn);
        // this.antalRaderKod=antalRaderKod;
        this.programmeringsSpråk=programmeringsSpråk;
    }
    //metoder
    @Override
       public void arbeta(){
        antalRaderKod+=300;
        System.out.println(namn +" har skrivit "+ antalRaderKod + " i "+ programmeringsSpråk);
    }
}
