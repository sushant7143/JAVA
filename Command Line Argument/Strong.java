class Strong
{
    public static void main(String x[])
    {
        int i  , a , s , n , r , c = 0;
        a=Integer.parseInt(x[0]);
        n = a;
        while(a != 0)
        {
            s = 1;
            r = a % 10;        
            for ( i = 1 ; i <= r; i++)
            {
                s = s * i ;
            }
            c = c + s ;
            a = a / 10 ;
        }
        if ( c == n)
        {
            System.out.println(n+" is strong number");
        }
        else
        {
            System.out.println(n+" is not strong number");
        }
    }
}