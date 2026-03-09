public class Pokemon {

private int id;
private String nombre;
private String[] tipos;
private double PS;
private String habilidad;
private String naturaleza; 
public Pokemon(int id, String nombre, String[] tipos, double PS, String habilidad, String naturaleza){

this.id=id;
this.nombre= nombre;
this.tipos= tipos;
this.PS= PS;
this.habilidad = habilidad;
this.naturaleza = naturaleza; 

}

public void consumirPS(int cantidad){
PS-= cantidad;
}
public void recuperarPS(int cantidad){
PS += cantidad;
}
public double obtenerPS(){
return PS;
}
public String[] obtenerTipos(){
return tipos;
}
public void asignarHabilidad( String habilidad){
this.habilidad= habilidad;
}
public void asignarNaturaleza( String naturaleza){
this.naturaleza = naturaleza; 
}
public String asignarHabilidad(){
return habilidad;
}
public String asignarNaturaleza(){
return naturaleza;
}

}
