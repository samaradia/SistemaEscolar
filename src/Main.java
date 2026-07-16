public class Main {
    public static void main(String[] args) {
        Aluno aluno1 =  new Aluno("Lucas",16, 10.00);
        Aluno aluno2 = new Aluno("las", 16, 9.0);

        Docente docente1 = new Docente("Marta", 40, "Matemática");
        Docente docente2 = new Docente("Marta", 40, "Matemática");

        aluno1.exibirDados();
        aluno2.exibirDados();
        docente1.exibirDados();
        docente1.exibirDados();


    }
}