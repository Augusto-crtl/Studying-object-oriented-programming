//This code was a bigger exercise about series and sequences. 

package extaylor;
public class Main {
	public static void main(String[] args) {
		
		Taylor obj = new Taylor();
		int n,f;
		double a,r;
		String b;
		
		System.out.println("digite qual tarefa você quer realizar:");
		System.out.println("1.Fibonnacci");
		System.out.println("2.Geométrica");
		System.out.println("3.Harmonica");
		System.out.println("4.Taylor");
		System.out.println("5.Primo");
		System.out.println("0.sair");
		n=obj.s.nextInt();
		while(1>0) {
			switch (n) {
				case 0:
					System.out.printf("saindo");
					for (int i = 3; i > 0; i--) {
						System.out.printf(".");
						try {
							Thread.sleep(500);
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					}
					return;
					
				case 1:
					System.out.println("você escolheu Fibonnacci");
					System.out.println("digite n para calcular o termo");
					f=obj.s.nextInt();
					System.out.println("termo "+f+" = "+obj.fibo(f));
					break;
				case 2:
					System.out.println("você escolheu Geométrica");
					System.out.println("digite a,r,n para calcular o termo");
					a=obj.s.nextDouble();
					r=obj.s.nextDouble();
					f=obj.s.nextInt();
					System.out.println("termo "+f+" = "+obj.geo(a, r, f));
					break;
				case 3:
					System.out.println("você escolheu Harmonica");
					System.out.println("digite n para calcular o termo:");
					f=obj.s.nextInt();
					System.out.println("termo "+f+" = "+obj.harm(f));
					break;
				case 4:
					System.out.println("você escolheu Taylor");
					System.out.println("aproximando e^x usando série de taylor:\n");
					System.out.println("digite n e a para calcular o termo:");
					f=obj.s.nextInt();
					a=obj.s.nextDouble();
					System.out.println("fatorial de "+f+" = "+obj.fat(f));
					System.out.println("termo "+f+" = "+obj.tay(a, f));
					break;
				case 5:
					System.out.println("você é burro");
					System.out.println("digite n e sim ou não para imprimir a série para calcular o termo:");
					f=obj.s.nextInt();					
				/*	b=obj.s.next();
					if(b.equalsIgnoreCase("sim")) {
						
					}*/
					System.out.println("termo "+f+" = "+ obj.primo(f));
					break;
				default:
					System.out.println("inválido, tente novamente");
			}
			System.out.println("\n\ndigite qual tarefa você quer realizar:");
			System.out.println("1.Fibonnacci");
			System.out.println("2.Geométrica");
			System.out.println("3.Harmonica");
			System.out.println("4.Taylor");
			System.out.println("5.Primo");
			System.out.println("0.sair");
			n=obj.s.nextInt();
		}
	}

}
