package Java_curso;

public class Sandero implements carro{

    final int limiteDeVelocidade = 150;

    public int velocidadeatual = 0;

    @Override
    public void acelerar() {
        if(this.velocidadeatual < this.limiteDeVelocidade) {
            this.velocidadeatual += 10;
            System.out.println ("acelerando a 50 km");
        }

        System.out.println ("Velocidade atual" + this.velocidadeatual);
    }

    @Override
    public void frear() {

    }

    @Override
    public void parar() {

    }
}
