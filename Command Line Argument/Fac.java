class Fac
{
    public static void main(String x[])
    {
        int i = 1 , a , s = 1;
        a=Integer.parseInt(x[0]);
        while(a+1!=i)
        {
            s = s * i ;
            i++;
        }
        System.out.println(" Factorial : "+ s);
    }
}