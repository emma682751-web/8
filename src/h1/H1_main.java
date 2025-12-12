package h1;

public class H1_main {
	public static void main(String[] args) {
		Bruch e = new Bruch(5,3), s = new Bruch(15,19);
		
		e.shorten();
		
		System.out.println(e.zaehler);
		System.out.println(e.nenner);
		System.out.println(e.hasSameValueAs(s));
	}
}

class Bruch {
	int zaehler, nenner;
	
	Bruch(int zaehler1, int nenner1) {
		if(nenner1 != 0) {
		zaehler = zaehler1;
		nenner = nenner1;
		} else {
			System.out.println("Nenner != 0 machen bitte :)");
		}
	}
	
	private int ggT(int x, int y) {
		int r;
		int max, min;
		
		if(x > y) {
			max = x;
			min = y;
		} else {
			max = y;
			min = x;
		}
		
		do {
			r = rest(max, min);
			max = min;
			min = r;
		} while (r != 0);
			
		return max;
	}
	
	private int rest(int x, int y) {
		int r = x - ((x / y) * y);
		
		return r;
	}
	
	public void shorten() {
		int ggT = ggT(zaehler, nenner);
		
		zaehler /= ggT;
		nenner /= ggT;
	}
	
	public boolean hasSameValueAs(Bruch b) {
		shorten();
		b.shorten();
		
		return nenner == b.nenner && zaehler == b.zaehler;
	}
}








