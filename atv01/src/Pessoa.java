import java.util.Calendar;

public class Pessoa {
    String nome;
    int idade;
    String sobrenome;
    double altura;
    double peso;
    double IMC;
    Data data_nascimento; 




    public double getIMC() {
        return IMC;
    }
    public void setIMC(double iMC) {
       this.IMC = iMC;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }
    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }

    public Pessoa(String nome, String sobrenome, int idade, double altura, double peso, double IMC) {
    this.nome = nome;
    this.sobrenome = sobrenome;
    this.idade = idade;
    this.altura = altura;
    this.peso = peso;
    this.IMC = IMC;
    }


    public Pessoa(String nome2, String sobrenome2, Data dataNasc, double altura2, double peso2) {
        //TODO Auto-generated constructor stub
    }
    public void calculaIMC() {
        this.IMC = this.peso / (this.altura * this.altura);
    }

    public void InformaObesidade(){
        if (this.IMC < 18.5) {
            System.out.println("A pessoa está abaixo do peso.");
        } else if (this.IMC >= 18.5 && this.IMC <= 24.9) {
            System.out.println("A pessoa está com peso normal.");
        } else if (this.IMC >= 25 && this.IMC <= 29.9) {
            System.out.println("A pessoa está com sobrepeso.");
        } else if (this.IMC >= 30 && this.IMC <= 34.9) {
            System.out.println("A pessoa está com obesidade grau 1.");
        } else if (this.IMC >= 35 && this.IMC <= 39.9) {
            System.out.println("A pessoa está com obesidade grau 2.");
        } else {
            System.out.println("A pessoa está com obesidade grau 3.");
        }

    }

   
    public int calculaIdade(Data nasc) {
        Calendar hoje = Calendar.getInstance();
        int idadeCalculada = hoje.get(Calendar.YEAR) - nasc.ano;
        
        if (hoje.get(Calendar.MONTH) + 1 < nasc.mes || 
           (hoje.get(Calendar.MONTH) + 1 == nasc.mes && hoje.get(Calendar.DAY_OF_MONTH) < nasc.dia)) {
            idadeCalculada--;
        }
        return idadeCalculada;
    }



}