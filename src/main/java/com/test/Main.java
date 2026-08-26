package com.test;

public class Main {

  public static void main(String[] args) {

    long inicioLineal1 = System.nanoTime();
    factorialLineal(1);
    long finLineal1 = System.nanoTime();
    long tiempoLineal1 = finLineal1 - inicioLineal1;
    System.out.println("Tiempo lineal 1: " + tiempoLineal1);

    long inicioLineal2 = System.nanoTime();
    factorialLineal(10);
    long finLineal2 = System.nanoTime();
    long tiempoLineal2 = finLineal2 - inicioLineal2;
    System.out.println("Tiempo lineal 2: " + tiempoLineal2);

    long inicioLineal3 = System.nanoTime();
    factorialLineal(50);
    long finLineal3 = System.nanoTime();
    long tiempoLineal3 = finLineal3 - inicioLineal3;
    System.out.println("Tiempo lineal 3: " + tiempoLineal3);

    long inicioLineal4 = System.nanoTime();
    factorialLineal(100);
    long finLineal4 = System.nanoTime();
    long tiempoLineal4 = finLineal4 - inicioLineal4;
    System.out.println("Tiempo lineal 4: " + tiempoLineal4);

    long inicioLineal5 = System.nanoTime();
    factorialLineal(1000);
    long finLineal5 = System.nanoTime();
    long tiempoLineal5 = finLineal5 - inicioLineal5;
    System.out.println("Tiempo lineal 5: " + tiempoLineal5);

    long inicioRecursivo1 = System.nanoTime();
    factorialRecursivo(1);
    long finRecursivo1 = System.nanoTime();
    long tiempoRecursivo1 = finRecursivo1 - inicioRecursivo1;
    System.out.println("Tiempo recursivo 1: " + tiempoRecursivo1);

    long inicioRecursivo2 = System.nanoTime();
    factorialRecursivo(10);
    long finRecursivo2 = System.nanoTime();
    long tiempoRecursivo2 = finRecursivo2 - inicioRecursivo2;
    System.out.println("Tiempo recursivo 2: " + tiempoRecursivo2);

    long inicioRecursivo3 = System.nanoTime();
    factorialRecursivo(50);
    long finRecursivo3 = System.nanoTime();
    long tiempoRecursivo3 = finRecursivo3 - inicioRecursivo3;
    System.out.println("Tiempo recursivo 3: " + tiempoRecursivo3);

    long inicioRecursivo4 = System.nanoTime();
    factorialRecursivo(100);
    long finRecursivo4 = System.nanoTime();
    long tiempoRecursivo4 = finRecursivo4 - inicioRecursivo4;
    System.out.println("Tiempo recursivo 4: " + tiempoRecursivo4);

    long inicioRecursivo5 = System.nanoTime();
    factorialRecursivo(1000);
    long finRecursivo5 = System.nanoTime();
    long tiempoRecursivo5 = finRecursivo5 - inicioRecursivo5;
    System.out.println("Tiempo recursivo 5: " + tiempoRecursivo5);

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
