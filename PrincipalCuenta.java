import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalCuenta {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    List<Cuenta> cuentas = new ArrayList<>();
    int actual = -1; // indice de la cuenta seleccionada
    
    System.out.println("======================================");
    System.out.println("   CLI de Prueba - Clase Cuenta");
    System.out.println("======================================");

    boolean salir = false;
    while (!salir) {
      System.out.println("\nMenu principal");
      System.out.println("1) Crear cuenta");
      System.out.println("2) Conocer cantidad de cuentas creadas");
      System.out.println("3) Listar cuentas");
      System.out.println("4) Seleccionar cuenta actual");
      System.out.println("5) Asignar nombre del cuenta habiente");
      System.out.println("6) Depositar en la cuenta actual");
      System.out.println("7) Retirar de la cuenta actual");
      System.out.println("8) Consultar saldo de la cuenta actual");
      System.out.println("9) Consultar estado de la cuenta actual (toString)");
      System.out.println("0) Salir");
      System.out.print("Opcion: ");
      String op = sc.nextLine().trim();
      
      switch (op) {
          
        case "1": { // Crear cuenta
          System.out.print("Saldo inicial: ");
          String lineaSaldo = sc.nextLine().trim();
          double saldo;
          try {
            saldo = Double.parseDouble(lineaSaldo);
          } catch (NumberFormatException e) {
            System.out.println("Numero invalido, se usara 0.0");
            saldo = 0.0;
          }
          System.out.print("Nombre del cuenta habiente (enter si no desea asignar aun): ");
          String nombre = sc.nextLine().trim();
          Cuenta c;
          if (nombre.isEmpty()) {
            c = new Cuenta(saldo);
          } else {
            c = new Cuenta(nombre, saldo);
          }
          cuentas.add(c);
          actual = cuentas.size() - 1;
          System.out.println("Cuenta creada y seleccionada (indice: " + actual + " )" );
          break;
        }
        
        case "2": { // Cantidad de cuentas creadas
          System.out.println("Cantidad total de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
          break;
        }
        
        case "3": { // Listar cuentas
          if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas creadas");
          } else {
            System.out.println("Listado de cuentas: ");
            for (int i = 0; i < cuentas.size(); i++) {
              System.out.println("Indice " + i + ":");
              System.out.println(cuentas.get(i).toString());
            }
          }
          break;
        }
        
        case "4": { // Seleccionar cuenta actual
          if (cuentas.isEmpty()) {
            System.out.println("Debe crear una cuenta primero");
            break;
          }
          System.out.print("Indice de la cuenta a seleccionar: ");
          String idxS = sc.nextLine().trim();
          try {
            int idx = Integer.parseInt(idxS);
            if (idx >= 0 && idx < cuentas.size()) {
              actual = idx;
              System.out.println("Cuenta indice " + actual + " seleccionada");
            } else {
              System.out.println("Indice fuera de rango");
            }
          } catch (NumberFormatException e) {
            System.out.println("Indice inválido");
          }
          break;
        }
        
        case "5": { // Asignar nombre
          if (actual < 0 || cuentas.isEmpty()) {
            System.out.println("Debe crear y seleccionar una cuenta primero");
            break;
          }
          System.out.print("Nuevo nombre del cuenta habiente: ");
          String nombre = sc.nextLine().trim();
          cuentas.get(actual).setNombreCuentaHabiente(nombre);
          System.out.println("Nombre asignado correctamente");
          break;
        }

        case "6": { // Depositar
          if (actual < 0 || cuentas.isEmpty()) {
            System.out.println("Debe crear y seleccionar una cuenta primero");
            break;
          }
          System.out.print("Monto a depositar: ");
          String s = sc.nextLine().trim();
          double monto;
          try {
            monto = Double.parseDouble(s);
          } catch (NumberFormatException e) {
            System.out.println("Numero invalido, no se deposito");
            break;
          }
          double nuevoSaldo = cuentas.get(actual).depositar(monto);
          System.out.printf("Deposito realizado. Saldo actual: %.2f%n", nuevoSaldo);
          break;
        }
        
        case "7": { // Retirar
          if (actual < 0 || cuentas.isEmpty()) {
            System.out.println("Debe crear y seleccionar una cuenta primero");
            break;
          }
          System.out.print("Monto a retirar: ");
          String s = sc.nextLine().trim();
          double monto;
          try {
            monto = Double.parseDouble(s);
          } catch (NumberFormatException e) {
            System.out.println("Numero invalido, no se retiro");
            break;
          }
          double saldoAntiguo = cuentas.get(actual).getSaldo();
          double nuevoSaldo = cuentas.get(actual).retirar(monto);
          if (nuevoSaldo == saldoAntiguo) {
            System.out.println("No se pudo realizar la transaccion");
          } else {
            System.out.printf("Retiro realizado. Saldo actual: %.2f%n", nuevoSaldo); 
          }
          break;
        }
        
        case "8": { // Consultar saldo
          if (actual < 0 || cuentas.isEmpty()) {
            System.out.println("Debe crear y seleccionar una cuenta primero");
            break;
          }
          System.out.printf("Saldo actual: %.2f%n", cuentas.get(actual).getSaldo());
          break;
        }

        case "9": { // Consultar estado (toString)
          if (actual < 0 || cuentas.isEmpty()) {
            System.out.println("Debe crear y seleccionar una cuenta primero");
            break;
          }
          System.out.println(cuentas.get(actual).toString());
          break;
        }

        case "0": { // Salir
          salir = true;
          System.out.println("Saliendo...");
          break;
        }
        
        default:
          System.out.println("Opcion no valida");
      }  
    }
    sc.close();
  }
}