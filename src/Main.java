import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Producto> lista = new ArrayList<>();
        int opc = 0;
        do {
            System.out.println("\n---------|| SISTEMA DE PRODUCTOS ||---------");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Promedio de precios finales");
            System.out.println("4. Salir");
            System.out.print("Seleccione: ");
            try {
                opc = Integer.parseInt(sc.nextLine());
                if (opc == 1) {
                    System.out.print("Codigo: ");
                    String c = sc.nextLine();
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("Precio base: ");
                    double p = Double.parseDouble(sc.nextLine());
                    while (true) {
                        System.out.println("Tipo 1: Nacional / 2: Importado: ");
                        try {
                            int t = Integer.parseInt(sc.nextLine());
                            if (t == 1) {
                                lista.add(new ProductoNacional(c, n, p));
                                break;
                            } else if (t == 2) {
                                lista.add(new ProductoImportado(c, n, p));
                                break;
                            } else {
                                System.out.println("Tipo no valido");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("ERROR: Ingrese un tipo valido");
                        }
                    }
                } else if (opc == 2) {
                    if (lista.isEmpty()) {
                        throw new DatosInvalidosException("Lista Vacia");
                    }
                    lista.forEach(System.out::println);
                } else if (opc == 3) {
                    if (lista.isEmpty()) {
                        throw new DatosInvalidosException("No se puede calcular el promedio no hay nada ingresado");
                    }
                    double suma = 0;
                    for (Producto pr : lista) {
                        suma += pr.calcularPrecioFinal();
                    }
                    double promedio = suma / lista.size();
                    System.out.println("Promedio: " + promedio);
                } else if (opc == 4) {
                    System.out.println("Saliendo.....");

                } else {
                    System.out.println("OPCION NO VALIDA");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un numero valido");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (DatosInvalidosException e) {
                System.out.println("Aviso: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        } while (opc != 4);

    }
}