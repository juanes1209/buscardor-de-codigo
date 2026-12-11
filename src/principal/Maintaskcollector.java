/*
 * PARA BUSCAR ENTRE TODOS LOS ZIP DE LAS ACTIVIDADES Y ENTREGABLE,EVALUACIONES O DEMAS DE LAS MATERIAS DE PROGRAMACION.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
    [{()}]
 */
package principal;
import java.util.Scanner;

/**
 * este es la case donde se muestra o imprimen los los MENUS u OPCIONES del proyecto.
 * @author jcvel
 * @version 0.0.14
 */
public class Maintaskcollector {

    /**Maintaskcollector
     * @param args the command line arguments
     */
     
    public static void main(String[] args) {
        // TODO code application logic here
        
        //VARIABLES
        int menu = 0;
        String opciones;//variable del switch principal.
        int subopciones=0;//variable para switch de opciones.
        int condicion = 0;//varible para el uso del while
        
        //INSTANCIAS
        
        //OBJETOS
        Scanner entrada = new Scanner (System.in);
        
        //METODOS de VISUALIZACION
        /*
        me
        System.out.println("menu de opciones del taskcoletor \n "
        );
        System.out.println("buscar");
        System.out.println("agregar");
        System.out.println("verificar");
        System.out.println("categorias");
        System.out.println("conectar");
        */
        
        System.out.println("seleccione una de las siguientes opciones:\n" + "BUSCAR\n" + "AGREGAR\n" + "VERIFICAR\n" + "CATEGORIAS\n" + "CONECTAR\n" + "SALIDA\n");
        opciones = entrada.nextLine();//se usa para selecionar una opcion del switch.
        
        while (!opciones.equals("opc0")){
            switch(opciones){
                case "opc1":
                    System.out.println("menu para BUSCAR:");
                    System.out.println("varibles");
                    System.out.println("funciones");
                    System.out.println("clases");
                    System.out.println("regresar al menu principal");
                    break;
                case "opc2":
                    System.out.println("menu para AGREGAR:");
                    System.out.println("clases \n"+"paquetes\n"+"proyectos\n"+"regresar al menu principal\n");
                    break;
                case "opc3":
                    /*System.out.println("""
                                       submenu de VERIFICAR:
                                       1 si existe...
                                       2 si esta incompleto...
                                       3 a donde pertenece...
                                       -1 regresaar al menu principal
                                       """);*/
                    System.out.println("menu para VERIFICAR:");
                    System.out.println("a donde pertenece\n"+"si existe\n"+"esta incompleto\n"+"regresar al menu principal\n");
                    opciones = entrada.nextLine();
                    switch(opciones){
                        case "subopc1":
                            System.out.println("menu de la subopc (a donde pertenece)");
                            System.out.println("la variable\n"+"la funcion\n"+"la clase\n"+"el paquete\n"+"regresar al menu anterior\n");
                            break;
                        case "subopc2":
                            System.out.println("menu de la subopc (si existe)");
                            System.out.println("la funcion\n"+"la clase\n"+"el paquete\n"+"regresar al menu anterior\n");
                            break;
                        case "subopc3":
                            System.out.println("menu de la subopc (esta incompleto)");
                            System.out.println("la funcion\n"+"el condicional\n"+"el ciclo\n"+"la estructura de datos\n"+"regresar al menu anterior\n");
                            break;
                        default:
                            System.out.println("opcion no encontrada");
                            break;
                    }
                    break;    
                case "opc4":
                    System.out.println("menu para CATEGORIAS:");
                    System.out.println("agregar categoria\n"+"cuantas categorias hay\n"+"a que categoria pertenece\n"+"regresar al menu principal\n");
                    opciones = entrada.nextLine();
                    switch(opciones){
                        case "subopc1":
                            System.out.println("subopc1 (agregar categoria)");
                            System.out.println("regresar al menu anterior");
                            break;
                        case "subopc2":
                            System.out.println("subopc2 (cuantas categorias hay o existen)");
                            System.out.println("regresar al menu anterior");
                            break;
                        case "subopc3":
                            System.out.println("menu de la subopc (a que categoria pertenece)");
                            System.out.println("la clase\n" + "el paquete\n"+"regresar al menu anterior");
                            break;
                        default:
                            System.out.println("opcion no encontrada");
                            break;
                    }
                    break;    
                case "opc5":
                    System.out.println("menu para CONECTAR:");
                    System.out.println("base de datos");
                    System.out.println("a APIS");
                    System.out.println("regresar al menu principal");
                    break;    
                default:
                    System.out.println("opcion no valida, seleccione una existente");
                    break;

            }
            System.out.println(" ");//se usa para que el while no sea infinito y se puede cumplir la condicion (se deja vacio por presentacion)
            opciones = entrada.nextLine();
            
        }
        
        System.out.println("Fin del programa");
        
        entrada.close();//se usa para cerrar el scanner.
        
        
    }
    
}
