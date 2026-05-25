public class Funcionario {
    private String nome;
    private String cargo;
    private double salarioBase;
    private double bonus;

    public Funcionario(String nome, String cargo, double salarioBase, double bonus) {
        this.nome = nome;
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.bonus = bonus;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double calcularSalarioFinal() {
        return salarioBase + bonus;
    }

    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("João", "Gerente", 3000.0, 500.0);
        System.out.println("Funcionário: " + funcionario.getNome());
        System.out.println("Cargo: " + funcionario.getCargo());
        System.out.println("Salário Base: R$ " + funcionario.getSalarioBase());
        System.out.println("Bônus: R$ " + funcionario.getBonus());
        System.out.println("Salário Final: R$ " + funcionario.calcularSalarioFinal());
    }
}