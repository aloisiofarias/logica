package logica;


import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class InicializaAmbiente {

	static String msg = "";

	public  boolean inicializarPastas(ArrayList<?> parametros) throws IOException {
		
		String dirDestinoStr = parametros.get(1).toString();
		
		File dirDestino = new File(dirDestinoStr);
		if(!dirDestino.exists()){
			msg += "Criando pasta de destino em " + dirDestinoStr + "\n\n";	
			new File(dirDestinoStr).mkdirs();		
			dirDestino.setExecutable(true,false);
			dirDestino.setReadable(true,false);
			dirDestino.setWritable(true,false);		
		}
															
		return true;
	}//inicializarPastas
							
}
