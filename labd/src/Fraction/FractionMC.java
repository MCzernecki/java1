package Fraction;

import java.util.Scanner;

public class FractionMC {
    private int num;
    private int den;

    public FractionMC(int num, int den) {
        if(den == 0)
        {
            throw new IllegalArgumentException("Mianownik nie moze byc 0");
        }
        this.den = den;
        this.num = num;
        correction();
    }

    public FractionMC() {
        this.num = 0;
        this.den = 1;
    }
    public FractionMC(int num) {
        this.num = num;
        this.den = 1;
    }

    public FractionMC(FractionMC f) {
        this.num = f.getNum();
        this.den = f.getDen();
    }

    public int getDen() {
        return den;
    }
    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public void setDen(int den) {
        if(den <= 0)
        {
            throw new IllegalArgumentException("Mianownik musi byc wiekszy od 0");
        }
        this.den = den;
        correction();
    }

    public void setFrac(int num, int den) {
        if(den <= 0)
        {
            throw new IllegalArgumentException("Mianownik musi byc wiekszy od 0");
        }
        this.num = num;
        this.den = den;
        correction();
    }

    @Override
    public String toString() {
        return num + "/" + den;
    }

    private void correction()
    {
        if (den < 0)
        {
            den = -den;
            num = -num;
        }
    }

