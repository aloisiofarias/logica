package logica;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class MontaQuadroTxt {

	public void montarQuadro(ArrayList<String>  parametros ) throws IOException {
			
		 String nvarStr = parametros.get(0);		 
		 String saida   = parametros.get(1);
		 String data    = parametros.get(2);
		 
		 int nvar = Integer.parseInt((String) nvarStr );
		 
		System.out.println(saida);
		System.out.println(data);
		
		String arquivo = saida + data + ".txt";
		String csv     = saida + data + ".csv";	
			
		String[] nomeVars = new String[nvar + 1];
		
		int varIni = 65;
		
		//CRIANDO NOMES DAS VARIAVEIS
		//===========================
			
		for(int i = 0; i < nvar; i++) {
			char chr = (char) (varIni + i);
			nomeVars[i] = String.valueOf(chr); 
			System.out.println("VAR = " + nomeVars[i]);												
		}
		
		nomeVars[nomeVars.length-1] = " Saida"; 
		String x = "\u253C"; // CRUZAMENTO
		String Z = "\u2500"; // SUBLINHADO
		                 				
		String sublinha2 =	"";
		String sublinha3 =	"";
		String sublinha4 =	"";
		String sublinha5 =	"";
		
		String sublinha = "";
		String sublinha6 = Z + Z + x + Z + x + Z + x + Z + x + Z + x + Z + x + Z + x; 
		String sublinha6a = Z.repeat(90);
		
		switch (nvar) {
			case 2:
				sublinha = sublinha2;
				break;
			case 3:
				sublinha = sublinha3;
				break;
			case 4:
				sublinha = sublinha4;
				break;
			case 5:
				sublinha = sublinha5;
				break;
			case 6:
				sublinha = sublinha6 + sublinha6a;
				break;
		}
				
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivo, true))) {
		    
			writer.write(" #");
		    for(int j = 0; j < nomeVars.length; j++) { //PIPES SEPARADORES DE VARIAVEIS
		    	writer.write("|");
		    	writer.write(nomeVars[j]);
		    }
		    
		    writer.newLine();
		    writer.write(sublinha);
		    writer.newLine();
		    
		    ///////////////////////////////////////////
		    ///GERAR AS COMBINAÇÕES BINÁRIAS NUM VETOR
		    //////////////////////////////////////////
		    			    
		    String [] binarios = montarVetorBinario(nvar);
		    String [][] bin =  new String [binarios.length][nvar];
		    
		    for(int i=0; i < binarios.length; i++) {			   				    	
		    	
				if(i < 10) {
					writer.write(" "+i+"");
				}else {
					writer.write(i+"");
				}		    	
		    	
				for(int j=0; j < nvar; j++) {
					writer.write("|");
					bin[i][j] = String.valueOf(binarios[i].charAt(j));	
					writer.write(bin[i][j]);
					System.out.println("bin[" + i+ "][" + j + "] = " + bin[i][j]);
				 }
				
				 writer.write("|");
				 writer.newLine();
				 
				 if(i <= binarios.length) {
					 writer.write(sublinha);
					 		
				 }else {
					 writer.write(sublinha6a); 
				 }
				 writer.newLine();
			}
		     	   

		} catch (IOException e) {
		    System.out.println("Erro ao adicionar conteúdo: " + e.getMessage());
		}								
	
//		try {
//			//exportCvs(arquivo, csv);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		
	}//montarQuadro
	
	
	//MONTAR VETOR BINÁRIO
	//====================
	private String[] montarVetorBinario(int nvar){
		int numCombinaTotal = (int) Math.pow(2, nvar);				
		String[] numBinario = new String[numCombinaTotal];		 		 
		String fmt = "%" + nvar + "s";		
		for(int j = 0; j < numCombinaTotal; j++) {			 			 			 
			numBinario[j] = String.format(fmt, Integer.toBinaryString(j)).replace(' ', '0');	 
		}			
		return 	numBinario;		
	}
	
	//EXPORTAR PARA DOCX
	//==================	
			
	
//	public static void exportCvs(String arquivo, String csv) throws IOException {
//      
//		 File arquivoTxt = new File(arquivo);
//	        Scanner scanner = new Scanner(arquivoTxt);
//	        File arquivoCsv = new File(csv);
//	        FileWriter writer = new FileWriter(arquivoCsv);
//	        while (scanner.hasNextLine()) {
//	            writer.write(scanner.nextLine() + "\n");
//	        }
//	        writer.close();
//    }
	
}//MontaQuadroPossibilidades
