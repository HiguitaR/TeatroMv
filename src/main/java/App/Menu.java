package App;

import Exceptions.AsientoInstanciadoException;
import Exceptions.AsientoInvalidoException;
import Exceptions.AsientoLibreException;
import Exceptions.AsientoOcupadoException;
import Service.Teatro;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    private final Teatro polo;
    Scanner sc = new Scanner(System.in);

    public Menu(){
        polo = new Teatro();
    }

    private void showMenu() {
        System.out.println(".:********Menu*********:.");
        System.out.println("1. Reserva de asiento");
        System.out.println("2. Cancelacion de reserva");
        System.out.println("3. Ver estado de asientos");
        System.out.println("4. Ver estadisticas");
        System.out.println("0. Exit");
        System.out.println("-----------------------------");
    }

    public void StartMenu(){
        showMenu();
        int option = sc.nextInt();
        sc.nextLine();
        while(option != 0){
            showMenu();
            try {
                System.out.println(".:***Digite una opcion***:.");
                option = sc.nextInt();
                sc.nextLine();
                switch (option){
                    case 1:
                        reserva();
                        break;
                    case 2:
                        cancelacion();
                        break;
                    case 3:
                        verEstados();
                        break;
                    case 4:
                        estadisticas();
                        break;
                    case 0:
                        System.out.println("Cerrando aplicativo!");
                        break;
                    default:
                        System.out.println("Opcion no valida!");
                        break;
                }
            }catch (InputMismatchException e){
                System.out.println("ERROR: ingrese un numero valido del menu!");

            }
        }
    }

    private void reserva(){
        try {
            System.out.println("Ingrese el numero de fila: ");
            int fila = sc.nextInt();
            sc.nextLine();
            System.out.println("Ingrese el numero de columna: ");
            int columna = sc.nextInt();
            sc.nextLine();
            polo.reservaAsientos(fila, columna);
            System.out.println("Se reservo con exito!");
        } catch (InputMismatchException e){
            System.out.println("ERROR: fila y columna deben ser numeros enteros!");
            sc.nextLine();
        }
        catch (AsientoOcupadoException | AsientoInvalidoException e){
            System.out.println("ERROR: al reservar el asiento" + e.getMessage());
        }
    }

    private void cancelacion(){
        try {
            System.out.println("Ingrese el numero de fila: ");
            int fila = sc.nextInt();
            sc.nextLine();
            System.out.println("Ingrese el numero de columna: ");
            int columna = sc.nextInt();
            sc.nextLine();
            polo.cancelarReserva(fila, columna);
            System.out.println("Se cancelo con exito!");
        } catch (InputMismatchException e) {
            System.out.println("ERROR: fila y columna deben ser numeros enteros!");
            sc.nextLine();
        }
        catch (AsientoLibreException | AsientoInvalidoException e) {
            System.out.println("ERROR: al reservar el asiento" + e.getMessage());
        }
    }

    private void verEstados(){
        System.out.println(Arrays.deepToString(polo.obtenerEstadoAsientos()));
    }

    private void estadisticas(){
        try {
            polo.calcularEstadisticas();
        }catch (AsientoInstanciadoException e){
            System.out.println("ERROR:" + e.getMessage());
        }
    }
}
