// Figura 9.4: CommissiomEmployee.java
// A classe CommissionEmployee representa um empregado que recebeu um
// percentual das vendas brutas


public class CommissionEmployee extends Employee {



    private double grossSales;// vendas brutas semanais
    private double commissionRate; // porcentagem da comissão

    public CommissionEmployee(String firstName,String lastName,String socialSecurityNumber,double grossSales, double commissionRate) {
        super(firstName,lastName,socialSecurityNumber);


        // se grossSales é invalido,lança uma exceção
        if(grossSales <0.0)
            throw new IllegalArgumentException("Gross sales must be >=0");

        // se commissionRate é invalido lança uma exceção
        if(commissionRate<=0 || commissionRate >=1.0)
            throw new IllegalArgumentException("commission rate must be >0.0 and <1.0");


        this.grossSales  = grossSales;
        this.commissionRate= commissionRate;


    }// fim do construtor.



    // configura a quantidade de vendas brutas
    public void setGrossSales(double grossSales){
        if(grossSales<0)
            throw new IllegalArgumentException(
                    "Gross sales must be >=0.0");
        this.grossSales = grossSales;
    }

    // retorna a quantidade de vendas brutas
    public double getGrossSales(){
        return this.grossSales;

    }

    // configura a taxa de comissão
    public void setCommissionRate(double commissionRate){
        if(this.commissionRate<= 0.0)
            throw  new IllegalArgumentException(
                    "Commission rate must be >0.0 and <1.0"
            );
        this.commissionRate = commissionRate;
    }

    // retorna a taxa de comissão
    public double getCommissionRate(){
        return this.commissionRate;
    }

    // calcula os lucros
    public double earnings(){
        return getCommissionRate() * getGrossSales();
    }

    // retorna a representação String do objeto CommissionEmployeee


    @Override
    public String toString(){
        return String.format("%s: %s%n%s: $%,.2f; %s: %.2f",
                "comission Employee", super.toString(),
                "gross sales",getGrossSales(),
                "comission rate", getCommissionRate());
    }

}// fim da classe CommissionEmployee
