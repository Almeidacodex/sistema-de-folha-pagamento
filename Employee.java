public abstract class Employee {

    private final String firstName;
    private final String lastName;
    private final String socialSecurityNumber;

    // construtor

    public Employee(String firstName, String lastName, String socialSecurityNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.socialSecurityNumber = socialSecurityNumber;
    }

    // retorna o nome
    public String getFirstName() {
        return this.firstName;
    }

    // retorna o sobrenome
    public String getLastName(){
        return this.lastName;
    }

    // retorna o numero do seguro social


    public String getSocialSecurityNumber() {
        return  this.socialSecurityNumber;
    }

    // retorna a representação de String do objeto Employee
    @Override
    public String toString(){
        return String.format("%s %s%nsocial security number: %s",
                getFirstName(),getLastName(),getSocialSecurityNumber());
    }

    // O metodo abstrato deve ser sobrescrito pelas subclasses corretas
    public abstract double earnings ();// nenhuma implementação aqui
}
