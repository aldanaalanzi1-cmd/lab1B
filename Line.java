public class Line {
	
     private  Point  start  , end;
     static   int  counter;
     
	public Line(Point  a, Point  b ) {
		start = a;
		end = b;
		counter++;
	}
	
	public  Point  getStart(){
		return  start;
	}
	
	public  Point  getEnd(){
		return  end;
	}
	
	public int getNumLines(){
		return  counter;
	}
	
	public  double [] Slope(){
		double []  R = new double[2];
		
		if (start.getX() == end.getX()) {
			R[0] = 0;  // vertical line
			return  R;
		}
		R[0]= 1;   // Not vertical line
		R[1]= (double) (start.getY() - end.getY())/ (double)(start.getX() - end.getX());
		return   R;
	}


	public boolean isParallel(Line  Aline){
		double [] S1 = new double [2];
		double [] S2 = new double [2];
		S1 = Aline.Slope();
		S2 = Slope();
		return  S1[0] == S2[0] && S1[1] == S2[1]; 
	}
	

	public   String toString(){
		return  " Line from " + start.toString() + " to " + end.toString();
	}
}