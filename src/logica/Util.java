package logica;

public class Util {
	
	public static String barra(){		
		String barra = "";		
		if(System.getProperty("os.name").contains("Windows")){barra= "\\";}
		if(System.getProperty("os.name").contains("Linux")){barra = "/";}							
		return barra;		
	}
	
	public static String usuario(){	
		return System.getProperty("user.home");			
	}
	
	public static String sistema(){											
		return System.getProperty("os.name");		
	}

	public static String repetir(int tam, String chr ){				
		StringBuffer sb = new StringBuffer();		
		for(int i = 0; i < tam; i++){
			sb.append(chr);			
		}	
		return sb.toString();		
	}

}//Util
