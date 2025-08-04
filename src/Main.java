public class Main {
    public static void main(String[] args) {

        class DivisionClass {
            public float divide (float a, float b) {
                return (a / b);
            }
        }

        class MyClass {
            public int add(int a, int b) {
                return a + b;
            }
        }

        class MyPrintNameClass {
            public static void printMyName() {
                System.out.println("Hello");
                System.out.println("Vlad");
            }
        }

        class NameOfPrgrm {
            public static void PgrmName(){
                System.out.println("   J    a   V     V   a");
                System.out.println("   J   a a   V   V   a a");
                System.out.println("J  J  aaaaa   V V   aaaaa");
                System.out.println(" JJ  a     a   V   a     a");

            }
        }

        class Otherclass {
            public int multiply(int a, int b) {
                return a * b;
            }
        }

        class SubtractionClass {
            public int substract(int a,int b) {
                return (a - b);
            }
        }

        class average{
            public double clctaverage(double a, double b,double c){
                return  (a+b+c)/3.0;
            }
        }



        class newmodel {
            public static void newmodelname(){
                System.out.println(" +^^^^^+ ");
                System.out.println("[| o o |] ");
                System.out.println(" |  ^  |");
                System.out.println(" | '_' |");
                System.out.println(" +_____+");


            }


        }




        class twoNrDivision{
            public double dividenr(double a, double b){
                return a / b;
            }
        }



        class CelsiusTemp {
            public double celsiurtmp(double F){
                return  (5.0/9.0) * (F -32);
            }
        }


        class inchInMeters {
            public double nrMeters(double In){
                return In * 0.0254;
            }
        }







//1
        MyPrintNameClass.printMyName();


//2
        MyClass obj = new MyClass();
        int sum = obj.add(7, 9);
        System.out.println("Sum: " + sum);

        Otherclass object = new Otherclass();
        int multiply = object.multiply(6, 8);
        System.out.println("Multiplication: " + multiply);

        SubtractionClass objs = new SubtractionClass();
        int substraction = objs.substract(35,18);
        System.out.println("Substraction: "+ substraction);

        DivisionClass objd = new DivisionClass();
        float divide = objd.divide(68,9);
        System.out.println("Division "+ divide);


//3

        NameOfPrgrm.PgrmName();



//4
        average avg = new average();
        double average = avg.clctaverage(23,35,12);
        System.out.println("Average " +average);



//5
        newmodel.newmodelname();



//6

        twoNrDivision dvsn = new twoNrDivision();
        double twoNrDivision = dvsn.dividenr(473,57);
        System.out.println("Two number division: " +twoNrDivision);



//7
        CelsiusTemp tmp = new CelsiusTemp();
        double fahrenheit = 105.7;
        double celsius = tmp.celsiurtmp(fahrenheit);
        System.out.println("The Celsius temperature is: "+ celsius);




//8
        inchInMeters mtrs = new inchInMeters();
        double inches = 1035.52;
        double meters = mtrs.nrMeters(inches);
        System.out.println("The number of meters is: "+ meters);




 //9




    }








}
