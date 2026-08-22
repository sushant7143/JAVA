class EOdd
{
    public static void main(String x[])
    {
        int i=1,a;
        a=Integer.parseInt(x[0]);
        while(i!=a+1)
        {
            if(i % 2 == 0)
            {
                System.out.println(i+" is even");
            }
            else
            {
                System.out.println(i+" is odd");
            }
            i++;
        }
    }
}