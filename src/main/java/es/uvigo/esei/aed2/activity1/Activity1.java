package es.uvigo.esei.aed2.activity1;

/*-
 * #%L
 * AEDII - Activities
 * %%
 * Copyright (C) 2025 Rosalía Laza Fidalgo, María Reyes Pavón Rial,
 * Florentino Fernández Riverola, María Novo Lourés, and Miguel Reboiro Jato
 * %%
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 * #L%
 */

import java.util.Arrays;
import java.util.Stack;

public class Activity1 {

  /**
   * exercise 1
   *
   * @param number numero usado para calcular factorial.
   * @return el factorial de number.
   */
  public static long factorial(int number) {
    if (number <= 1) return 1;
    return number * factorial(number-1);
  }

  /**
   * exercise 2
   *
   * @param number numero usado para calcular el cuadrado.
   * @return el cuadrado de number.
   */
  public static int square(int number) {
    if (number == 0) return 0;
    return square(number-1) + 2 * number - 1;
  }

  /**
   * exercise 3
   *
   * @param number numero usado para sumar sus digitos.
   * @return la suma de los dígitos de number.
   */
  public static int sumDigits(int number) {
    if (number < 10) return number;
    return number%10 + sumDigits(number/10);
  }

  /**
   * exercise 4
   *
   * @param number1 primer numero usado para calcular el MCD
   * @param number2 segundo numero usado para calcular el MCD
   * @return el MCD de number1 y number2
   */
  public static int mcd(int number1, int number2) {
    if (number1 == number2) return number1;
    if (number1 == 0) return number2;
    if (number2 == 0) return number1;

    if (number1 > number2) return mcd(number1 - number2, number2); // Si 1 > 2
    return mcd(number1, number2 - number1); // Si 2 > 1
  }

  public static void main(String[] args) {
    // exercise 7
    int[] valuesImpar = {7,9,2,8,1};
    invertArray(valuesImpar);
    System.out.println(Arrays.toString(valuesImpar));
  }

  /**
   * exercise 5
   *
   * @param str String usado para invertir caracteres.
   * @return el string invertido.
   */
  public static String invert(String str) {
    if (str.length() == 1) return str;
    return str.charAt(str.length() -1) + invert(str.substring(0,str.length()-1));
  }

  /**
   * exercise 6
   *
   * @param values el array usado para sumar los valores.
   * @return suma todos los valores del array.
   */
  public static int addValues(int[] values) {
    return addValues(values, values.length-1);
  }

  private static int addValues(int[] values, int pos) {
    if (pos == 0) return values[pos];
    return values[pos] + addValues(values, pos - 1);
  }

  /**
   * exercise 7
   *
   * @param values array usado para el proceso de inversion.
   */
  public static void invertArray(int[] values) {
    invertArray(values, 0, values.length-1);
  }

  private static void invertArray(int[] values, int i, int j) {
    if (j <= i) return;
    int aux = values[i];
    values[i] = values[j];
    values[j] = aux;
    invertArray(values, ++i, --j);
  }

  /**
   * exercise 8
   *
   * @param values array usado para encontrar el entero menor.
   * @return el menor entero del array.
   */
  public static int minimum(int[] values) {
    return minimum(values, values.length - 1, values[0]);
  }

  private static int minimum(int[] values, int pos, int minValue) {
    if (pos == 0) return minValue;
    return (values[pos] < minValue) ? values[pos] : minValue;
  }

  /**
   * exercise 9
   *
   * @param values array usado para la busqueda binaria.
   * @param number el numero a buscar.
   * @return el indice de number en el array o -1 si no está.
   */
  public static int binarySearch(double[] values, double number) {
    // TODO: Implementa la búsqueda binaria recursiva en un array
    return -1;
  }

  /**
   * exercise 10
   *
   * @param <T> Tipo de los elementos contenidos en el Stack.
   * @param stack la pila a copiar.
   * @return una nueva pila con los mismos elementos que la original.
   */
  public static <T> Stack<T> copyStack(Stack<T> stack) {
    // TODO: Implementa la copia recursiva de una pila
    return new Stack<>();
  }
}
