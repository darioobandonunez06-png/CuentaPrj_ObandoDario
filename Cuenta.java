import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta {
  // Atributos de instancia:
  private String codCuenta;
  private double saldo;
  private String nombreCuentaHabiente;
  private String fechaCreacion;
  private int cantDepositosRealizados;
  private int cantRetirosExitososRealizados;
  // Atributos de clase:
  private static int cantCuentasCreadas = 0;
  
  public Cuenta(double pSaldo) {
      this(null, pSaldo);
  }
  
  public Cuenta(String nombreCuentaHabiente, double pSaldo) {
    this.nombreCuentaHabiente = nombreCuentaHabiente;
    saldo = pSaldo;
    fechaCreacion = generarFechaCreacion();
    cantCuentasCreadas += 1;
    codCuenta = "cta-" + cantCuentasCreadas;
  }
  
  private String generarFechaCreacion() {
    Date fecha = new Date(System.currentTimeMillis());
    DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
    return formatoFecha.format(fecha);
  }
  
  public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
    nombreCuentaHabiente = pNombreCuentaHabiente;
  }

  public String getCodCuenta() {
    return codCuenta;
  }
  
  public double getSaldo() {
    return saldo;
  }
  
  public double depositar(double monto) {
    if (monto > 0) {
      saldo += monto;
      cantDepositosRealizados += 1;
    }
    return saldo;
  }
  
  public double retirar(double monto) {
    if (validarRetiro(monto)) {
      saldo -= monto;
      cantRetirosExitososRealizados += 1;
    }
    return saldo;
  }
  
  private boolean validarRetiro(double monto) {
    return monto > 0 && monto <= saldo;
  }
  
  public static int getCantCuentasCreadas() {
    return cantCuentasCreadas;
  }
  
  public String toString() {
    String msg = "";
    msg += "====Ficha de la cuenta==== \n";
    msg += "Codigo: " + codCuenta + " \n";
    msg += "Nombre cuenta habiente: " + (nombreCuentaHabiente != null ? nombreCuentaHabiente : "No asignado") + " \n";
    msg += String.format("Saldo actual: %.2f \n", saldo);
    msg += "Fecha de creacion: " + fechaCreacion + " \n";
    msg += "Depositos realizados: " + cantDepositosRealizados + " \n";
    msg += "Retiros exitosos realizados: " + cantRetirosExitososRealizados + " \n";
    msg += "\n";
    return msg;
  }

}