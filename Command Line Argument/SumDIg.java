class SumDig
{
    public static void main(String x[])
    {
        int a,r,s=0;
        a = Integer.parseInt(x[0]);
        while(a!=0)
        {
            r = a % 10;
            s = s + r;
            a = a / 10;
        }
        System.out.println("Digit sum : "+s);
    }
}