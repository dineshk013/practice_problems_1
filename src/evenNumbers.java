public class evenNumbers {
    public static void main(String[] args){
        int value = 50;
        for(int i = 0; i <= value; i++){
            if(i%2==0){
                System.out.println(i);
            }
            else{
                continue;
            }
        }
    }
}
