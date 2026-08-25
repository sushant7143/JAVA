class Rrv
{
    public static void main(String x[])
    {
        int a , s = 0 , r;
        a = Integer.parseInt(x[0]);
        while(a!=0)
        {
            r = a % 10 ;
            s = (s * 10) + r;
            a = a / 10 ;
        }
        System.out.println("Reverse string : "+s);
    }
}