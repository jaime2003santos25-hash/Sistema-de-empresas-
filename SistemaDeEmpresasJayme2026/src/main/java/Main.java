public class Main {
    public static void main(String[] args) {
        Funcionario gerente = new Gerente("Carlos", 8000);
        Funcionario desenvolvedor =
                new Desenvolvedor("Ana", 5000);
        Funcionario designer = new Designer("João", 4000);
        System.out.println("===== GERENTE =====");
        gerente.exibirDados();
        gerente.trabalhar();
        System.out.println();
        System.out.println("===== DESENVOLVEDOR =====");
        desenvolvedor.exibirDados();
        desenvolvedor.trabalhar();
        designer.exibirDados();
        designer.trabalhar();
        System.out.println();
        System.out.println("===== DESIGNER =====");
        designer.exibirDados();
        designer.trabalhar();
    }
}
