public class Main {
    public static void main(String[] args) {


//1
        Calculator.MyPrintNameClass.printMyName();


//2
        Calculator.MyClass obj = new Calculator.MyClass();
        int sum = obj.add(7, 9);
        System.out.println("Sum: " + sum);

        Calculator.Otherclass object = new Calculator.Otherclass();
        int multiply = object.multiply(6, 8);
        System.out.println("Multiplication: " + multiply);

        Calculator.SubtractionClass objs = new Calculator.SubtractionClass();
        int substraction = objs.substract(35, 18);
        System.out.println("Substraction: " + substraction);

        Calculator.DivisionClass objd = new Calculator.DivisionClass();
        float divide = objd.divide(68, 9);
        System.out.println("Division " + divide);


//3

        Calculator.NameOfPrgrm.PgrmName();


//4
        Calculator.average avg = new Calculator.average();
        double average = avg.clctaverage(23, 35, 12);
        System.out.println("Average " + average);


//5
        Calculator.newmodel.newmodelname();


//6

        Calculator.twoNrDivision dvsn = new Calculator.twoNrDivision();
        double twoNrDivision = dvsn.dividenr(473, 57);
        System.out.println("Two number division: " + twoNrDivision);


//7
        Calculator.CelsiusTemp tmp = new Calculator.CelsiusTemp();
        double fahrenheit = 105.7;
        double celsius = tmp.celsiurtmp(fahrenheit);
        System.out.println("The Celsius temperature is: " + celsius);


//8
        Calculator.inchInMeters mtrs = new Calculator.inchInMeters();
        double inches = 1035.52;
        double meters = mtrs.nrMeters(inches);
        System.out.println("The number of meters is: " + meters);


//9
        Calculator.CalculeViteza.calculeazaViteza(20000, 0, 10, 0);





    }
}











