public class Array3 {
    public static void main(String[] args) {
        int array[]={4,2,9,12,3,1};
        int large=array[0];
        for(int i=0;i<array.length;i++)
        {
            if(array[i]>large)
            {
                large = array[i];
            }
        }
        System.out.println("Largest element is: "+large);
    }
}
