package model;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class Cavaleiros extends Thread {
	
	//constantes
	private static final int POSICAO_CORREDOR = 2000;
	private static final int POSICAO_TOCHA = 500;
	private static final int POSICAO_PEDRA = 1500; 
	
	//Objetos
	private static Semaphore tocha = new Semaphore(1);
	private static Semaphore pedra = new Semaphore(1);
	private static List<Integer> portasDisponiveis = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
	private static int portaSalva = new Random().nextInt(4) + 1;
	
	private static Object TrancarPortas = new Object();
	
    private int id;
    private int posicao = 0;
    private int velocidade;
    private boolean pegouTocha = false;
    private boolean pegouPedra = false;
    private Random rand = new Random();
	
    
	public Cavaleiros(int id) {
        this.id = id;
        this.velocidade = rand.nextInt(3) + 2;
	}

	public void run() {
		while(posicao < POSICAO_CORREDOR) {
			posicao += velocidade;
			
			if(posicao >= POSICAO_TOCHA && !pegouTocha) {
				if(tocha.tryAcquire()) {
					pegouTocha = true;
					velocidade += 2;
					System.out.println("O cavaleiro: "+ id+ " pegou a tocha! "+ "Sua nova velocidade: "+ velocidade);
				}
			}
			
			if(posicao >= POSICAO_PEDRA && !pegouPedra) {
				if(pedra.tryAcquire()) {
					pegouPedra = true;
					velocidade += 2;
					System.out.println("O cavaleiro: "+ id + " pegou a pedra! " + "Sua nova velocidade é: " + velocidade);
				}
			}
			
			try {
				Thread.sleep(50);
			}catch(Exception e) {
				System.err.println(e.getMessage());
			}
			
	        int portaEscolhida = escolherPorta();
	        if (portaEscolhida == portaSalva) {
	            System.out.println("🏁 Cavaleiro " + id + " ESCAPOU pela porta " + portaEscolhida + "!");
	        } else {
	            System.out.println("💀 Cavaleiro " + id + " foi devorado pela porta " + portaEscolhida + "!");
	        }
	        
		}
		
	}

	private int escolherPorta() {
        synchronized (TrancarPortas) {
            int index = rand.nextInt(portasDisponiveis.size());
            int porta = portasDisponiveis.remove(index);
            return porta;
        }
	}

}
