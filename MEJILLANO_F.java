/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mejillano_f;

import java.util.Scanner;

/**
 *
 * @author Prince Dary
 */
public class MEJILLANO_F {

    static Scanner input = new Scanner(System.in);

    // keeps repeating until the user will type a number
    static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!input.hasNextDouble()) {
            input.next();
            System.out.print("Invalid number. Try again: ");
        }
        return input.nextDouble();
    }

    // this makes sure the input is a whole number
    static int readInt(String prompt) {
        System.out.print(prompt);
        while (!input.hasNextInt()) {
            input.next();
            System.out.print("Invalid whole number. Try again: ");
        }
        return input.nextInt();
    }
    
    static double[] readValues(String name, String unit) {
        int count = readInt("How many " + name + "s? ");
        if (count < 1) {
            System.out.println("Error: Need at least one. Using 1.");
            count = 1;
        }
        double[] values = new double[count];
        for (int i = 0; i < count; i++) {
            values[i] = readDouble(name + (i + 1) + " (" + unit + "): ");
        }
        return values;
    }

    public static void main(String[] args) {
        System.out.println("Capacitor & Inductor Equivalent Network & Energy Calculator");

        // for capacitors
        System.out.println("\n--- STEP 1: ENTER CAPACITORS ---");
        double[] capValues = readValues("C", "uF");

        System.out.println("\n--- STEP 2: ENTER INDUCTORS ---");
        double[] indValues = readValues("L", "mH");

        System.out.println("\n--- STEP 3: ENTER VOLTAGE AND CURRENT ---");
        double volts = readDouble("Voltage across capacitors (V): ");
        double amps = readDouble("Current through inductors (A): ");

        CapInductorNetwork net = new CapInductorNetwork(capValues, indValues, volts, amps);

        double[] c = net.getCapacitors();
        double[] l = net.getInductors();
        double v = net.getVoltage();
        double i = net.getCurrent();

        System.out.println("\n===== NETWORK SETTINGS =====");
        for (int k = 0; k < c.length; k++) {
            System.out.printf("C%d = %.3f uF%n", k + 1, c[k]);
        }
        for (int k = 0; k < l.length; k++) {
            System.out.printf("L%d = %.3f mH%n", k + 1, l[k]);
        }
        System.out.printf("Voltage V = %.3f V%n", v);
        System.out.printf("Current I = %.3f A%n", i);

        // for equivalents values in microfarad and millijoule
        double cSeries = net.getSeriesCeq();
        double cParallel = net.getParallelCeq();
        double lSeries = net.getSeriesLeq();
        double lParallel = net.getParallelLeq();

        System.out.println("\n===== EQUIVALENT VALUES AND ENERGY =====");
        System.out.printf("Ceq (series)   = %10.4f uF   E = %10.4f mJ%n",
                cSeries, net.getCapacitorEnergy(cSeries, v));
        System.out.printf("Ceq (parallel) = %10.4f uF   E = %10.4f mJ%n",
                cParallel, net.getCapacitorEnergy(cParallel, v));
        System.out.printf("Leq (series)   = %10.4f mH   E = %10.4f mJ%n",
                lSeries, net.getInductorEnergy(lSeries, i));
        System.out.printf("Leq (parallel) = %10.4f mH   E = %10.4f mJ%n",
                lParallel, net.getInductorEnergy(lParallel, i));

        // for parametric sweeps
        int points = 5;
        double[] sweepV = new double[points];
        double[] sweepI = new double[points];
        for (int k = 0; k < points; k++) {
            sweepV[k] = v * (k + 1) / points;
            sweepI[k] = i * (k + 1) / points;
        }

        System.out.println("\n===== CAPACITOR ENERGY SWEEP (voltage) =====");
        System.out.printf("%-10s %-18s %-18s%n", "V (V)", "E series (mJ)", "E parallel (mJ)");
        System.out.println("------------------------------------------------");
        for (int k = 0; k < points; k++) {
            System.out.printf("%-10.3f %-18.4f %-18.4f%n", sweepV[k],
                    net.getCapacitorEnergy(cSeries, sweepV[k]),
                    net.getCapacitorEnergy(cParallel, sweepV[k]));
        }

        System.out.println("\n===== INDUCTOR ENERGY SWEEP (current) =====");
        System.out.printf("%-10s %-18s %-18s%n", "I (A)", "E series (mJ)", "E parallel (mJ)");
        System.out.println("------------------------------------------------");
        for (int k = 0; k < points; k++) {
            System.out.printf("%-10.3f %-18.4f %-18.4f%n", sweepI[k],
                    net.getInductorEnergy(lSeries, sweepI[k]),
                    net.getInductorEnergy(lParallel, sweepI[k]));
        }

        System.out.println("\nDone.");
    }
}
