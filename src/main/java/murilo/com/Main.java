package murilo.com.aula01;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
        System.out.println("Hello World!");

        Carro meuCarro = new Carro("meriva");
        Carro meuCarro2 = new Carro("Virtus");
        Carro meuCarro3 = new Carro("320i");
        System.out.println(meuCarro3.acelerar() + meuCarro3.modelo);

    }
}


