class Prime
{
    public static void main(String x[])
    {
        int a , i = 1 , c = 0;
        a = Integer.parseInt(x[0]);
        while(a+1!=i)
        {
            if(a % i == 0)
            {
                c++;
            }
            i++;
        }
        if (c == 2)
        {
            System.out.println(" prime number ");
        }
        else
        {
            System.out.println(" not prime number ");
        }
    }
}