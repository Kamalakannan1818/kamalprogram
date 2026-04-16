 
class Pseudobinarynumber{
    public static void main(String[] args) {
        int num1=33;
        int num2=633;
        int num3=373;
        int num4=3;
        int num5=3357;
        System.out.println(minpseudo(num1));
        System.out.println(minpseudo(num2));
        System.out.println(minpseudo(num3));
        System.out.println(minpseudo(num4));
        System.out.println(minpseudo(num5));

    }
    private static int minpseudo(int num){
        int maxdigit=0;
        while ( num>0) {
            int digit=num%10;
            maxdigit=Math.max(maxdigit, digit);
            num/=10;
            
        }
        return maxdigit;
    }                                                       
}