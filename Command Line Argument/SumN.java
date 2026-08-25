class SumN
{
    public static void main(String x[])
    {
        int i,a,s=0;
        a = Integer.parseInt(x[0]);
        for (i = 0 ; i < a+1 ; i++)
        {
            s=s+i;                      
        }
        System.out.println("Total number sum : "+s);
    }
}