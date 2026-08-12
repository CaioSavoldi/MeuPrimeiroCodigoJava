package Java_curso;


    public class Main {

        public static void test() { System.out.println("Teste"); }

    public static void main(String[] args) {
        carro meuCarro = new Sandero();
        carro meuCarro2 = new mobi();

        SerVivo MeuSer= new Humano();
        MeuSer.respirar();

        meuCarro.acelerar();
        meuCarro2.acelerar();

        carro MeuErrofurado = null;

        try {
            MeuErrofurado.acelerar();

        } catch (NullPointerException exception){
            System.out.println("troca o pneu");
        }
    }
}
