package com.test;

public class Main {

  // ricardo.gacitua@ufrontera.cl
  public static void main(String[] args) {

    long inicioLineal = System.nanoTime();
    System.out.println(factorialLineal(1));
    System.out.println(factorialLineal(10));
    System.out.println(factorialLineal(50));
    System.out.println(factorialLineal(100));
    System.out.println(factorialLineal(1000));
    long finLineal = System.nanoTime();
    long tiempoLineal = finLineal - inicioLineal;
    System.out.println("Tiempo lineal: " + tiempoLineal);

    long inicioRecursivo = System.nanoTime();
    System.out.println(factorialRecursivo(1));
    System.out.println(factorialRecursivo(10));
    System.out.println(factorialRecursivo(50));
    System.out.println(factorialRecursivo(100));
    System.out.println(factorialRecursivo(1000));
    long finRecursivo = System.nanoTime();
    long tiempoRecursivo = finRecursivo - inicioRecursivo;
    System.out.println("Tiempo recursivo: " + tiempoRecursivo);

  }

  public static double factorialLineal(double num) {
    double factorial = 1;
    for (double i = 1; i <= num; i++) {
      factorial *= i;
    }
    return factorial;
  }

  public static double factorialRecursivo(double num) {
    if (num == 0) {
      return 1;
    }
    return num * factorialRecursivo(num - 1);
  }
}
