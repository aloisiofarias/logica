package logica;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import com.opencsv.CSVWriter;

public class MontaQuadroCsv2 {

	public void montarQuadro(ArrayList<String>  parametros ) throws IOException{
			
		String nvarStr = parametros.get(0);		 
		String saida   = parametros.get(1);
		String data    = parametros.get(2);		 			 		
		///String arquivo = saida + data + ".txt";
		String csv     = saida + data + ".csv";	
			
		int nvar   = Integer.parseInt((String) nvarStr );
		int varIni = 65;
		
		String[] nomeVars = new String[nvar + 1];
						
		//CRIANDO NOMES DAS VARIAVEIS
		//===========================			
		for(int i = 0; i < nvar; i++) {
			char chr = (char) (varIni + i);
			nomeVars[i] = String.valueOf(chr) + ","; 
			System.out.println("VAR = " + nomeVars[i]);												
		}
		
		nomeVars[nomeVars.length-1] = "Saida"; 
										    
	    ///////////////////////////////////////////
	    ///GERAR AS COMBINAÇÕES BINÁRIAS NUM VETOR
	    //////////////////////////////////////////
	    			    
	    String [] binarios = montarVetorBinario(nvar);
	    String [][] bin =  new String [binarios.length][nvar];
	    
	    for(int i=0; i < binarios.length; i++) {			   				    		    		    			    	
			for(int j=0; j < nvar; j++) {
				//writer.write("|");
				//bin[i][j] = String.valueOf(binarios[i].charAt(j))+",";	
				bin[i][j] = String.valueOf(binarios[i].charAt(j))+",";

				System.out.println("bin[" + i+ "][" + j + "] = " + bin[i][j]);
			 }
		}

		gravaCsv(csv, nomeVars, binarios, bin, nvar);	
		
	}//montarQuadroCsv
	
	
	//MONTAR VETOR BINÁRIO
	//====================
	private String[] montarVetorBinario(int nvar){
		int      numCombinaTotal = (int) Math.pow(2, nvar);				
		String[] numBinario      = new String[numCombinaTotal];		 		 
		String fmt               = "%" + nvar + "s";		
		
		for(int j = 0; j < numCombinaTotal; j++) {			 			 			 
			numBinario[j] = String.format(fmt, Integer.toBinaryString(j)).replace(' ', '0') + ",";	 
		}			
		return 	numBinario;		
	}
	
	//GRAVAR CSV
	//==========			
	public static void gravaCsv(String csv, String[] nomeVars, String[] binarios, String[][] bin, int nvar) throws IOException {
      
    	CSVWriter  escritor = new CSVWriter(new FileWriter(csv));
    	
        String linha;
        
        escritor.writeNext(nomeVars);        
        
        for(int i=0; i < binarios.length; i++) {			   				    	
	    		    		    	
			for(int j=0; j < nvar; j++) {
				//writer.write("|");
				bin[i][j] = String.valueOf(binarios[i].charAt(j));	
				//escritor.writeAll(bin[i][j]);
				escritor.writeAll(java.util.Arrays.asList(bin));
				//System.out.println("bin[" + i+ "][" + j + "] = " + bin[i][j]);
			 }
						 
        }		
		
			 
//        while ((linha = leitor.readLine()) != null) {
//    	
//            String linhaCsv =  linha.replace("\t", ",").replace(" ", ",");
//            escritor.writeNext(linhaCsv);
//
//        }      

	}
	
	
}//MontaQuadroPossibilidades
