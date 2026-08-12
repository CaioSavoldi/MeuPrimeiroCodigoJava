package Java_curso;

public class Humano extends SerVivo {

    public String nome;

    public Humano(){
        super(42);
            this.nome = "caio";
    }

    @Override
    public void respirar() {
        System.out.println("transformando o C02 em Oxigenio");
    }
}

