import java.util.*;
public class Array_Eq
{

    static int a[];
    static int l;

    public void accept()
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter length of array");
        l = sc.nextInt();
        a = new int [l];
        System.out.println("\nEnter elements of array");
        for( int i = 0 ; i < l ; i++ )
            a[i] = sc.nextInt();
        sc.close();
    }

    public int sum()
    {
        int i, s = 0;
        for( i = 0 ; i < l ; i++ )
            s = s + a[i];
        return s;
    }

    public void search( int sum )
    {
        int s = 0, t = 0;
        int ans[] = new int[l];
        for( int i = 0 ; i < l ; i++ )
        {
            if( 2 * s == sum - a[i])
            {
                ans[t] = i+1;
                ++t;
            }
            s = s + a[i];
        }
        if( t == 0 )
            System.out.println("No summation equilibrium found");
        else
            print(ans);
    }

    public void print( int ans[])
    {
        System.out.println("The summation equilibrium of this array is at: " + Arrays.toString(ans) + " position(s)");
    }

    public static void main(String []args)
    {
        Array_Eq ob = new Array_Eq();
        ob.accept();
        ob.search(ob.sum());
    }
}
