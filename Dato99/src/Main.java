public class Main {


    public static void main(String[] args) {
        Dato1 dato1 = new Dato1(20251012);
        Dato nyDato = new Dato(dato1.getDag(), dato1.getMaaned(),dato1.getAar());
        dato1.setDatoPlusEn();
        System.out.println(dato1.getDatoen());



    }

}
