class Arm
{
    public static void main(String x[])
    {
        int a,r,s=0,n;
        a = Integer.parseInt(x[0]);
        n = a;
        while(a!=0)
        {
            r = a % 10;
            s = s + (r*r*r);
            a = a / 10;
        }
        if(s==n)
        {
            System.out.println(n+" is Armstrong number");
        }
        else
        {
            System.out.println(n+" is not Armstrong number");
        }
    }
}