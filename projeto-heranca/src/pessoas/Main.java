package pessoas;

public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("Luiza", 28, "F", 7865, "Infermagem");
        Professor p1 = new Professor("Beth", 60, "F", "Biologia", 3500.00);
        Funcionario f1 = new Funcionario("Pedro", 20, "M", "Advocacia", true);
        Fornecedor forn1 = new Fornecedor("Lúcia", 35, "F", 9580, 3000);

        System.out.println("Aluno: " + a1.getNome() + " - Curso: " + a1.getCurso());
        System.out.println("Professor: " + p1.getNome() + " - Salário: " + p1.getSalario());
        System.out.println("Funcionário: " + f1.getNome() + " - Trabalhando: " + f1.isTrabalhando());
        System.out.println("Fornecedor: " + forn1.getNome() + " - Saldo: " + forn1.obterSaldo());
    }
}
