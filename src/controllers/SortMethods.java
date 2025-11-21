package controllers;

public class SortMethods {

    public int[] sortBubble(int[] numeros) {
        int[] cp = java.util.Arrays.copyOf(numeros, numeros.length);
        int len = cp.length;
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len - 1; j++) {
                if (cp[j] < cp[j + 1]) {
                    int aux = cp[j];
                    cp[j] = cp[j + 1];
                    cp[j + 1] = aux;
                }
            }
        }
        return cp;
    }

    public int[] sortBubbleAdvance(int[] numeros) {
        int[] cp = java.util.Arrays.copyOf(numeros, numeros.length);
        int len = cp.length;
        for (int i = 0; i < len - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < len - (i + 1); j++) {
                if (cp[j] < cp[j + 1]) {
                    int aux = cp[j];
                    cp[j] = cp[j + 1];
                    cp[j + 1] = aux;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        return cp;
    }

    public int[] sortShell(int[] numeros) {
        int[] cp = java.util.Arrays.copyOf(numeros, numeros.length);
        int n = cp.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = cp[i];
                int j = i;
                while (j >= gap && cp[j - gap] > temp) {
                    cp[j] = cp[j - gap];
                    j -= gap;
                }
                cp[j] = temp;
            }
        }
        return cp;
    }

    public int[] sortMerge(int[] numeros) {
        int[] cp = java.util.Arrays.copyOf(numeros, numeros.length);
        mergeSortInterno(cp);
        return cp;
    }

    private void mergeSortInterno(int[] numeros) {
        int n = numeros.length;
        if (n < 2) return;

        int medio = n / 2;
        int[] izquierda = java.util.Arrays.copyOfRange(numeros, 0, medio);
        int[] derecha = java.util.Arrays.copyOfRange(numeros, medio, n);

        mergeSortInterno(izquierda);
        mergeSortInterno(derecha);

        int i = 0, j = 0, k = 0;

        while (i < izquierda.length && j < derecha.length) {
            if (izquierda[i] <= derecha[j]) {
                numeros[k++] = izquierda[i++];
            } else {
                numeros[k++] = derecha[j++];
            }
        }

        while (i < izquierda.length) {
            numeros[k++] = izquierda[i++];
        }

        while (j < derecha.length) {
            numeros[k++] = derecha[j++];
        }
    }


}
