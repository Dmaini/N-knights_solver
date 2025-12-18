//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int n=4;
        boolean[][] array= new boolean[n][n];
        placement(array,0,0,4);
    }
    public static void placement(boolean[][] array,int row,int col,int knights){
        //the base condition
        if(knights==0){
            display(array);
            System.out.println();
            return;
        }
        if (row== array.length-1 && col==array.length){
            return;
        }
        //now to place the knights in place in row increasing order once row becomes equals to length
        //then go in the next line
        if (col== array.length){
            placement(array, row+1, 0, knights);
            return;
        }
        //now to check weather it is safe to place
        if (issafe(array,row,col)){
            array[row][col]=true;
            placement(array, row, col+1, knights-1);
            array[row][col]=false;
        }
        placement(array, row, col+1, knights);

    }
    public static void display(boolean[][] array){
        for(boolean[] row: array){
            for (boolean element: row){
                if (element) {
                    System.out.print("K");
                }
                else {
                    System.out.print("X");
                }
            }
            System.out.println();
        }
    }
    public static boolean issafe(boolean[][] array,int row,int col){
        if (isvalid(array, row-1, col+2)){
            if (array[row-1][col+2]){
                return false;
            }
        }
        if (isvalid(array, row-2, col+1)){
            if (array[row-2][col+1]){
                return false;
            }
        }
        if (isvalid(array, row-2, col-1)){
            if (array[row-2][col-1]){
                return false;
            }
        }
        if (isvalid(array, row-1, col-2)){
            if (array[row-1][col-2]){
                return false;
            }
        }
        return true;
    }
    public static boolean isvalid(boolean[][] array,int row,int col){
        if (row>=0 && row< array.length && col>=0 && col< array.length){
            return true;
        }
        return false;
    }
}