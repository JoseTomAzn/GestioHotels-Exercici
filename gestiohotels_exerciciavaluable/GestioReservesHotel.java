package gestiohotels_exerciciavaluable;

import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * EXERCICI: Gestió de Reserves d'Hotel (Mòdul de Programació — DAM)
 *
 * Esquelet inicial. Implementa TOTA la lògica dins d'aquesta classe
 * (o en altres classes del mateix paquet, sempre que aquesta sigui la
 * classe principal amb el mètode main).
 *
 * IMPORTANT: no canvies el nom del paquet, el nom del fitxer ni el nom
 * de la classe: les proves automàtiques ho requereixen.
 */
public class GestioReservesHotel {

    // TODO: constants del sistema
    // - Capacitat inicial: Estàndard = 30, Suite = 20, Deluxe = 10
    // - IVA = 21 (%)

    // TODO: estructures de dades (HashMap, ArrayList...) per a
    // - Preus habitacions: Estàndard 50€, Suite 100€, Deluxe 150€
    // - Preus serveis: Esmorzar 10€, Gimnàs 15€, Spa 20€, Piscina 25€
    // - Disponibilitat per tipus d'habitació
    // - Reserves (clau = codi de reserva de 3 dígits)

    // Variables globals
    static Scanner sc = new Scanner(System.in);

    static double[] preusHabitacions = new double[3];
    static double[] preusServeis = new double[4];

    static int[] habitacionsTotals = new int[3];
    static int[] habitacionsLliures = new int[3];

    static boolean esmorzar = false;
    static boolean gimnas = false;
    static boolean spa = false;
    static boolean piscina = false;

    static double totalBrut;
    static double totalNet;

    static HashMap<Integer, ArrayList<String>> reserves = new HashMap<>();

    public static void main(String[] args) {

        int op;

        inicialitzarPreus();
        mostrarInventari();

        do {
            mostrarMenu();
            op = sc.nextInt();

            gestionarOpcio(op);
        } while (op != 6);

    }

    public static void inicialitzarPreus() {

        // Preus habitacions
        preusHabitacions[0] = 50;// Estàndard
        preusHabitacions[1] = 100;// Suite
        preusHabitacions[2] = 150;// Deluxe

        // Preus serveis
        preusServeis[0] = 10;// Esmorzar
        preusServeis[1] = 15;// Gimnàs
        preusServeis[2] = 20;// Spa
        preusServeis[3] = 25;// Piscina

        // Nombre total habitacions
        habitacionsTotals[0] = 30;// Estàndard
        habitacionsTotals[1] = 20;// Suite
        habitacionsTotals[2] = 10;// Deluxe

        // Habitacions lliures
        habitacionsLliures[0] = 30;// Estàndard
        habitacionsLliures[1] = 20;// Suite
        habitacionsLliures[2] = 10;// Deluxe

    }

    public static void mostrarInventari() {
        System.out.println("===== Habitacions disponibles =====");
        if (habitacionsLliures[0] == habitacionsTotals[0]) {
            System.out.println("Habitacions Estàndard disponibles: " + habitacionsLliures[0]);
        } else if (habitacionsLliures[0] == 0) {
            System.out.println("No queden habitacions Estàndard disponibles");
        } else {
            System.out.println("Habitacions Estàndard disponibles: " + habitacionsLliures[0] + "Reservades: "
                    + (habitacionsTotals[0] - habitacionsLliures[0]));
        }

        if (habitacionsLliures[1] == habitacionsTotals[1]) {
            System.out.println("Habitacions Suite disponibles: " + habitacionsLliures[1]);
        } else if (habitacionsLliures[1] == 0) {
            System.out.println("No queden habitacions Suite disponibles");
        } else {
            System.out.println("Habitacions Suite disponibles: " + habitacionsLliures[1] + "Reservades: "
                    + (habitacionsTotals[1] - habitacionsLliures[1]));
        }

        if (habitacionsLliures[2] == habitacionsTotals[2]) {
            System.out.println("Habitacions Deluxe disponibles: " + habitacionsLliures[2]);
        } else if (habitacionsLliures[2] == 0) {
            System.out.println("No queden habitacions Deluxe disponibles");
        } else {
            System.out.println("Habitacions Deluxe disponibles: " + habitacionsLliures[2] + "Reservades: "
                    + (habitacionsTotals[2] - habitacionsLliures[2]));
        }
        System.out.println();
    }

    public static void mostrarMenu() {
        System.out.println("===== Gestió de Reserves d'Hotel =====");
        System.out.println("1. Reservar una habitació");
        System.out.println("2. Alliberar una habitació");
        System.out.println("3. Consultar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir");
        System.out.println("Selecciona una opció:");
    }

