public class Calculator {


    public static class DivisionClass {
        public float divide (float a, float b) {
            return (a / b);
        }
    }

    public static class MyClass {
        public int add(int a, int b) {
            return a + b;
        }
    }

    public static class MyPrintNameClass {
        public static void printMyName() {
            System.out.println("Hello");
            System.out.println("Vlad");
        }
    }

    public static class NameOfPrgrm {
        public static void PgrmName(){
            System.out.println("   J    a   V     V   a");
            System.out.println("   J   a a   V   V   a a");
            System.out.println("J  J  aaaaa   V V   aaaaa");
            System.out.println(" JJ  a     a   V   a     a");

        }
    }

    public static class Otherclass {
        public int multiply(int a, int b) {
            return a * b;
        }
    }

    public static class SubtractionClass {
        public int substract(int a,int b) {
            return (a - b);
        }
    }

    public static class average{
        public double clctaverage(double a, double b,double c){
            return  (a+b+c)/3.0;
        }
    }



    public static class newmodel {
        public static void newmodelname(){
            System.out.println(" +^^^^^+ ");
            System.out.println("[| o o |] ");
            System.out.println(" |  ^  |");
            System.out.println(" | '_' |");
            System.out.println(" +_____+");


        }


    }




    public static class twoNrDivision{
        public double dividenr(double a, double b){
            return a / b;
        }
    }



    public static class CelsiusTemp {
        public double celsiurtmp(double F){
            return  (5.0/9.0) * (F -32);
        }
    }


    public static class inchInMeters {
        public double nrMeters(double In){
            return In * 0.0254;
        }
    }


    public static class CalculeViteza {

        public static void calculeazaViteza(double distanta, int ore, int minute, int secunde) {
            int timpTotalSecunde = (ore * 3600) + (minute * 60) + secunde;
            double vitezaMps = distanta / timpTotalSecunde;
            double vitezaKmph = vitezaMps * 3.6;
            double vitezaMph = vitezaMps * 2.23694;
            System.out.println("Viteza (m/s): " + vitezaMps);
            System.out.println("Viteza (km/h): " + vitezaKmph);
            System.out.println("Viteza (mph): " + vitezaMph);}

    }}

