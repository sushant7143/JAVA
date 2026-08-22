class Fibonacci
{
    public static void main(String ar[])
    {
        int a = 0, b = 1, c, i=1 , n;
        n = Integer.parseInt(ar[0]);
        System.out.println(a);
        while(i!=n)
        {
            c=a+b;
            a=b;
            b=c;
            System.out.println(c);
            i++;
        }
    }
}