package logica;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class MontaTabelaXlsx {

    public static void gravarArquivoXlsx(ArrayList<String> parametros) throws Exception {

        String nvarStr = parametros.get(0);
        String saida   = parametros.get(1);
        String data    = parametros.get(2);
        String xlsx    = saida + data + ".xlsx";

        int nvar = Integer.parseInt(nvarStr);
        int varIni = 64; // ASCII para o caractere imediatamente anterior a 'A'

        String[] nomeVars = new String[nvar + 2];

        // 1. Monta os nomes do cabeçalho
        montarVetorNomes(nvar, varIni, nomeVars);

        // 2. Gera os binários retornando o vetor corretamente
        String[] binarios = montarVetorBinario(nvar);
        String[][] bin = gerarMatrizBinaria(nvar, binarios);

        // 3. Grava o arquivo XLSX
        gravaXlsx(binarios, nvar, bin, xlsx, nomeVars);
    }

    // MONTAR NOMES DAS VARIÁVEIS (HEX, A, B, C..., SAIDA)
    // ==================================================
    public static void montarVetorNomes(int nvar, int varIni, String[] nomeVars) {
        nomeVars[0] = "HEX"; // Altera "#" para "HEX"
        for (int i = 1; i <= nvar; i++) {
            char chr = (char) (varIni + i);
            nomeVars[i] = String.valueOf(chr); // A, B, C...
        }
        nomeVars[nvar + 1] = "SAIDA";
    }

    // GERAR MATRIZ BINÁRIA
    // ====================
    public static String[][] gerarMatrizBinaria(int nvar, String[] binarios) {
        String[][] bin = new String[binarios.length][nvar];
        for (int i = 0; i < binarios.length; i++) {
            for (int j = 0; j < nvar; j++) {
                // Pega apenas o caractere '0' ou '1', sem vírgulas
                bin[i][j] = String.valueOf(binarios[i].charAt(j));
            }
        }
        return bin;
    }

    // MONTAR VETOR BINÁRIO
    // ====================
    private static String[] montarVetorBinario(int nvar) {
        int numCombinaTotal = (int) Math.pow(2, nvar);
        String[] numBinario = new String[numCombinaTotal];
        String fmt = "%" + nvar + "s";

        for (int j = 0; j < numCombinaTotal; j++) {
            // Preenche com zeros à esquerda sem concatenar vírgula
            numBinario[j] = String.format(fmt, Integer.toBinaryString(j)).replace(' ', '0');
        }
        return numBinario;
    }

    // GRAVAR XLSX VIA APACHE POI
    // ==========================
    public static void gravaXlsx(String[] binarios, int nvar, String[][] bin, String xlsx, String[] nomeVars) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Combinações");

        // Estilos
        CellStyle styleHeader = workbook.createCellStyle();
        Font fontHeader = workbook.createFont();
        fontHeader.setBold(true);
        styleHeader.setFont(fontHeader);
        styleHeader.setAlignment(HorizontalAlignment.CENTER);

        CellStyle styleCenter = workbook.createCellStyle();
        styleCenter.setAlignment(HorizontalAlignment.CENTER);

        // 1. Escreve a linha do Cabeçalho (Linha 0)
        Row rowCabecalho = sheet.createRow(0);
        for (int i = 0; i < nomeVars.length; i++) {
            Cell cell = rowCabecalho.createCell(i);
            cell.setCellValue(nomeVars[i]);
            cell.setCellStyle(styleHeader);
        }

        // 2. Escreve as Linhas de Dados 
        for (int i = 0; i < binarios.length; i++) {
            Row row = sheet.createRow(i + 1);

            // Coluna 0: Valor Hexadecimal (ex: 0x00, 0x01, 0x0A...)
            Cell cellHex = row.createCell(0);
            cellHex.setCellValue(String.format("0x%02X", i));
            cellHex.setCellStyle(styleCenter);

            // Colunas 1 até N: Variáveis (A, B, C, D...)
            for (int j = 0; j < nvar; j++) {
                Cell cellBin = row.createCell(j + 1);
                cellBin.setCellValue(Integer.parseInt(bin[i][j])); // Salva como número inteiro
                cellBin.setCellStyle(styleCenter);
            }

            // Última Coluna: SAIDA (célula criada em branco)
            Cell cellSaida = row.createCell(nvar + 1);
            cellSaida.setCellValue("");
            cellSaida.setCellStyle(styleCenter);
        }

        // Ajusta a largura de todas as colunas automaticamente
        for (int i = 0; i < nomeVars.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Grava no disco
        try (FileOutputStream arqXlsx = new FileOutputStream(xlsx)) {
            workbook.write(arqXlsx);
        }
        workbook.close();
        System.out.println("Arquivo XLSX gravado com sucesso!");
    }

} // MontaTabelaXlsx Class