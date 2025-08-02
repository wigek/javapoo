package tasks.models; //ruta de la clase 

public class Task { //clase que siempre es publica 
    // atributos - atributos 
    private String name;
    private String description;
    private Boolean status;
    
    //Constructor vacio 
    public Task(){}

    //constructor con parametros 
    public Task(String name, String description, Boolean status){
        this.name= name; //asignacion 
        this.description= description;
        this.status= status;
        //el this hace referencia al contexto de la clase en 
        // este caso los atributos y los metodos 
    }

    //Setters= asignaciones 
    public void setName(String name){ //metodo publico para asignar el valor al atributo main 
        this.name = name;  //asignacion 
    }
     public void setDescription(String description){ //metodo publico para asignar el valor al atributo main 
        this.description = description;  //asignacion 
    }
     public void setStatus(Boolean status){ //metodo publico para asignar el valor al atributo main 
        this.status = status;  //asignacion 
    }
    //Getters= Obtener 
    public String getName(){
        return this.name;
    }
    public String getDescription(){
        return this.description;
    }
    public Boolean getstatus(){
        return this.status;
    }
}
