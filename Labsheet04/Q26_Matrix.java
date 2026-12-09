class Matrix {
 int[][] values;static String matrixType="2x2 Matrix";
 Matrix(int[][] data){values=data;}
 void calculate(Matrix other){int[][] sum=new int[2][2],difference=new int[2][2];for(int i=0;i<2;i++)for(int j=0;j<2;j++){sum[i][j]=values[i][j]+other.values[i][j];difference[i][j]=values[i][j]-other.values[i][j];}System.out.println("Addition:");display(sum);System.out.println("Subtraction (first - second):");display(difference);}
 void display(int[][] data){for(int[] row:data){for(int value:row)System.out.print(value+" ");System.out.println();}}
 public static void main(String[] args){int[][] a={{1,2},{3,4}},b={{5,6},{7,8}};Matrix m1=new Matrix(a),m2=new Matrix(b);System.out.println(matrixType);m1.calculate(m2);}
}
