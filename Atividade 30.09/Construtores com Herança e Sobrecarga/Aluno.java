class Aluno extends Pessoa {
    String curso;

    public Aluno(String nome, int idade, String curso) {
        super(nome, idade);
        this.curso = curso;
    }

    public Aluno(String nome, String curso) {
        super(nome, 19);
        this.curso = curso;
    }

    public void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Curso: " + curso);
        System.out.println();
    }
}