// Nome:Lucas Bruck; RA:2612259

import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Leitura{
	public String entDados(){

        InputStreamReader tec = new InputStreamReader(System.in);
        BufferedReader bufTec	=  new BufferedReader(tec);

		String ret = "";
	
		try{
			ret = bufTec.readLine();
		}
		catch(IOException ioe){
			System.out.println("ERRO JVM oou de RAM");
		}
		return ret;
	}
	public String entDados(String rotulo){
		System.out.println(rotulo);
		return entDados();
	}


    public float entDadosFLot(String rotulo){
		float rest = 0;
		String saida = entDados(rotulo);
		rest = Float.parseFloat(saida);
		return rest;
	}
	public float entDadosFLot(){
		float rest = 0;
		String saida = entDados();
		rest = Float.parseFloat(saida);
		return rest;
	}

	public int entDadosInt(String rotulo){
		int rest = 0;
		String saida = entDados(rotulo);
		rest = Integer.parseInt(saida);
		return rest;
	}
	public int entDadosInt(){
		int rest = 0;
		String saida = entDados();
		rest = Integer.parseInt(saida);
		return rest;
	}

}
