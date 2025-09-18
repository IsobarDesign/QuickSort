public class QuickSort {

    public static void quickSort(int arr[], int begin , int end ){
    if(begin < end){
        int partitionindex = partition(arr , begin , end);

        quickSort(arr , begin , partitionindex-1);
        quickSort(arr, partitionindex+1,end);

    }
}

private static int partition(int arr[], int begin , int end){
        int pivot=arr[end];
        int i = begin - 1;

        for(int j = begin ;j < end ; j++) {
            if(arr[j] <= pivot){
                i++;

                // swap arr i with arr j
                int swapTemp=arr[i];
                arr[i]=arr[j];
                arr[j]=swapTemp;
            }
        }

        //swap arr[i+1] with arr[end](pivot)
        int swapTemp = arr[i + 1];
        arr[i+1]=arr[end] ;
        arr[end]=swapTemp;

        return i+1;
}

public static void main(String[] args) {
    int[]arr = {2, 9 ,11 , 22, 3 , 6 , 8 , 22 , 4 , 10 , 7};

    System.out.println("Not sorted list , yet ");
    for( int num :arr) System.out.print(num + " ");

    quickSort(arr , 0 , arr.length -1);

    System.out.println("\n List Sorted using Quick Sort : ");
    for(int num :arr) System.out.print(num + " ");

    }  
}     