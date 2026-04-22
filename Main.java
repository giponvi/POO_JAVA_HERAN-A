void main() {
    Pessoa p1 = new Pessoa();
    Aluno p2 = new Aluno();


    p1.setNome("Pessoa 1");
    p1.setSexo("M");
    p1.setIdade(12);
    p2.setNome("Pessoa 2");
    p2.setSexo("F");
    p2.setIdade(12);

    p1.fazerAniversario();
    System.out.println(p1.toString());

    p2.setCurso("Mat");
    System.out.println(p2.getCurso());
}