    private int nwd(int a, int b)
    {
        while (b != 0)
        {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    public void reduce()
    {
        int d = nwd(Math.abs(num), den);
        num = num/d;
        den = den/d;
    }

    public void reduce(int d)
    {
        if (d <= 0)
        {
            throw new IllegalArgumentException("Mianownik musi byc wiekszy od 0");
        }
        num = num / d;
        den = den / d;
    }

    public void equivalent(int w)
    {
        if (w <= 0)
        {
            throw new IllegalArgumentException("Wspolczynnik musi byc wiekszy od 0");
        }
        num = num * w;
        den = den * w;
    }

    public FractionMC mult(FractionMC f)
    {
        int n = this.getNum() * f.getNum();
        int d = this.getDen() * f.getDen();
        FractionMC res = new FractionMC(n, d);
        res.reduce();
        return res;
    }

    public FractionMC mult(int w)
    {
        int n = this.getNum() * w;
        return new FractionMC(n, this.getDen());
    }

    public static FractionMC product(FractionMC f1, FractionMC f2)
    {
        return new FractionMC(f1.num * f2.num, f1.den * f2.den);
    }
    public static FractionMC product(FractionMC f1, int a)
    {
        return new FractionMC(f1.num * a, f1.getDen());
    }
    public static FractionMC product(int a, FractionMC f1)
    {
        return new FractionMC(f1.num * a, f1.getDen());
    }
    public static FractionMC product(int a, int b)
    {
        return new FractionMC(a*b);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
        {
            return true;
        }
        if (obj == null || getClass() != obj.getClass())
        {
            return false;
        }
        FractionMC f = (FractionMC) obj;

        FractionMC a = new FractionMC(this.num, this.den);
        FractionMC b = new FractionMC(f.num, f.den);
        a.reduce();
        b.reduce();
        return a.num == b.num && a.den == b.den;
    }

    @Override
    public int hashCode() {
        FractionMC t = new  FractionMC(this.num, this.den);
        t.reduce();
        int res = 17;
        res = 31 * res + t.num;
        res = 31 * res + t.den;
        return res;
    }
    
    public double doubleValue()
    {
        return (double)num / den;
    }

    public float floatValue()
    {
        return (float)num / den;
    }

    public static double toDouble(FractionMC f)
    {
        return (double)f.num / f.den;
    }

    public static float  toFloat(FractionMC f)
    {
        return (float)f.num / f.den;
    }

    public FractionMC(String str)
    {
        str = str.trim();

        if (str.contains("/"))
        {
            int index = str.indexOf("/");
            int num = Integer.parseInt(str.substring(0, index).trim());
            int den = Integer.parseInt(str.substring(index + 1).trim());
            if(den==0)
            {
                throw new IllegalArgumentException("Mianownik nie moze byc 0");
            }
            this.num = num;
            this.den = den;
        } else if(str.contains(".")) {
            int index = str.indexOf(".");
            String calkowita = str.substring(0, index).trim();
            String dziesietna = str.substring(index + 1).trim();
            int den = (int)Math.pow(10, dziesietna.length());
            int num = Integer.parseInt(calkowita+dziesietna);
            this.num = num;
            this.den = den;
        } else if(str.contains(",")) {
            int index = str.indexOf(",");
            String calkowita = str.substring(0, index).trim();
            String dziesietna = str.substring(index + 1).trim();
            int den = (int)Math.pow(10, dziesietna.length());
            int num = Integer.parseInt(calkowita+dziesietna);
            this.num = num;
            this.den = den;
        } else {
            int num = Integer.parseInt(str.trim());
            this.num = num;
            this.den = 1;
        }
        correction();
        reduce();
    }

    public static FractionMC valueOf(int x)
    {
        return new FractionMC(x);
    }

    public static FractionMC valueOf(int x, int y)
    {
        return new FractionMC(x, y);
    }

    public static FractionMC valueOf(float x)
    {
        return new FractionMC(""+x);
    }

    public static FractionMC valueOf(double x)
    {
        return new FractionMC(""+x);
    }

    public static FractionMC valueOf(String s)
    {
        return new FractionMC(s);
    }

    public static void main(String[] args) {
       /* System.out.println("Tworzenie ułamka 3/4:");
        FractionMC frac1 = new FractionMC(3, 4);
        System.out.println("Ułamek frac1: " + frac1);

        System.out.println("\nZmiana licznika na 5:");
        frac1.setNum(5);
        System.out.println("Po zmianie: " + frac1);

        System.out.println("\nZmiana mianownika na 7:");
        frac1.setDen(7);
        System.out.println("Po zmianie: " + frac1);

        System.out.println("\nZmiana całego ułamka na 2/9:");
        frac1.setFrac(2, 9);
        System.out.println("Po zmianie: " + frac1);

        System.out.println("\nPobieranie licznika i mianownika:");
        System.out.println("Licznik: " + frac1.getNum());
        System.out.println("Mianownik: " + frac1.getDen());

        System.out.println("\nPróba ustawienia mianownika na 0 (oczekiwany wyjątek):");
        try {
            frac1.setDen(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Błąd: " + e.getMessage());
        }
        FractionMC frac2 = new FractionMC();
        System.out.println("Ułamek frac2: " + frac2);
        FractionMC frac3 = new FractionMC(3);
        System.out.println("Ułamek frac3: " + frac3);

        FractionMC a = new FractionMC(2, 3);
        System.out.println("Obiekt a" + a);
        FractionMC b = new FractionMC(a);
        System.out.println("Obiekt b" + b);
        FractionMC c = a;
        System.out.println("Obiekt c" + c);

        System.out.println("a == b " + (a == b));
        System.out.println("a == c " + (a == c));
        System.out.println("b == c " + (b == c));

        FractionMC fx = new FractionMC(-3, 4);
        FractionMC fy = new FractionMC(3, -4);
        System.out.println("Obiekt fx " + fx);
        System.out.println("Obiekt fy " + fy);

        FractionMC fs = new FractionMC(6, 12);
        System.out.println("Obiekt fs " + fs);
        fs.reduce();
        System.out.println("Obiekt fs po skroceniu " + fs);
        fs.equivalent(5);
        System.out.println("Obiekt fs po rozszerzeniu przez 5 " + fs);
        fs.reduce(2);
        System.out.println("Obiekt fs po skroceniu przez 2 " + fs);
        System.out.println("fs*fx " + fs.mult(fx));
        System.out.println("fy*2 " + fy.mult(2));

        FractionMC f1 = new FractionMC(2, 3);
        FractionMC f2 = new FractionMC(5, 4);

        FractionMC res1 = product(f1, f2);
        System.out.println("f1 × f2 = " + res1);

        FractionMC res2 = product(f1, 6);
        System.out.println("f1 × 6 = " + res2);

        FractionMC res3 = product(7, f2);
        System.out.println("7 × f2 = " + res3);

        FractionMC res4 = product(3, 8);
        System.out.println("3 × 8 = " + res4);

        FractionMC f11 = new FractionMC(12, 27);
        FractionMC f21 = new FractionMC(20, 45);
        FractionMC f31 = new FractionMC(4, 9);
        FractionMC f41 = new FractionMC(5, 8);

        System.out.println("f11 = " + f11);
        System.out.println("f21 = " + f21);
        System.out.println("f31 = " + f31);
        System.out.println("f41 = " + f41);

        System.out.println("f11.equals(f21): " + f11.equals(f21)); 
        System.out.println("f21.equals(f31): " + f21.equals(f31));
        System.out.println("f11.equals(f31): " + f11.equals(f31));
        System.out.println("f11.equals(f41): " + f11.equals(f41));
        System.out.println("f11.equals(null): " + f11.equals(null));

        FractionMC f = new FractionMC(3, 4);
        FractionMC g = new FractionMC(2, 5);

        System.out.println("f.doubleValue() = " + f.doubleValue());
        System.out.println("g.floatValue() = " + g.floatValue());

        System.out.println("FractionIN.toDouble(g) = " + FractionMC.toDouble(g));
        System.out.println("FractionIN.toFloat(f) = " + FractionMC.toFloat(f));

        FractionMC str1 = new FractionMC("4/7");
        FractionMC str2 = new FractionMC("5");
        FractionMC str3 = new FractionMC("2.45");
        FractionMC str4 = new FractionMC("2,45");

        System.out.println("a = " + str1);
        System.out.println("b = " + str2);
        System.out.println("c = " + str3);
        System.out.println("d = " + str4);

        FractionMC a1 = FractionMC.valueOf(5);
        FractionMC a2 = FractionMC.valueOf(6, 8);
        FractionMC a3 = FractionMC.valueOf(2.75f);
        FractionMC a4 = FractionMC.valueOf(3.125);
        FractionMC a5 = FractionMC.valueOf("4/6");

        System.out.println("a1 = " + a1);
        System.out.println("a2 = " + a2);
        System.out.println("a3 = " + a3);
        System.out.println("a4 = " + a4);
        System.out.println("a5 = " + a5); */

        Scanner sc = new Scanner(System.in);
        System.out.println("Podaj ulamek: ");
        String input = sc.nextLine();

        try {
            FractionMC fr = FractionMC.valueOf(input);
            System.out.println("Odczytany ulamek: "+fr);
        } catch (Exception e) {
            System.out.println("Blad");
        }
        sc.close();
    }


}
