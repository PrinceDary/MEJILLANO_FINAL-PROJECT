/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mejillano_f;

/**
 *
 * @author Prince Dary
 */
public class CapInductorNetwork {
 
    // private encapsulated attributes
    private double[] capacitors; // uF
    private double[] inductors;  // mH
    private double voltage;      // V
    private double current;      // A
 
    // default constructor
    public CapInductorNetwork() {
        setCapacitors(new double[] {10, 20, 30});
        setInductors(new double[] {10, 20, 30});
        setVoltage(12);
        setCurrent(2);
    }
 
    // parameterized constructor (uses the validated setters)
    public CapInductorNetwork(double[] capacitors, double[] inductors, double voltage, double current) {
        setCapacitors(capacitors);
        setInductors(inductors);
        setVoltage(voltage);
        setCurrent(current);
    }
 
    // Validated setters
    public void setCapacitors(double[] values) {
        if (values == null || values.length == 0) {
            System.out.println("Error: Need at least one capacitor. Defaulting to one 1.0 uF.");
            capacitors = new double[] {1.0};
            return;
        }
        capacitors = new double[values.length];
        for (int i = 0; i < values.length; i++) {
            if (values[i] <= 0) {
                System.out.println("Error: C" + (i + 1) + " must be positive. Defaulting to 1.0 uF.");
                capacitors[i] = 1.0;
            } else {
                capacitors[i] = values[i];
            }
        }
    }
 
    public void setInductors(double[] values) {
        if (values == null || values.length == 0) {
            System.out.println("Error: Need at least one inductor. Defaulting to one 1.0 mH.");
            inductors = new double[] {1.0};
            return;
        }
        inductors = new double[values.length];
        for (int i = 0; i < values.length; i++) {
            if (values[i] <= 0) {
                System.out.println("Error: L" + (i + 1) + " must be positive. Defaulting to 1.0 mH.");
                inductors[i] = 1.0;
            } else {
                inductors[i] = values[i];
            }
        }
    }
 
    public void setVoltage(double voltage) {
        if (voltage < 0) {
            System.out.println("Error: Voltage cannot be negative. Defaulting to 12.0 V.");
            this.voltage = 12.0;
        } else {
            this.voltage = voltage;
        }
    }
 
    public void setCurrent(double current) {
        if (current < 0) {
            System.out.println("Error: Current cannot be negative. Defaulting to 2.0 A.");
            this.current = 2.0;
        } else {
            this.current = current;
        }
    }
 
    // Getters (arrays are copied so outside code cannot change them)
    public double[] getCapacitors() {
        double[] copy = new double[capacitors.length];
        for (int i = 0; i < capacitors.length; i++) {
            copy[i] = capacitors[i];
        }
        return copy;
    }
 
    public double[] getInductors() {
        double[] copy = new double[inductors.length];
        for (int i = 0; i < inductors.length; i++) {
            copy[i] = inductors[i];
        }
        return copy;
    }
 
    public double getVoltage() {
        return voltage;
    }
 
    public double getCurrent() {
        return current;
    }
 
    // computational methods
 
    // series capacitors: 1/Ceq = 1/C1 + 1/C2 + ...   (result in uF)
    public double getSeriesCeq() {
        double sumInverse = 0;
        for (int i = 0; i < capacitors.length; i++) {
            sumInverse += 1.0 / capacitors[i];
        }
        return 1.0 / sumInverse;
    }
 
    // parallel capacitors: Ceq = C1 + C2 + ...   (result in uF)
    public double getParallelCeq() {
        double sum = 0;
        for (int i = 0; i < capacitors.length; i++) {
            sum += capacitors[i];
        }
        return sum;
    }
 
    // series inductors: Leq = L1 + L2 + ...   (result in mH)
    public double getSeriesLeq() {
        double sum = 0;
        for (int i = 0; i < inductors.length; i++) {
            sum += inductors[i];
        }
        return sum;
    }
 
    // parallel inductors (result in mH)
    public double getParallelLeq() {
        double sumInverse = 0;
        for (int i = 0; i < inductors.length; i++) {
            sumInverse += 1.0 / inductors[i];
        }
        return 1.0 / sumInverse;
    }
 
    public double getCapacitorEnergy(double ceqMicroF, double volts) {
        if (ceqMicroF <= 0 || volts < 0) {
            return 0.0;
        }
        return 0.5 * ceqMicroF * volts * volts * 0.001;
    }
 
    public double getInductorEnergy(double leqMilliH, double amps) {
        if (leqMilliH <= 0 || amps < 0) {
            return 0.0;
        }
        return 0.5 * leqMilliH * amps * amps;
    }
}
 
