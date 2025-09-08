import java.lang.reflect.Array;
import java.util.List;

// this is a class where I will be practising sorting algorithms...
public class Sorting {

    // basic bubbleSort
    public int[] bubbleSort(int [] list){
        int tmp;
        for(int i=0; i < list.length;i++){
            for(int j=0; j < list.length-i-1; j++){
                if(list[j] > list[j+1]){
                    tmp = list[j+1];
                    list[j+1] = list[j];
                    list[j] = tmp;
                }
            }
        }

        return list;
    }

    // improved bubbleSort that checks whether a swap has happened or not...
    public int[] bubblerSort(int [] list){
        int tmp;
        boolean swapped;
        for(int i=0; i < list.length;i++){
            swapped = false;
            for(int j=0; j < list.length-i-1; j++){
                if(list[j] > list[j+1]){
                    tmp = list[j+1];
                    list[j+1] = list[j];
                    list[j] = tmp;
                    swapped = true;
                }
            }
            if(!swapped) break;
        }

        return list;
    }

    // selectionSort
    public int[] selectionSort(int [] list){
        int min = 0,tmp;
        for(int i= 0; i < list.length;i++){
            min = i;
            for(int j=i+1; j < list.length-1; j++){
                if(list[j] < list[min]){
                    min = j;
                }
            }

            for(int j = min ; j >= i+1; j--){
                tmp= list[min];
                if(j == i+1) list[j] = tmp;
                else{
                    list[j] = list[j-1];
                }
            }
        }
        return list;
    }

    // improved selection sort that swaps the minimum with the current beginning...
    public int[] selectionSorter(int [] list){
        int min = 0, tmp;
        for(int i=0; i < list.length; i++){
            min = i;
            for(int j= i+1; j < list.length; j++){
                if(list[j] < list[min]){
                    min = j;
                }
            }
            tmp = list[i];
            list[i] = list[min];
            list[min] = tmp;
        }

        return list;
    }

    // insertion sort
    public int[] insertionSort(int[] list){
        int min = 0, tmp;
        for(int i =1; i < list.length; i++){
            min = list[i];
            for(int j=0; j < i; j++){
                if(min < list[j]){
                    tmp = list[j];
                    list[j] = min;
                    list[i] = tmp;
                }
            }
        }

        return list;
    }

    // partition to swap around values for quick sort.
    public int partition( int[] list, int low, int high){
        int pivot = list[high], i = low-1, tmp;

        for(int j=low; j < high; j++){
            if(list[j] <= pivot){
                i+=1;
                tmp = list[i];
                list[i]= list[j];
                list[j] = tmp;
            }
        }

        tmp = list[i+1];
        list[i+1] = list[high];
        list[high] = tmp;

        return i+1;
    }

    // Quick sort
//    public void quickSort(int[] list, int low=0, int high=-1){
//        if(high == -1) high = list.length-1;
//
//        if( low < high){
//            int pivot = partition(list, low, high);
//            quickSort(list, low, pivot);
//            quickSort(list, pivot+1, high);
//        }


//    }

}
