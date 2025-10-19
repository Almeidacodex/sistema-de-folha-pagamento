import java.util.concurrent.Callable;

public class PolymorphismTest {

    public static void main(String[]args){
        // atribui uma referencia de superclasse a variavel de superclasse
        CommissionEmployee commissionEmployee = new CommissionEmployee(
                "Sue","Jones","2222-22-2222",10000,.06);

        // atribui uma referencia de subclasse á variavel de subclasse
        BasePlusCommissionEmployee basePlusCommissionEmployee =
                new BasePlusCommissionEmployee(
                        "Bob","Lewis","2233222",5000,.04, 300);

        // invoca toString() no objeto de superclasse á variavel de subclasse
        System.out.printf("%s %s:%n%n%s%n%n",
                "Call CommissionEmployee´s to String with superclass ",
                " reference to superclass object", commissionEmployee.toString());

        // invoca toString() no objeto de subclasse utilizando a variavel de subclasse
        System.out.printf("%s %s:%n%n%s%n%n",
                "Call BasePlusCommissionEmployee´s toString with subclass",
                "reference to subclass",
                basePlusCommissionEmployee.toString());

        // invoca toString no objeto de subclasse utilizando a variavel de superclasse
        CommissionEmployee commissionEmployee2 =
                basePlusCommissionEmployee;

        System.out.printf("%s %s:%n%n%s%n",
                "Call BasePlusCommissionEmployee´s toString with superclass",
                "reference to subclass object ", commissionEmployee2.toString());


    }// fim de main

}// fim de PolymorphismTest
