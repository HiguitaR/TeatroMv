package Service;

import Exceptions.AsientoInstanciadoException;
import Exceptions.AsientoInvalidoException;
import Exceptions.AsientoLibreException;
import Exceptions.AsientoOcupadoException;
import Model.Asiento;
import Model.EstadoAsiento;

public class Teatro {
    private final int FILAS = 10;
    private final int COLUMNAS = 6;
    private Asiento[][] asientos;

    public Teatro(){
        asientos = new Asiento[FILAS][COLUMNAS];
        inicializarAsientos();
    }

    private void inicializarAsientos(){
        for (int i = 0; i < FILAS; i++){
            for (int j = 0; j < COLUMNAS; j++){
                asientos[i][j] = new Asiento();
            }
        }
    }

    public EstadoAsiento[][] obtenerEstadoAsientos(){
        EstadoAsiento[][] estadoAsientos = new EstadoAsiento[FILAS][COLUMNAS];
        for (int i = 0; i < FILAS; i++){
            for (int j = 0; j < COLUMNAS; j++){
                estadoAsientos[i][j] = asientos[i][j].getEstado();
            }
        }

        return estadoAsientos;
    }

    public boolean reservaAsientos(int fila, int columna) throws AsientoInvalidoException,
            AsientoOcupadoException {
        if (isExiste(fila, columna)){
            throw new AsientoInvalidoException("El asiento no existe!");
        }
        if (!isLibre(fila, columna)){
            asientos[fila][columna].setEstado(EstadoAsiento.RESERVADO);
            return true;
        }else{
            throw new AsientoOcupadoException("El asiento esta reservado!");
        }
    }

    private boolean isLibre(int fila, int columna){
        if (isExiste(fila, columna)){
            if (asientos[fila][columna].getEstado().equals(EstadoAsiento.LIBRE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean isExiste(int fila, int columna){
        if (fila < 0 || columna < 0 || fila > FILAS || columna > COLUMNAS) {
            return true;
        }
        return false;
    }

    public boolean cancelarReserva(int fila, int columna) throws AsientoInvalidoException,
            AsientoLibreException {
        if (isExiste(fila, columna)){
            throw new AsientoInvalidoException("El asiento no existe!");
        }
        if (!isLibre(fila, columna)){
            asientos[fila][columna].setEstado(EstadoAsiento.LIBRE);
            return true;
        }else{
            throw new AsientoLibreException("El asiento ya esta libre!");
        }
    }

    public void calcularEstadisticas() throws AsientoInstanciadoException {
        if (asientos == null){
            throw new AsientoInstanciadoException("Aun no se crean los asientos");
        }
        int libres = 0;
        int reservados = 0;
        double porcentaje;

        for (Asiento[] status : asientos){
            for (Asiento asiento : status){
                if (asiento.getEstado().equals(EstadoAsiento.LIBRE)){
                    libres++;
                }else {
                    reservados++;
                }
            }
        }
        porcentaje = (double) (reservados * 100) / libres;
        System.out.printf("Numero de sillas vacias: %d, " +
                "Numero de sillas reservadas: %d, "+
                "Porcentaje de sillas vacias: %.2f \n", libres, reservados, porcentaje);
    }
}
