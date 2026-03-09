public class Main {

 public static void main(String[] args){

String[] tipos1 ={"lucha", "acero"};
Pokemon p1 = new Pokemon(448, "Lucario", tipos1, 70, "focus interno", "fuerte");

String [] tipos2={"agua"};
Pokemon p2= new Pokemon(258, "mudkip", tipos2, 50, "torrente", "miedosa");

p1.consumirPS(30);
p2.consumirPS(15);

System.out.println( "ps Lucario: " + p1.obtenerPS());
System.out.println( "ps mudkip: " + p2.obtenerPS());

System.out.println( " habilidad de lucario: " + p1.asignarHabilidad());
System.out.println( " habilidad de mudkip: " + p2.asignarHabilidad());
}
 }