    public static void gestionarOpcio(int opcio) {
        switch (opcio) {

            case 1:
                reservarHabitacio();
                break;

            case 2:
                alliberarHabitacio();
                break;

            case 3:
                consultarDisponibilitat();
                break;

            case 4:
                obtindreReserva();
                break;

            case 5:
                obtindreReservaPerTipus();
                break;

            case 6:
                System.out.println("Gracies per utilitzar el servei de gestió. Adeu!");
                break;

            default:
                System.out.println("Opció no vàlida.");

        }

    }

    public static void reservarHabitacio() {// Aquesta funcio es el centre neuralgic on comença cada reserva

        totalBrut = 0;// Iniciats a 0 al principi de cada reserva
        totalNet = 0;

        esmorzar = false;// Iniciats a false al principi de cada reserva
        gimnas = false;
        spa = false;
        piscina = false;

        System.out.println("===== Reserva d'habitació =====");
        System.out
                .printf(
                        "1. Estàndard. " + "(" + habitacionsLliures[0] + " disponibles): %.2f€%n", preusHabitacions[0]);
        System.out.printf("2. Suite " + "(" + habitacionsLliures[1] + " disponibles): %.2f€%n", preusHabitacions[1]);
        System.out.printf("3. Deluxe " + "(" + habitacionsLliures[2] + " disponibles): %.2f€%n", preusHabitacions[2]);
        System.out.println("0. Sortir");

        String tipusHabitacio = seleccionarHabitacio(sc.nextInt());

        ArrayList<String> dadesReserva = new ArrayList<>();
        dadesReserva.add(tipusHabitacio);
        if (!tipusHabitacio.equals("")) {

            int op;

            do {
                reservaServei();
                op = sc.nextInt();
                seleccionarServei(op, dadesReserva);
            } while (op != 0);

            totalNet = totalBrut * 1.21;
            dadesReserva.add(Double.toString(totalBrut)); // Afegim el total brut i el total net a la llista.
                                                          // Especialment important que siguen els ultims dos elements
                                                          // en afegir a la llista per poder-los recuperar desprès
                                                          // fàcilment
            dadesReserva.add(Double.toString(totalNet));

            int codi = generarCodiReserva(); // Assignem a codi el valor aleatori que genera generarCodiReserva solament
                                             // si s'ha triat una opció que correspón a unahabitació
            reserves.put(codi, dadesReserva);// Ara el hashmap representara una parella codi-llista. En teoria a la
                                             // llista el primer nom guardat será el de l'habitació. Desprès, el mètode
                                             // seleccionar servei li passarà stings de text a la llista segons el
                                             // servei afegit

            System.out.println("Reserva creada");
            System.out.println("Codi de reserva: " + codi);
            System.out.printf("Preu sense impostos: %.2f€%n", totalBrut);
            System.out.printf("Preu total: %.2f€%n", totalNet);
        }
    }

    public static String seleccionarHabitacio(int opcio) {
        switch (opcio) {
            case 1:// Estandard
                if (habitacionsLliures[0] > 0) {
                    habitacionsLliures[0]--;
                    totalBrut += preusHabitacions[0];
                    return "Estàndard";
                } else {
                    System.out.println("No queden habitacions disponibles");
                    return "";
                }

            case 2:// Suite
                if (habitacionsLliures[1] > 0) {
                    habitacionsLliures[1]--;
                    totalBrut += preusHabitacions[1];
                    return "Suite";
                } else {
                    System.out.println("No queden habitacions disponibles");
                    return "";
                }

            case 3:// Deluxe
                if (habitacionsLliures[2] > 0) {
                    habitacionsLliures[2]--;
                    totalBrut += preusHabitacions[2];
                    return "Deluxe";
                } else {
                    System.out.println("No queden habitacions disponibles");
                    return "";
                }

            case 0:// Sortir
                return "";

            default:
                System.out.println("Opció no vàlida");
                return "";
        }
    }

    public static void reservaServei() {

        System.out.println("===== Serveis =====");
        System.out.printf("1. Esmorzar %.2f€%n", preusServeis[0]);
        System.out.printf("2. Gimnàs %.2f€%n", preusServeis[1]);
        System.out.printf("3. Spa %.2f€%n", preusServeis[2]);
        System.out.printf("4. Piscina %.2f€%n", preusServeis[3]);
        System.out.println("0. Sortir");

    }

    public static void seleccionarServei(int opcio, ArrayList<String> dadesReserva) {
        switch (opcio) {
            case 1:// Esmorzar
                if (esmorzar) {
                    System.out.println("Servei ja reservat");
                } else {
                    esmorzar = true;
                    totalBrut += preusServeis[0];
                    dadesReserva.add("Esmorzar");
                }
                break;

            case 2:// Gimnàs
                if (gimnas) {
                    System.out.println("Servei ja reservat");
                } else {
                    gimnas = true;
                    totalBrut += preusServeis[1];
                    dadesReserva.add("Gimnàs");
                }
                break;

            case 3:// Spa
                if (spa) {
                    System.out.println("Servei ja reservat");
                } else {
                    spa = true;
                    totalBrut += preusServeis[2];
                    dadesReserva.add("Spa");
                }
                break;

            case 4:// Piscina
                if (piscina) {
                    System.out.println("Servei ja reservat");
                } else {
                    piscina = true;
                    totalBrut += preusServeis[3];
                    dadesReserva.add("Piscina");
                }
                break;

            case 0:// Sortir

                break;
            default:
                System.out.println("Opció no vàlida");
        }
    }

