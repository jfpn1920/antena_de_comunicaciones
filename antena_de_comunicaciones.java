import java.util.Scanner;
public class antena_de_comunicaciones {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nombres = new String[10];
        String[] ubicaciones = new String[10];
        String[] tipos = new String[10];
        double[] frecuencias = new double[10];
        double[] alturas = new double[10];
        double[] coberturas = new double[10];
        String[] estados = new String[10];
        int total = 0;
        int opcion;
        //---------------------------------------------//
        //--|menu_principal_antena_de_comunicaciones|--//
        //---------------------------------------------//
        do {
            System.out.println("menu principal antenas de comunicaciones");
            System.out.println("1) Registrar antena");
            System.out.println("2) Editar antena");
            System.out.println("3) Listar antenas");
            System.out.println("4) Buscar antena");
            System.out.println("5) Eliminar antena");
            System.out.println("6) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //----------------------//
                //--|registrar_antena|--//
                //----------------------//
                case 1:
                    int id = total + 1;
                    System.out.println("registro de la antena");
                    System.out.println("id de la antena a registrar: " + id);
                    System.out.print("nombre o identificacion: ");
                    nombres[total] = entrada.nextLine();
                    System.out.print("ubicacion: ");
                    ubicaciones[total] = entrada.nextLine();
                    System.out.print("tipo de antena: ");
                    tipos[total] = entrada.nextLine();
                    System.out.print("frecuencia de operacion en MHz: ");
                    frecuencias[total] = entrada.nextDouble();
                    System.out.print("altura en metros: ");
                    alturas[total] = entrada.nextDouble();
                    System.out.print("cobertura en kilometros: ");
                    coberturas[total] = entrada.nextDouble();
                    entrada.nextLine();
                    System.out.print("estado de funcionamiento: ");
                    estados[total] = entrada.nextLine();
                    System.out.println("Antena registrada correctamente.");
                    total++;
                    break;
                //-------------------//
                //--|editar_antena|--//
                //-------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen antenas registradas.");
                        break;
                    }
                    System.out.println("Datos de las antenas");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Ubicacion: " + ubicaciones[i] + " | Tipo: " + tipos[i] + " | Frecuencia: " + frecuencias[i] + " MHz | Altura: " + alturas[i] + " m | Cobertura: " + coberturas[i] + " km | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID de la antena: ");
                    int idBuscar = entrada.nextInt();
                    entrada.nextLine();
                    if (idBuscar >= 1 && idBuscar <= total) {
                        int posicion = idBuscar - 1;
                        System.out.println("Editar el dato de la antena");
                        System.out.print("Nuevo nombre o identificacion: ");
                        nombres[posicion] = entrada.nextLine();
                        System.out.print("Nueva ubicacion: ");
                        ubicaciones[posicion] = entrada.nextLine();
                        System.out.print("Nuevo tipo de antena: ");
                        tipos[posicion] = entrada.nextLine();
                        System.out.print("Nueva frecuencia en MHz: ");
                        frecuencias[posicion] = entrada.nextDouble();
                        System.out.print("Nueva altura en metros: ");
                        alturas[posicion] = entrada.nextDouble();
                        System.out.print("Nueva cobertura en kilometros: ");
                        coberturas[posicion] = entrada.nextDouble();
                        entrada.nextLine();
                        System.out.print("Nuevo estado de funcionamiento: ");
                        estados[posicion] = entrada.nextLine();
                        System.out.println("Antena actualizada correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //--------------------//
                //--|listar_antenas|--//
                //--------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen antenas registradas.");
                    } else {
                        System.out.println("Lista de antenas");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Ubicacion: " + ubicaciones[i] + " | Tipo: " + tipos[i] + " | Frecuencia: " + frecuencias[i] + " MHz | Altura: " + alturas[i] + " m | Cobertura: " + coberturas[i] + " km | Estado: " + estados[i]);
                        }
                    }
                    break;
                //-------------------//
                //--|buscar_antena|--//
                //-------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen antenas registradas.");
                        break;
                    }
                    System.out.println("busqueda de antena");
                    System.out.print("ingresa la id para buscar antena: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("Datos de la antena encontrada:");
                        System.out.println("ID: " + idBusqueda + " | Nombre: " + nombres[posicion] + " | Ubicacion: " + ubicaciones[posicion] + " | Tipo: " + tipos[posicion] + " | Frecuencia: " + frecuencias[posicion] + " MHz | Altura: " + alturas[posicion] + " m | Cobertura: " + coberturas[posicion] + " km | Estado: " + estados[posicion]);
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------//
                //--|eliminar_antena|--//
                //---------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen antenas registradas.");
                        break;
                    }
                    System.out.println("Datos de las antenas");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Ubicacion: " + ubicaciones[i] + " | Tipo: " + tipos[i] + " | Frecuencia: " + frecuencias[i] + " MHz | Altura: " + alturas[i] + " m | Cobertura: " + coberturas[i] + " km | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID de la antena a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            nombres[i] = nombres[i + 1];
                            ubicaciones[i] = ubicaciones[i + 1];
                            tipos[i] = tipos[i + 1];
                            frecuencias[i] = frecuencias[i + 1];
                            alturas[i] = alturas[i + 1];
                            coberturas[i] = coberturas[i + 1];
                            estados[i] = estados[i + 1];
                        }
                        total--;
                        System.out.println("Antena eliminada correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //------------------------------//
                case 6:
                    System.out.println("Gracias por utilizar Antenas de Comunicaciones.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 6);
        entrada.close();
    }
}