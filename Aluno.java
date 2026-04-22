public class Aluno extends Pessoa{
    private int idMatricula;
    private String curso;

    private void cancelarMatricula(){
        System.out.println("Matricula será cancelada");
    }

    public int getIdMatricula() {
        return idMatricula;
    }

    public void setIdMatricula(int idMatricula) {
        this.idMatricula = idMatricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
}