    public static int generarCodiReserva() {
        int codi = (int) (Math.random() * 900) + 100;
        return codi;
    }

    public static void obtindreReserva() {
        System.out.println("Introdueix el codi de reserva:");
        int codi = sc.nextInt();

        if (reserves.containsKey(codi)) {
            ArrayList<String> dadesReserva = reserves.get(codi);
            System.out.println("===== Resum reserva " + codi + " =====");
            System.out.println("Codi de reserva: " + codi);
            System.out.println("Tipus d'habitació: " + dadesReserva.get(0));// El tipus sempre sera el primer element
            System.out.println("Serveis contractats: ");
            for (int i = 1; i < dadesReserva.size() - 2; i++) {// El primer element és el nom, els dos ultims els preus.
                                                               // Imprimim el que estiga enmig
                System.out.println("- " + dadesReserva.get(i));
            }
            double preuBrut = Double.parseDouble(dadesReserva.get(dadesReserva.size() - 2));
            double preuNet = Double.parseDouble(dadesReserva.get(dadesReserva.size() - 1));

            System.out.printf("Preu abans d'impostos: %.2f€%n", preuBrut);
            System.out.printf("Preu total: %.2f€%n", preuNet);
        } else {
            System.out.println("Codi no trobat");
        }
    }

    public static void alliberarHabitacio() {
        System.out.println("Introdueix el codi de reserva:");
        int codi = sc.nextInt();

        if (reserves.containsKey(codi)) {
            ArrayList<String> dadesReserva = reserves.get(codi);
            String tipusHabitacio = dadesReserva.get(0);

            switch (tipusHabitacio) {
                case "Estàndard":
                    habitacionsLliures[0]++;
                    break;
                case "Suite":
                    habitacionsLliures[1]++;
                    break;
                case "Deluxe":
                    habitacionsLliures[2]++;
                    break;
            }

            System.out.println("Reserva amb codi " + codi + " alliberada correctament.");
            reserves.remove(codi);

        } else {
            System.out.println("Codi no trobat");
        }
    }

    public static void obtindreReservaPerTipus() {

        String[] tipusHabitacions = { "Estàndard", "Suite", "Deluxe" };

        System.out.println("Quin tipus d'habitació vols consultar?");
        System.out.println("1. Estàndard");
        System.out.println("2. Suite");
        System.out.println("3. Deluxe");

        int op = sc.nextInt();

        if (op < 1 || op > 3) {
            System.out.println("Opció no vàlida.");
            return;
        }

        String tipus = tipusHabitacions[op - 1];
        int comptador = 0;
        for (Integer codi : reserves.keySet()) {

            ArrayList<String> dadesReserva = reserves.get(codi);

            if (dadesReserva.get(0).equals(tipus)) {

                comptador++;

                System.out.println("Codi de reserva: " + codi);
                System.out.println("Habitació: " + dadesReserva.get(0));
                System.out.println("Serveis contractats: ");
                for (int i = 1; i < dadesReserva.size() - 2; i++) {// El primer element és el nom, els dos ultims els
                                                                   // preus.
                                                                   // Imprimim el que estiga enmig
                    System.out.println("- " + dadesReserva.get(i));
                }
                System.out.println("----------------------");
            }

        }
        if (comptador == 0) {
            System.out.println("No hi ha reserves d'aquest tipus.");
        }
    }

    public static void consultarDisponibilitat() {

        String[] tipusHabitacions = { "Estàndard", "Suite", "Deluxe" };

        for (int i = 0; i < habitacionsLliures.length; i++) {

            int ocupades = habitacionsTotals[i] - habitacionsLliures[i];

            System.out.println("===== " + tipusHabitacions[i] + " =====");
            System.out.println("Habitacions " + tipusHabitacions[i] + ": " + habitacionsTotals[i] + " totals");
            System.out.println("Habitacions " + tipusHabitacions[i] + " : " + habitacionsLliures[i] + " lliures");
            System.out.println("Habitacions " + tipusHabitacions[i] + " : " + ocupades + " reservades");
            System.out.println("----------------------");
        }
    }

    // TODO: implementa, com a mínim, aquestes funcions:
    // inicialitzarPreus(), mostrarMenu(), gestionarOpcio(int),
    // reservarHabitacio(), alliberarHabitacio(), consultarDisponibilitat(),
    // obtindreReserva(), obtindreReservaPerTipus(), calcularPreuTotal(),
    // generarCodiReserva()
}
