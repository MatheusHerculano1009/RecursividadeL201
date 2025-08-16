package controller;

public class RecursividadeL201Controller {
	
	public int Produto(int a, int b) {
		if (b == 0) {
			return 0;
		}
		else {
			if (a > 0 && b < 0 || a < 0 && b < 0) {
				a = -a;
				b = -b;
			}
			return a + Produto(a, b - 1);
		}
	}

}
