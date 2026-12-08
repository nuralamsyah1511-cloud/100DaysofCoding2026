public class Day99 {
    public static void main(String[] args) {
        //Day99 Deretan Bilangan Prima dari 1-N
        
        int n = 100;

        System.out.println("Bilangan prima dari 1 sampai " +n+ ":");

        for (int i = 2; i < n; i++) {
            int jumlah = 0;
            for (int j = 1; j <= n; j++) {
                if ( i % j == 0){
                    jumlah++;

                }
                
            }
            if(jumlah==2){
                System.out.print(i+" ");
            }
            
        }
    }
}
