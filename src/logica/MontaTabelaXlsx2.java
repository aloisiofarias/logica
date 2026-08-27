package logica;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class MontaTabelaXlsx2 {
	
	static String[] nomeVars   = null;
	static String[] numBinario = null;
	static String[] binarios   = null;
	static String[][] bin      =  null;
	
	    public static void gravarArquivoXlsx(ArrayList<String>  parametros) throws Exception {
	    	
	    	String nvarStr = parametros.get(0);		 
			String saida   = parametros.get(1);
			String data    = parametros.get(2);		 			 		
			String xlsx    = saida + data + ".xlsx";	
				
			int nvar   = Integer.parseInt((String) nvarStr );
			System.out.println("nvar = " + nvar);
			int varIni = 64;
			
			nomeVars   = new String[nvar + 2];
			
							
			montarVetorNomes(nvar, varIni, nomeVars);
			gerarCombinaçoesBinarias(nvar, binarios, bin);
										
			gravaXlsx(binarios, nvar, bin, xlsx, nomeVars);
			
	    }
	    
		//CRIANDO NOMES DAS VARIAVEIS
		//===========================	
		public static void montarVetorNomes (int nvar, int varIni, String[] nomeVars) throws Exception {
							
			for(int i = 1; i < nvar+1; i++) {
				char chr = (char) (varIni + i);
				nomeVars[i] = String.valueOf(chr); 
				System.out.println("VAR = " + nomeVars[i]);												
			}
			nomeVars[0] = "#"; 
			nomeVars[nvar+1] = "SAIDA";
			
			
			//nomeVars[nomeVars.length-1] = "Saida"; 
			System.out.println(nomeVars[nomeVars.length-1]);
		}
		
	    ///GERAR AS COMBINAÇÕES BINÁRIAS NUM VETOR
	    //========================================
		public static void gerarCombinaçoesBinarias(int nvar,String[] binarios, String[][] bin) {		    			   
		    //String[] binarios = null;
			binarios = montarVetorBinario(nvar);			
		    bin =  new String [binarios.length][nvar];		    
		    for(int i=0; i < binarios.length; i++) {			   				    		    		    			    	
				for(int j=0; j < nvar; j++) {
					bin[i][j] = String.valueOf(binarios[i].charAt(j))+",";
					System.out.println("bin[" + i+ "][" + j + "] = " + bin[i][j]);
				}
			}	    
	    }
		
	  	//MONTAR VETOR BINÁRIO
		//====================
		private static String[] montarVetorBinario(int nvar){
			int numCombinaTotal = (int) Math.pow(2, nvar);				
			String[] numBinario = new String[numCombinaTotal];		 		 
			String fmt          = "%" + nvar + "s";		
			
			for(int j = 0; j < numCombinaTotal; j++) {			 			 			 
				numBinario[j] = String.format(fmt, Integer.toBinaryString(j)).replace(' ', '0') + ",";	
				System.out.println("numBinario[" +  j + "] = " + numBinario[j]);
			}		
			
			
			return 	numBinario;		
		}
		
	  	//GRAVAR XLSX
		//===========
		public static void gravaXlsx(String[] binarios, int nvar, String[][] bin, String xlsx, String[] nomeVars ) throws FileNotFoundException, IOException {
	        Workbook workbook = new XSSFWorkbook();
	        Sheet sheet       = workbook.createSheet("Combinações");	        	        
	        Row rowCabecalho  = sheet.createRow(0);
	        
	        CellStyle style = workbook.createCellStyle();
	        Font font = workbook.createFont();
	        font.setBold(true);
	        style.setFont(font);
	        style.setAlignment(HorizontalAlignment.CENTER);
	        
	        
	        for (int i = 0; i < nomeVars.length; i++) {
	            Cell cell = rowCabecalho.createCell(i);
	            cell.setCellValue(nomeVars[i]);
	            cell.setCellStyle(style);
	            //cell.setCellStyle(style);
	            //sheet.autoSizeColumn(i);
	        }

     
       try (FileOutputStream arqXlsx = new FileOutputStream(xlsx)) {
            workbook.write(arqXlsx);
        }
        workbook.close();
       System.out.println("Arquivo XLSX gravado com sucesso!");
    }

	    
	    
		
	    	    
}//MontaTabelaXlsx Class
