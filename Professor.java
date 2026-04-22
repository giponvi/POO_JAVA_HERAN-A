public class Professor extends Pessoa{
    private  String especialidade;
    private float salario;

    private void receberAumento(float aum){
        this.salario+=aum;
    }
}
