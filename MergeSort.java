public class MergeSort{
    
public static void merge(int[] a,int p, int q, int r){
    int nL=q-p+1;
    int nR=r-q;
    int L[]=new int[nL];
    int[]R=new int[nR];
    int i,j;
    for( i=0; i<nL; i++){
        L[i]=a[p+i];
    }
    for(j=0; j<nR; j++){
        R[j]=a[q+j+1];
    }
    i=j=0;
    int k=p;
    while(i<nL && j<nR){
        if (L[i]<=R[j])
            { a[k]=L[i]; i++;}
    else
        {a[k]=R[j]; j++;}
    k++;
    }
    while(i<nL){
        a[k]=L[i]; 
        i++;
        k++;
    }
    while(j<nR){
        a[k]=R[j];
        j++;
        k++;
    }

}
public static void mergeSort(int[] a, int p, int r){
    
    if(p>=r) return;
    int q=(p+r)/2;
    mergeSort(a,p,q);
    mergeSort(a,q+1,r);
    merge(a,p,q,r);
}
public static void main(String[] args) {
    int a[]={4,8,7,6,2,5};
    mergeSort(a,0,5);
    for (int i : a) {
        System.out.print(i+" ");
    }
}
}