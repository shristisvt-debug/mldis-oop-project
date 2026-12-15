# MediLab and Drug Store Information System (MLDIS)

Object Oriented Programming (PCC-CS-503) - WCA Project, B.P. Poddar Institute of Management & Technology (2026-27 Odd)

A Java console prototype of a small hospital's diagnostic laboratory and drug store. Staff log in with a role, a patient is registered, the doctor records the diagnosis and prescribes a test and medicines, the lab technician enters the result, the pharmacist issues the medicines and a bill is generated with tax and discount.

**Group No. (Case Study No.): 4**

| Univ. Roll No. | Name |
|---|---|
| 11500124042 | Sneha Kumari |
| 11500124045 | Shristi Singh |
| 11500124046 | Shristi Srivastava |
| 11500124048 | Raushni Kumari |

## Class diagram

![Class diagram](docs/class-diagram.png)

## Classes

| Class | Description |
|---|---|
| `User` (abstract) | Login details of all staff; abstract `performDuty()` |
| `Administrator`, `Doctor`, `LabTechnician`, `Pharmacist` | Subclasses of `User`, one for each role |
| `Patient` | Patient details; owns its medical records (composition) |
| `MedicalRecord` | Diagnosis, treatment, test, result, medicines and charges |
| `Bill` | Calculates the total with tax and discount; prints original and duplicate bill |
| `MLDIS` | Driver class with `main()` |

## OOP features used

- **Encapsulation:** private data members, access only through methods (e.g. password checked by `login()`).
- **Inheritance:** four roles extend `User`.
- **Polymorphism:** `performDuty()` overridden in each role; `Bill.print()` overloaded.
- **Abstraction:** abstract class `User` with abstract method `performDuty()`.

## How to run

Requires JDK 8 or later.

```
javac -d out src/*.java
java -cp out MLDIS
```

## Sample output

```
== Login ==
Dr. A. Mukherjee login: success
Sumit Paul login with wrong password: failed

== performDuty() on every User (polymorphism) ==
Administrator: manages accounts, discount (10.0%) and tax (5.0%)
Doctor: examines patients (General Medicine, room 101) and prescribes
Lab Technician: performs tests in Pathology (Morning shift) and enters results
Pharmacist: issues prescribed medicines at counter 2

== Registration ==
Registered patient Rahul Sen (ID 501, 34, Male, 9830012345)

== Doctor ==
Dr. A. Mukherjee recorded diagnosis: Viral fever
Dr. A. Mukherjee prescribed test: Routine Blood
Dr. A. Mukherjee prescribed 20 x Paracetamol 500mg
Dr. A. Mukherjee prescribed 15 x Amoxicillin 250mg
Record #5011 | Diagnosis: Viral fever | Treatment: Rest and plenty of fluids | Test: Routine Blood | Medicines: {Paracetamol 500mg=20, Amoxicillin 250mg=15}

== Laboratory ==
Sumit Paul entered result for Routine Blood: Hb 13.5 g/dl, WBC normal

== Pharmacy ==
Issued 20 x Paracetamol 500mg (stock left: 100)
Issued 15 x Amoxicillin 250mg (stock left: 45)

== Billing ==
---------- BILL #1001 ----------
Patient: Rahul Sen
Tests: 350.00  Medicines: 170.00
Subtotal: 520.00  Discount: 10%  Tax: 5%
TOTAL PAYABLE: Rs. 491.40

---------- DUPLICATE BILL #1001 ----------
Patient: Rahul Sen
Tests: 350.00  Medicines: 170.00
Subtotal: 520.00  Discount: 10%  Tax: 5%
TOTAL PAYABLE: Rs. 491.40

Records of Rahul Sen: 1
```

## Simulator

`simulator/index.html` is a browser version of the same flow. Open the file in any browser.

## Project structure


```
src/         Java source files (one file per class)
docs/        Class diagram
simulator/   Browser simulator
```
