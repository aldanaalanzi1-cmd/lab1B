public class Point {
    private int  x, y;
    
	public Point() {
		x=y=0;
	}

	public Point(int  x, int  y) {
		setX(x);
		setY(y);
	}
	
	public  void  setX(int v){
		x= v;
	}
	
	public  void  setY(int v){
		y= v;
	}
	
	public int  getX(){
		return  x;
	}
	public int  getY(){
		return  y;
	}


	public  double  distance(Point  myPoint){
		return  Math.sqrt(Math.pow(x - myPoint.getX(), 2.0) + Math.pow(y - myPoint.getY(), 2.0));
	}
	

	public  double  distance(int x, int y){
		return  Math.sqrt(Math.pow(this.x - x, 2) + Math.pow(this.y - y, 2));
	}


	public  String  toString(){
		return   " Point (" + x + "," + y +")";
	}
	
	public  boolean  equals(Point  p){
		return  x==p.x  &&  y==p.y ;
	}
}