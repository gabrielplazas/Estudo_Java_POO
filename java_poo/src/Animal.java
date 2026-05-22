public class Animal {
    String nome;
    String Classe;
    String familia;
    int idade;
    boolean estado;
    double caloria;
    double forca;


    // Métodos do animal:

    public void nascer(String n, String c, String f) {
        this.nome = n;
        this.Classe = c;
        this.familia = f;
        this.idade = 0;
        this.estado = true;
        this.caloria = 10;
        this.forca = 10.0;
    }

    public void morrer(){
        this.forca = 0.0;
        this.estado = false;
        System.out.println("Morto");
    }

    public void correr(){
        if(this.estado && this.forca > 10.0 && this.caloria > 10){
            caloria = caloria - 10;
            forca = forca - 10.0;

            // senao se:

            if (estado){
                System.out.println("O animal está morto.");

                if (caloria < 10){
                    System.out.println("O animal está com pouca caloria.");

                    if (caloria > 10.0){
                        System.out.println("O animal está exausto.");
                    }
                }
                
            }
        }
    }


    public void comer(){


    }


    public void dormir(){
        if(estado){
            caloria = caloria - 5;
            forca = forca + 20.0;
            
        }
        System.out.println("O animal está morto.");
    }


    // public void dormir(){
    //     if(this.estado){
    //         this.caloria = 10;
    //         this.forca = 10.0;
    //     }
    // }
}
