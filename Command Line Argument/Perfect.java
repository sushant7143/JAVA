class Perfect
{
    public static void main(String x[])
    {
        int i = 1 , s = 0 , a , n ;
        a = Integer.parseInt(x[0]);
        n = a ;
        while( a != i )
        {
            if (a % i ==0)
            {
                s = s + i ;
            }
            i++;
        }
        if ( s == n)
        {
            System.out.println(n+" is perfect number");
        }
        else
        {
            System.out.println(n+" is not perfect number");
        }
    }
}