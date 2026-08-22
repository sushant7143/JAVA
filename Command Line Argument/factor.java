class Factor
{
    public static void main(String ar[])
    {
        int a,i=1,n,s,b,c,y;
        a=Integer.parseInt(ar[0]);
        while(i != a+1 )
        {
            if (a % i == 0)
            {
                System.out.println(i);
            }
            i++;
        }
    }
}