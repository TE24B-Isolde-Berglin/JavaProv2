public class Säljare extends Anställd{
 //   variabler
 private int antalSåldaEnheter;

 //construktor 
 Säljare( String namn, int månadsLön){
    super(månadsLön, namn);
    // this.antalSåldaEnheter=antalSåldaEnheter;
 }

//metoder
    @Override 
    public void arbeta(){
    antalSåldaEnheter+=10;
        System.out.println(namn +" har sålt "+ antalSåldaEnheter);
    }
}
