public class Funcionario {
    String nome;
    double salarioBruto;
    double salarioLiquido;

    public Funcionario(String nome, double salarioBruto) {
        this.nome = nome;
        this.salarioBruto = salarioBruto;
        this.salarioLiquido = calcularSalarioLiquido(salarioBruto);
    }

    public Funcionario(String nome) {
        this(nome, 1500);
    }

    public double calcularSalarioLiquido(double salarioBruto) {
        return salarioBruto - (salarioBruto * 0.10);
    }
     
    public void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário Bruto: R$ " + salarioBruto);
        System.out.println("Salário Líquido: R$ " + salarioLiquido);
        System.out.println();
    }
}