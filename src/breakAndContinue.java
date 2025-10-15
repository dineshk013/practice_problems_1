public class breakAndContinue {
    public static void main(String[] args){
        int value = 5;
        for(int i = 0; i < value; i++){
            if(i == 2){
                continue;
            } else if (i == 4) {
                break;
            }
            System.out.println(i);
        }
    }
}
