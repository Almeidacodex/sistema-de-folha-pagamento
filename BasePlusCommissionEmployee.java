
// A classe BaseplusCommissionEmployee representa um empregado que recebe
// um salario base alem da comissão



public class BasePlusCommissionEmployee extends CommissionEmployee {

    private double baseSalary;// salario base por semana



    // construtor  de seis argumentos
    public BasePlusCommissionEmployee(String firstName,String lastName,
                                      String socialSecurityNumber,double grossSales,
                                      double commissionRate,double baseSalary){
        super(firstName,lastName,socialSecurityNumber,
                grossSales, commissionRate);


        // se baseSalary é invalido , lança uma exceção
        if (baseSalary < 0.0)
            throw new IllegalArgumentException(
                    "Base Salary must be >= 0.0");
        this.baseSalary = baseSalary;
    }// fim do construtor



    // configura o salario base
    public void setBaseSalary(double baseSalary) {

        if (baseSalary < 0.0)
            throw new IllegalArgumentException(
                    "Base salary must be >= 0.0"
            );

        this.baseSalary = baseSalary;
    }

    // retorna o salario base
    public double getBaseSalary(){
        return this.baseSalary;
    }

    // calcula os lucros
    public double earnings(){
        return getBaseSalary() + super.earnings();
    }

    // retorna a representação de String de BasePlusCommissionEmployee


    @Override
    public String toString() {
        return String.format("%s %s%n%s: %.2f","base salaried",
                super.toString(),"base-salary",getBaseSalary());

    }
}// fim da classe BasePlusCommissionEmployee
