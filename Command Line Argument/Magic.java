class magic
{
    public static void main(String ar[])
    {
        int a,r,s = 0;
        a = Integer.parseInt(ar[0]);
        while ( a > 9)
        {
            s=0; 
            while(a > 0)
            {
                r = a % 10;
                s = s + r;
                a = a / 10;
            }
            a = s;
        }
        System.out.println("Digit sum : "+s);
        if ( s == 1)   
        {
            System.out.println("Number is magic");
        }
        else
        {
            System.out.println("Number is not magic");
        }
    }
}