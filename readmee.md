# Capacitor & Inductor Equivalent Network & Energy Calculator

**Author:** Prince Dary Mejillano
**Course:** Programming Logic and Design (CpE & ECE) – Final Project (Topic #25)

A Java console program that computes the equivalent capacitance and inductance of a network (series and parallel) and the energy stored in each. It also prints a voltage sweep table. It is written with Object-Oriented Programming (classes, objects, constructors, encapsulation).

## Files
| File | Purpose |
|---|---|
| `ReactiveNetwork.java` | Solver/model class. Private fields, default and parameterized constructors, validated setters, getters, calculation methods. No `Scanner`. |
| `Mejillano_Final.java` | Driver class. Handles user input and formatted output only. |

## Features
- Series and parallel equivalent capacitance (Ceq) and inductance (Leq)
- Stored energy: E = 1/2 C V² and E = 1/2 L I²
- Parametric sweep: energy of the series capacitor network from 0 V to a chosen maximum voltage, printed as an aligned `printf` table

## Formulas
| Quantity | Formula |
|---|---|
| Ceq (series) | 1/Ceq = 1/C1 + 1/C2 + ... |
| Ceq (parallel) | Ceq = C1 + C2 + ... |
| Leq (series) | Leq = L1 + L2 + ... |
| Leq (parallel) | 1/Leq = 1/L1 + 1/L2 + ... |
| Capacitor energy | E = 1/2 × C × V² |
| Inductor energy | E = 1/2 × L × I² |

The model stores values in SI units (farads, henrys, volts, amps). The user types µF and mH, and the driver converts them.

## OOP structure
- All fields (`caps`, `inds`, `voltage`, `current`) are `private`.
- The parameterized constructor sets every field through the validated setters.
- The setters store copies of arrays, and the getters return copies, so outside code cannot change the fields without validation.
- The model has 7 methods: `getCeqSeries`, `getCeqParallel`, `getLeqSeries`, `getLeqParallel`, `getCapacitorEnergy`, `getInductorEnergy`, `sweepVoltage`.

## Input validation
- Capacitance and inductance must be positive. Otherwise the list defaults to two parts (1 µF, 1 µF or 1 mH, 1 mH).
- Voltage and current cannot be negative. They default to 5.0 V and 1.0 A.
- The number of capacitors and inductors must be at least 1.
- The sweep needs a maximum voltage of 0 or more and at least 1 step.
- Text typed instead of a number is rejected and the user is asked again.

## How to run
```
javac mejillano_final/*.java
java mejillano_final.Mejillano_Final
```
(Or run `Mejillano_Final` in NetBeans.)

## Sample run
Input: C = 10, 20, 30 µF; L = 10, 20, 30 mH; V = 12 V; I = 2 A; sweep up to 12 V.

```
Ceq series   = 5.4545 uF
Ceq parallel = 60.0000 uF
Energy (series)   = 0.392727 mJ
Energy (parallel) = 4.320000 mJ

Leq series   = 60.0000 mH
Leq parallel = 5.4545 mH
Energy (series)   = 120.000000 mJ
Energy (parallel) = 10.909091 mJ
```

## How the formulas were verified
I checked the program output against hand calculations using the sample input above.

| Quantity | Hand calculation | Program output |
|---|---|---|
| Ceq series | 1 / (0.1 + 0.05 + 0.03333) = 5.4545 µF | 5.4545 µF |
| Ceq parallel | 10 + 20 + 30 = 60 µF | 60.0000 µF |
| Leq series | 10 + 20 + 30 = 60 mH | 60.0000 mH |
| Leq parallel | 1 / 0.18333 = 5.4545 mH | 5.4545 mH |
| Energy, Ceq parallel at 12 V | 0.5 × 60e-6 × 12² = 4.32 mJ | 4.320000 mJ |
| Energy, Leq series at 2 A | 0.5 × 60e-3 × 2² = 120 mJ | 120.000000 mJ |

I also tested invalid input (negative values, zero counts, letters instead of numbers) to confirm the program does not crash.

## AI-usage disclosure
- **AI tool used:** Claude (Anthropic).
- **AI-assisted parts:** debugging and improving my code. This included copying the arrays in the setters and getters, adding input checks to the driver, adding validation to `sweepVoltage`, and checking the formulas.
- **My own work:** [EDIT THIS: write what you wrote or understood yourself, e.g. the original class design, formulas, and conversions.]
- **Verification:** I checked every formula by hand (table above) and tested normal and invalid inputs by running the program.
