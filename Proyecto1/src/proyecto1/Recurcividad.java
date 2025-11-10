package vampirewargame.util;

public class Recurcividad {
    // ejemplo 1: factorial recursivo (requisito de función recursiva)
    public static long factorial(int n){
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        if (n == 0) return 1;
        return n * factorial(n-1);
    }

    // ejemplo 2: suma recursiva de un arreglo
    public static int sumaRecursiva(int[] arr, int idx){
        if (arr == null) return 0;
        if (idx >= arr.length) return 0;
        return arr[idx] + sumaRecursiva(arr, idx+1);
    }
}
