package extaylor;
import java.util.Scanner;
public class Taylor {
	private int i,prim,marcador;
	private long x, aux;
	private double fa,f,har,au;
	
	Scanner s = new Scanner(System.in);
	Taylor(){
		x=1;
		f=0;
		har=0;
		aux=1;
		fa=1;
		i=0;
		au=0;
	}
	
	public double fat(int n) {
		fa=1;
		if(n>0) {
			for(i=1;i<=n;i++) {
				fa*=i;
			}
		}else {
			fa=1;
		}
			return fa;
	}
	
	public long primo(int n) {
	    prim = 0;
	    
	    int cont = 0;
	    
	    while(cont < n) {
	        prim++;
	        marcador = 0;
	        
	        // Verifica se 'prim' é primo
	        for(i = 1; i <= prim; i++) {
	            if(prim % i == 0) {
	                marcador++;
	            }
	        }
	        
	        // Um número é primo se tem EXATAMENTE 2 divisores
	        if(marcador == 2) {
	            System.out.printf(prim + " ");
	            cont++;
	        }
	    }
	    
	    return prim;
	}
	
	public double tay(double x,int n){
		f=0;
		au=1;
		fa=1;
		for(i=0;i<=n;i++) {
			if(i>0) {				
				fa=fa*i;
				System.out.println(fa);
			}else {
				fa=1;
			}
			au=(Math.pow(x, i));
			if(i%2==0) {
				f=f+au/fa;
			}
			else {
				f=f-au/fa;
			}
		}
		return f;
	}
		
	public double geo(double a, double r,  int n) {
		for(i=0;i<=n;i++) {
			f=f + a *(Math.pow(r, i));
		}
		return f;
	}
	
	public double harm(int n) {
		for(i=1;i<=n;i++) {
			f=i;
			har=har+(1/f);
		}
		return har;
	}
	
	public long fibo(int n){
		
		if (n>2) {
			for(i=3;i<=n;i++) {
				x=x+aux;
				aux=x-aux;	
			}
		}
		else {
			x=1;
		}
		return x;
	}
}
