package OOPs;
class pokemon{
    int power;
    String type;
    pokemon (String type , int power){
        this.power = power;
        this.type = type;
    }
    pokemon(){}

    void print(){
        System.out.println(this.power + " " + this.type);
    }
}
class strongpokemon extends pokemon{
    String speed ;
}
class legendrypokemon extends pokemon{
    String ability;
}
public class inheritance {
    static void main() {
        legendrypokemon mewtwo = new legendrypokemon();
        mewtwo.ability = "Pressure";
        pokemon pikachu = new pokemon();
        mewtwo.print();
        pikachu.print();
    }
}
