import java.util.*;
public class N_Queens
{
    static int n, c = 0, sol = 0;
    static int b[][];

    public int accept()
    {
        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        sc.close();
        return a;
    }

    public boolean check(int r, int c)
    {
        int i;
        for ( i = 0 ; i < n ; i++ )
        {
            if( b[r][i] == 1 || b[i][c] == 1)
                return false;
            if( r - i >= 0 && c - i >= 0 && b[r-i][c-i] == 1)
                return false;
            if( r - i >= 0 && c + i < n && b[r-i][c+i] == 1)
                return false;
            if( r + i < n && c - i >= 0 && b[r+i][c-i] == 1)
                return false;
            if( r + i < n && c + i < n && b[r+i][c+i] == 1)
                return false;
        }
        return true;
    }

    public void placeQ(int row, int col)
    {
        if( row >= 0 && row < n)
        {
            if( col >= 0 && col < n)
            {
                if(check(row,col))
                {
                    b[row][col] = 1;
                    c++;

                    if( c == n )
                        print(n);

                    placeQ(row+1,0);
                    b[row][col] = 0;
                    c--;
                }
                placeQ(row,col+1);
            }
            else if( row - c <= 0 )
                placeQ(row+1,0);
        }
    }

    public void print( int s)
    {
        int i,j;
        sol++;
        for( i = 0; i < s ; i++ )
        {
            for( j = 0; j < s ; j++ )
            {
                if ( b[i][j] == 1 )
                    System.out.print("Q"+" ");
                else
                    System.out.print("." + " ");
            }
        System.out.println();
        }
        System.out.println("\n\n");
    }

    public static void main(String []args)
    {
        N_Queens ob = new N_Queens();

        n = ob.accept();
        System.out.println("Board size: "+n+"x"+n+"\n\n");

        b= new int[n][n];
        for( int i = 0 ; i < n ; i++ )
        {
            for( int j = 0 ; j < n ; j++ )
            {
                b[i][j] = 0;
            }
        }

        ob.placeQ(0,0);
        System.out.println("Total number of solutions: " + sol);
    }

}