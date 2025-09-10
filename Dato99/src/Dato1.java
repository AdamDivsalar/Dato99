public class Dato1
{
    private int datoen;// Format: YYYYMMDD

    private int dag;

    private int maaned;

    private int aar;

    public Dato1() {}  // Default constructor

    public Dato1(int enDato)
    {
        datoen = enDato;
    }


    // Dette er konstruktøren, som indeholder de 3 parametre og forklare at det er int.
    public Dato1(int dag, int maaned, int aar){
        this.dag = dag;
        this.maaned = maaned;
        this.aar = aar;
    }

    public int getDatoen()
    {
        return datoen;
    }


    public int getAar()
    {
        int aar = 0;
        aar = getDatoen() / 10000;
        return aar;
    }

    public int getAarKort()
    {
        return getDatoen() / 10000;
    }

    public int getMaaned()
    {
        return ((getDatoen()/ 100)%100);
    }

    public int getDag()
    {
        return getDatoen() % 100;
    }

    public int getKvartal()
    {
        int maaned = 0;
        maaned = getMaaned();
        int kvartal = (maaned - 1)/3 + 1;
        return kvartal;
    }

    public int getKvartalKort()
    {
        return (getMaaned() - 1) / 3 + 1;
    }

    public boolean skudAar()
    {
        if (getAar() % 4 != 0)
            return false;
        if (getAar() % 100 == 0 && getAar() % 400 != 0 )
            return false;
        return true;
    }

    public boolean valid()
    {
        if (getDatoen() < 17000301)
            return false;
        if (getMaaned() < 1 || getMaaned() > 12)
            return false;
        if (getDag() < 1 || getDag() > 31)
            return false;
        if (getMaaned() == 2 && !skudAar() && getDag() > 28)
            return false;
        if (getMaaned() == 2 && skudAar() && getDag() > 29)
            return false;
        if (getDag() > 30 && (getMaaned() == 4 || getMaaned() == 6 || getMaaned() == 9 || getMaaned() == 11))
            return false;
        return true;
    }

    public int dagIAar()
    {
        int skudDag = 0;
        if (skudAar())
            skudDag = 1;
        if (getMaaned() == 1)
            return getDag();
        if (getMaaned() == 2)
            return getDag() + 31;
        if (getMaaned() == 3)
            return getDag() + 59 + skudDag;
        if (getMaaned() == 4)
            return getDag() + 90 + skudDag;
        if (getMaaned() == 5)
            return getDag() + 120 + skudDag;
        if (getMaaned() == 6)
            return getDag() + 151 + skudDag;
        if (getMaaned() == 7)
            return getDag() + 181 + skudDag;
        if (getMaaned() == 8)
            return getDag() + 212 + skudDag;
        if (getMaaned() == 9)
            return getDag() + 243 + skudDag;
        if (getMaaned() == 10)
            return getDag() + 273 + skudDag;
        if (getMaaned() == 11)
            return getDag() + 304 + skudDag;
        if (getMaaned() == 12)
            return getDag() + 334 + skudDag;
        return -1;
    }

    public int dagIAarSw()
    {
        int skudDag = 0;
        if (skudAar())
            skudDag = 1;

        switch(getMaaned())
        {
            case 1:
                return getDag();
            case 2:
                return getDag() + 31;
            case 3:
                return getDag() + skudDag + 59;
            case 4:
                return getDag() + skudDag + 90;
            case 5:
                return getDag() + skudDag + 120;
            case 6:
                return getDag() + skudDag + 151;
            case 7:
                return getDag() + skudDag + 181;
            case 8:
                return getDag() + skudDag + 212;
            case 9:
                return getDag() + skudDag + 243;
            case 10:
                return getDag() + skudDag + 273;
            case 11:
                return getDag() + skudDag + 304;
            default:
                return getDag() + skudDag + 334;
        }
    }

    public int dagIAarArr()
    {
        int[] arr = {0,0,31,59,90,120,151,181,212,243,273,304,334};
        int skudDag = 0;
        if (skudAar() && getMaaned() > 2)
            skudDag = 1;
        return getDag() + skudDag + arr[getMaaned()];
    }

    public void setDatoPlusEn(){
        datoen++;

        valid(); Dato()


    }
}
