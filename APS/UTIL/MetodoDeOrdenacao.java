package APS.UTIL;

import APS.MODEL.Imagem;

public class MetodoDeOrdenacao {

     //MÉTODO BUBBLE-SORT

    public static void bubbleSortCodigos(Imagem[] imagens) {
        // inicia a comparação dos IDs das imagem uma por uma
        int n = imagens.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (imagens[j].getCodigoImagem() > imagens[j + 1].getCodigoImagem()) {
                    Imagem temp = imagens[j];
                    imagens[j] = imagens[j + 1];
                    imagens[j + 1] = temp;
                }
            }
        }
    }

    public static void bubbleSortTamanhos(Imagem[] imagens) {
        // inicia a comparação do Tamanho das imagem uma por uma
        int n = imagens.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (imagens[j].getTamanho() > imagens[j + 1].getTamanho()) {
                    Imagem temp = imagens[j];
                    imagens[j] = imagens[j + 1];
                    imagens[j + 1] = temp;
                }
            }
        }
    }

    
     //MÉTODO MERGE-SORT
     
    public static void mergeSortCodigos(Imagem[] imagens, int tamanho) {
        if (tamanho < 2) {
            return;
        }
        int meio = tamanho / 2;
        Imagem[] esquerda = new Imagem[meio];
        Imagem[] direita = new Imagem[tamanho - meio];

        for (int i = 0; i < meio; i++) {
            esquerda[i] = imagens[i];
        }
        for (int i = meio; i < tamanho; i++) {
            direita[i - meio] = imagens[i];
        }
        mergeSortCodigos(esquerda, meio);
        mergeSortCodigos(direita, tamanho - meio);

        mergeCodigos(imagens, esquerda, direita, meio, tamanho - meio);
    }

    public static void mergeCodigos(Imagem[] pivo, Imagem[] esq, Imagem[] dir, int esquerda, int direita) {
        int i = 0, j = 0, k = 0;
        while (i < esquerda && j < direita) {
            if (esq[i].getCodigoImagem() <= dir[j].getCodigoImagem()) {
                pivo[k++] = esq[i++];
            } else {
                pivo[k++] = dir[j++];
            }
        }
        while (i < esquerda) {
            pivo[k++] = esq[i++];
        }
        while (j < direita) {
            pivo[k++] = dir[j++];
        }
    }

    public static void mergeSortTamanhos(Imagem[] imagens, int tamanho) {
        if (tamanho < 2) {
            return;
        }
        int meio = tamanho / 2;
        Imagem[] esquerda = new Imagem[meio];
        Imagem[] direita = new Imagem[tamanho - meio];

        for (int i = 0; i < meio; i++) {
            esquerda[i] = imagens[i];
        }
        for (int i = meio; i < tamanho; i++) {
            direita[i - meio] = imagens[i];
        }
        mergeSortTamanhos(esquerda, meio);
        mergeSortTamanhos(direita, tamanho - meio);

        mergeTamanhos(imagens, esquerda, direita, meio, tamanho - meio);
    }

    public static void mergeTamanhos(Imagem[] pivo, Imagem[] esq, Imagem[] dir, int esquerda, int direita) {
        int i = 0, j = 0, k = 0;
        while (i < esquerda && j < direita) {
            if (esq[i].getTamanho() <= dir[j].getTamanho()) {
                pivo[k++] = esq[i++];
            } else {
                pivo[k++] = dir[j++];
            }
        }
        while (i < esquerda) {
            pivo[k++] = esq[i++];
        }
        while (j < direita) {
            pivo[k++] = dir[j++];
        }
    }

    
     //MÉTODO QUICK-SORT
     
    public static void quickSortCodigos(Imagem[] imagens, int inicio, int fim) {
        int esq = inicio;
        int dir = fim;
        //Pivô agora é o ID do elemento do meio
        long pivo = imagens[(esq + dir) / 2].getCodigoImagem(); 
        
        while (esq <= dir) {
            //Compara usando o ID da imagem
            while (imagens[esq].getCodigoImagem() < pivo) {
                esq++;
            }
            while (imagens[dir].getCodigoImagem() > pivo) {
                dir--;
            }
            if (esq <= dir) {
                //A troca é feita com objetos Imagem
                Imagem troca = imagens[esq];
                imagens[esq] = imagens[dir];
                imagens[dir] = troca;
                esq++;
                dir--;
            }
        }
        if (dir > inicio) {
            quickSortCodigos(imagens, inicio, dir); // 4. Chamada recursiva
        }
        if (esq < fim) {
            quickSortCodigos(imagens, esq, fim); // 4. Chamada recursiva
        }
    }

    public static void quickSortTamanhos(Imagem[] imagens, int inicio, int fim) {
        int esq = inicio;
        int dir = fim;
        //Pivô agora é o Tamanho do elemento do meio
        long pivo = imagens[(esq + dir) / 2].getTamanho();
        
        while (esq <= dir) {
            //Compara usando o Tamanho da imagem
            while (imagens[esq].getTamanho() < pivo) {
                esq++;
            }
            while (imagens[dir].getTamanho() > pivo) {
                dir--;
            }
            if (esq <= dir) {
                //A troca é feita com objetos Imagem
                Imagem troca = imagens[esq];
                imagens[esq] = imagens[dir];
                imagens[dir] = troca;
                esq++;
                dir--;
            }
        }
        if (dir > inicio) {
            quickSortTamanhos(imagens, inicio, dir); // 4. Chamada recursiva
        }
        if (esq < fim) {
            quickSortTamanhos(imagens, esq, fim); // 4. Chamada recursiva
        }
    }
}