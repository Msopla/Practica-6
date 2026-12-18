package model;

public class Docente extends Thread {
	private final int numero;
	private final double[][] est =new double[30][12];
	
	public Docente(int numero) {
		super("Docente"+numero);
		this.numero= numero;
	}

	@Override
	public void run() {
		for(int estudiante =0; estudiante<est.length;estudiante++) {
			double sumPromedio=0;
			for(int nota=0;nota<10;nota++) {
				double valor= generarNota();
				while(valor<=2) {
					valor= generarNota();
				}
				est[estudiante][nota]=valor;
				sumPromedio +=valor;
			}
			est[estudiante][10]=Math.round(sumPromedio*10)/10.0;
			System.out.println(getName()+"Registro a estudiante"+(estudiante+1));
			try {
				Thread.sleep(50);
			}catch (InterruptedException e) {
				return;
			}
		}
		super.run();
	}
	private double generarNota() {
		return Math.round(Math.random()*100)/10.0;
	}
	public int getNumero() {
		return numero;
	}
	public double[][] getEstudiantes(){
		return est;
	}
	

}
