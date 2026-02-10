import  java.util.*;

public class Test {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Line  []  L= new Line[10];
		int  i, j;
		Point  p1, p2 ;
		double []  R= new double[2];
		
		System.out.print(" Do you have  lines?(y/n)");
		while (scan.next().equals("y")){
			p1= new Point();
			System.out.print(" Enter x y coord of start point: ");
			p1.setX(scan.nextInt()); p1.setY(scan.nextInt()); 
			p2= new Point();
			System.out.print(" Enter x y coord of end point: ");
			p2.setX(scan.nextInt()); p2.setY(scan.nextInt()); 
			
			if (p1.equals(p2)) 
				System.out.println(" Not a line!");
			else 
	           L[Line.counter]= new Line(p1, p2);
	           
	        System.out.print(" More lines?(y/n)");
		}
		
        System.out.println(" No. of lines created:" + L[0].getNumLines());



        for (i=0; i<Line.counter; i++)
        	if (L[i]!=null){
        		R = L[i].Slope();
        		System.out.print(L[i].toString());
        		if (R[0]==0)  System.out.print("\n It is vertical. ");
        		else System.out.printf("\n    Slope= %6.2f " , R[1]);
        		System.out.printf("  Length = %6.2f \n" ,	L[i].getStart().distance(L[i].getEnd()) );
        		
        	}
        


        for (i=0; i<Line.counter-1; i++)
        	for (j=i+1; j<Line.counter; j++)
        		if (L[i]!=null && L[j]!=null && L[i].isParallel( L[j]))
        				System.out.println(L[i].toString()+ " is parallel to "+L[j].toString() );
	}
}

/*
  Do you have  lines?(y/n)y
 Enter x y coord of start point: 1  2
 Enter x y coord of end point: 3  4
 More lines?(y/n)y
 Enter x y coord of start point: 4  8
 Enter x y coord of end point: 5   -6
 More lines?(y/n)y
 Enter x y coord of start point: 2  1
 Enter x y coord of end point: 6  7
 More lines?(y/n)y
 Enter x y coord of start point: 0  0
 Enter x y coord of end point: 0  0
 Not a line!
 More lines?(y/n)y
 Enter x y coord of start point: 0  3
 Enter x y coord of end point: 0  -1
 More lines?(y/n)n
 No. of lines created:4
 Line from  Point (1,2) to  Point (3,4)
    Slope=   1.00   Length =   2.83 
 Line from  Point (4,8) to  Point (5,-6)
    Slope= -14.00   Length =  14.04 
 Line from  Point (2,1) to  Point (6,7)
    Slope=   1.50   Length =   7.21 
 Line from  Point (0,3) to  Point (0,-1)
 It is vertical.   Length =   4.00 

Do you have  lines?(y/n)y
 Enter x y coord of start point: 0  0
 Enter x y coord of end point: 5  5
 More lines?(y/n)y
 Enter x y coord of start point:   7  5
 Enter x y coord of end point: 2  0
 More lines?(y/n)n
 No. of lines created:2
 Line from  Point (0,0) to  Point (5,5)
    Slope=   1.00   Length =   7.07 
 Line from  Point (7,5) to  Point (2,0)
    Slope=   1.00   Length =   7.07 
 Line from  Point (0,0) to  Point (5,5) is parallel to  Line from  Point (7,5) to  Point (2,0)
 
 Do you have  lines?(y/n)y
 Enter x y coord of start point: 1  0
 Enter x y coord of end point: 1  3
 More lines?(y/n)y
 Enter x y coord of start point: -1  0
 Enter x y coord of end point: -1  10
 More lines?(y/n)n
 No. of lines created:2
 Line from  Point (1,0) to  Point (1,3)
 It is vertical.   Length =   3.00 
 Line from  Point (-1,0) to  Point (-1,10)
 It is vertical.   Length =  10.00 
 Line from  Point (1,0) to  Point (1,3) is parallel to  Line from  Point (-1,0) to  Point (-1,10)
 */
