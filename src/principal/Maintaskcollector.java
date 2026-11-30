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
 * @version 0.0.8-2
 */
public class Maintaskcollector {

    /**Maintaskcollector
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        //VARIABLES
        String menu="";//variable del switch inicial.
        String opciones=" ";//variable del switch para opciones.
        int subopciones=0;
        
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
        
        System.out.println("menu principal taskcollector:\n" + "opc1\n" + "opc2\n" + "opc3\n" + "opc4\n" + "opc5\n");
        opciones = entrada.next();//se usa para selecionar una opcion del switch.
        //subopciones = entrada.nextInt();
        
        switch(opciones){
            case "opc1":
                System.out.println("submenu para BUSCAR:");
                System.out.println("varibles");
                System.out.println("funciones");
                System.out.println("clases");
                break;
            case "opc2":
                System.out.println("submenu para AGREGAR:");
                System.out.println("clases \n"+"paquetes\n"+"proyectos");
                break;
            case "opc3":
                /*System.out.println("""
                                   submenu de VERIFICAR:
                                   si existe...
                                   si esta incompleto...
                                   a donde pertenece...
                                   """);*/
                System.out.println("menu de la opc3:");
                System.out.println("opc1\n"+"opc2\n"+"opc3\n");
                opciones = entrada.next();
                switch(opciones){
                    case "subopc1":
                        System.out.println("esta es la opc1");
                        System.out.println("menu de la subopc1");
                        System.out.println("subopc1\n"+"subopc2\n"+"subopc3\n");
                        break;
                    case "subopc2":
                        System.out.println("esta es la opc2");
                        System.out.println("menu de la subopc2");
                        System.out.println("subopc1\n"+"subopc2\n"+"subopc3\n");
                        break;
                    case "subopc3":
                        System.out.println("esta es la opc3");
                        System.out.println("menu de la subopc3");
                        System.out.println("subopc1\n"+"subopc2\n"+"subopc3\n");
                        break;
                    default:
                        System.out.println("opcion no valida");
                        break;
                }
                break;    
            case "opc4":
                System.out.println("menu de la opc4:");
                System.out.println("opc1\n"+"opc2\n"+"opc3\n");
                opciones = entrada.next();
                switch(opciones){
                    case "subopc1":
                        System.out.println("esta es la opc1");
                        break;
                    case "subopc2":
                        System.out.println("esta es la opc2");
                        break;
                    case "subopc3":
                        System.out.println("esta es la opc3");
                        System.out.println("menu de la subopc3");
                        System.out.println("subopc1\n"+"subopc2\n");
                        break;
                    default:
                        System.out.println("opcion no valida");
                        break;
                        
                }
                
                break;    
            case "opc5":
                System.out.println("submenu para CONECTAR:");
                System.out.println("base de datos");
                System.out.println("a APIS");
                break;    
            default:
                System.out.println("opcion no valida, seleccione una existente");
                break;
           
        }
        
        entrada.close();
        
        
        
        
        
    }
    
}
