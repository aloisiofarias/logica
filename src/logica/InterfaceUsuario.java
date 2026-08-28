package logica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
//import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.text.NumberFormatter;

import net.miginfocom.swing.MigLayout;

public class InterfaceUsuario  extends JPanel implements ActionListener, WindowListener, ItemListener {

	static JFrame frame = new JFrame("Gerar Quadro de Combinações");
			
	ArrayList<String> parametros = new ArrayList<String>();
	
	//static Timestamp timestamp   = new Timestamp(System.currentTimeMillis());  

	//private static String data = new SimpleDateFormat("yyyyMMdd_").format(timestamp.getTime()); 
	//private static String data = new SimpleDateFormat("yyyyMMdd_HHmmss").format(timestamp.getTime());
	
	//private String data;
	
	private static final long serialVersionUID = 1L;
	
	public static String drive = "";	
	
	JFileChooser fc   = null;	
	
	private static String barra = Util.barra();
	private static String user  = Util.usuario().toString();
	private static String so    = Util.sistema().toString();
			
	private static String soStr        = "S.O.  : ";
	private static String userStr      = "User : ";		
	private static String varStr       = "Qtd Var";
	private static String destinoStr   = "Destino";		
	private static String usuario = user;
				
	String pathArqOut = user + barra + "Desktop" + barra + "COMBINAÇÕES LÓGICAS" + barra;
		
	JFormattedTextField varTxt = new JFormattedTextField();
		
    JLabel soLbl      = null;
    JLabel userLbl    = null;
    JLabel varLbl     = null;
    JLabel destinoLbl = null;    

	JButton abrirDestinoBtn  = new JButton("ABRIR PASTA");    
	JButton montaQuadBtn     = new JButton("MONTAR QUADRO");
	JButton sairBtn          = new JButton("SAIR");
			
	JTextField soTxt         = new JTextField(10);
	JTextField userTxt       = new JTextField(15);		
	JTextField pathArqOutTxt = new JTextField(40);	
	JTextField byTxt         = new JTextField(1);
					
    public InterfaceUsuario(String user) {
 
    	NumberFormatter numVar = new NumberFormatter();
		numVar.setMinimum(2);
		numVar.setMaximum(6);		
		numVar.setAllowsInvalid(false);
		
		varTxt = new JFormattedTextField(numVar);
		varTxt.setPreferredSize(new Dimension(25, 25));
		varTxt.setText("6");
		varTxt.setHorizontalAlignment(JTextField.CENTER);
				
        soLbl       = new JLabel(soStr + so);        
        userLbl     = new JLabel(userStr + usuario);        
    	varLbl      = new JLabel(varStr);
    	destinoLbl  = new JLabel(destinoStr);    	
    	
    	soLbl.setLabelFor(soTxt);	
    	userLbl.setLabelFor(userTxt);
    	varLbl.setLabelFor(varTxt);    	    	
    	destinoLbl.setLabelFor(pathArqOutTxt);
				
    	soTxt.setText(soStr + so);
        soTxt.setEnabled(true);
        soTxt.setBorder(null);
        soTxt.setBackground(null);
        soTxt.setForeground(Color.CYAN);
        soTxt.setBackground(Color.BLACK);
                                
        userTxt.setText(userStr + usuario);
        userTxt.setEnabled(true);
        userTxt.setBorder(null);
        userTxt.setBackground(null);  
        userTxt.setForeground(Color.CYAN);
        userTxt.setBackground(Color.BLACK);
        
        varLbl.setText("<html><b>" + varStr + "</html></b>");       
    	destinoLbl.setText("<html><b>" + destinoStr + "</html></b>");    	
                    
        varTxt.setForeground(Color.RED);
           	    	
        byTxt.setText("by afarias");
        byTxt.setEnabled(true);
        byTxt.setBorder(null);
        byTxt.setBackground(null); 
        byTxt.setForeground(Color.BLUE);
                     
        pathArqOutTxt.setText(pathArqOut);      
                
        montaQuadBtn.setSize(120,80);
        montaQuadBtn.setVisible(true);		
		sairBtn.setSize(120,80);
		sairBtn.setVisible(true);
		abrirDestinoBtn.setSize(120,80);
		abrirDestinoBtn.setVisible(true);
        
		JPanel painelBotao = new JPanel();
		GridLayout layout  = new GridLayout(4, 1); 
		layout.setVgap(5); 
		painelBotao.setLayout(layout);
        painelBotao.add(abrirDestinoBtn);
        painelBotao.add(montaQuadBtn);  
        painelBotao.add(byTxt,"align left bottom");		
                    
        JPanel painelInput  = new JPanel();
        painelInput .setLayout(new BorderLayout());
                               
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(varLbl);
        topPanel.add(varTxt);
        topPanel.add(new JPanel() {{ setPreferredSize(new Dimension(415, 0)); }});
        painelInput.add(topPanel, BorderLayout.NORTH);
        
        JPanel bottomPanel = new JPanel(new FlowLayout());
        bottomPanel.add(destinoLbl);
        bottomPanel.add(pathArqOutTxt);
        painelInput.add(bottomPanel, BorderLayout.CENTER);
 		    		    	
	        frame.add(soTxt,       "wrap");
	        frame.add(userTxt,     "wrap");			        		
			frame.add(painelInput, "wrap");
			frame.add(painelBotao, "wrap");		
			frame.add(sairBtn, "align right bottom wrap");
						
			montaQuadBtn.addActionListener(this);
			sairBtn.addActionListener(this);				
			abrirDestinoBtn.addActionListener(this);			
					
    }//InterfaceSplitTxt
    	     
		        		
		private static void createAndShowGUI() throws IOException {	
			
			InputStream is = InterfaceUsuario.class.getResourceAsStream("/resources/binary.png");			
		    ImageIcon icon = new ImageIcon(ImageIO.read(is));		    
		    frame.setIconImage(icon.getImage());
			
		        frame.setLayout(new MigLayout("insets 10 5 0 0", "", ""));
		        frame.setSize(400, 200);
		        frame.setResizable(true);
		        frame.setLocationRelativeTo(null);		                		        	
		        	                 	            		                   	        		
		        frame.setVisible(true);		        		      
		        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);		        		        		        		        		       		        
				frame.add(new InterfaceUsuario(null));
		        frame.pack();	        
		    }
			        
		public static void main(String[] args) {			 		 
		        SwingUtilities.invokeLater(new Runnable() {
		            public void run() {
			        UIManager.put("swing.boldMetal", Boolean.FALSE);
		                try {
							createAndShowGUI();
						} catch (IOException e) {
							e.printStackTrace();
						}
		            }
		        });
		    }

		public void actionPerformed(ActionEvent evt) {
					
			LocalDateTime now = LocalDateTime.now();       
		    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
		    String data = now.format(formatter);    	
		    //System.out.println("data = " + data);
	    								
			 parametros.clear();
			 parametros.add(varTxt.getText());
			 parametros.add(pathArqOut);
			 parametros.add(data);
			 
			 InicializaAmbiente ia = new InicializaAmbiente();
			 try {
				ia.inicializarPastas(parametros);
			} catch (IOException e) {
				e.printStackTrace();
			}
			 			 
			 if(pathArqOut != null) {
				 pathArqOut = pathArqOutTxt.getText();
			 }else {
				 pathArqOut = user + barra + "Desktop" + barra + "QUADRO_LOGICO" + barra;
			 }				 			 			 
			 			
		Object source = evt.getSource();	
			 			 
		if(source == sairBtn){
			System.exit(0);
		}
							 			 
		if (source == abrirDestinoBtn) {  
		    fc = new JFileChooser(pathArqOut);
		    fc.setFileSelectionMode(JFileChooser.FILES_ONLY);
		    
		    fc.addActionListener(e -> {
		        if (e.getActionCommand().equals(JFileChooser.APPROVE_SELECTION)) {
		            File arquivoSelecionado = fc.getSelectedFile();
		            if (arquivoSelecionado != null && arquivoSelecionado.exists()) {
		                fc.cancelSelection();
		                
		                new Thread(() -> {
		                    try {
		                        // Usa o comando nativo do Windows para abrir o arquivo
		                        String path = arquivoSelecionado.getAbsolutePath();
		                        new ProcessBuilder("cmd", "/c", "start", "\"\"", "\"" + path + "\"").start();
		                    } catch (IOException ex) {
		                        ex.printStackTrace();
		                    }
		                }).start();
		            }
		        }
		    });

		    int option = fc.showOpenDialog(null);                                                             
		    if (option == JFileChooser.APPROVE_OPTION && fc.getSelectedFile() != null) {                    
		        pathArqOutTxt.setText(fc.getSelectedFile().toString() + barra);
		        pathArqOut = pathArqOutTxt.getText();
		    }        
		}
		
			 			 
		if(source == montaQuadBtn){
			 //MontaQuadroTxt  mqt = new MontaQuadroTxt();
			// MontaQuadroCsv  mqc = new MontaQuadroCsv();
			 //MontaTabelaXlsx mtx = new MontaTabelaXlsx();
			 
			 String mensagem = "Digite a quantidade de variáveis. Um inteiro entre 2 e 6";
			 				 
			 try {
		            Object value = varTxt.getFormatter().stringToValue(varTxt.getText());
		            
		            boolean a = value.toString().trim().isEmpty();
		            boolean b = value == null;
		            
		            if (a || b){
		            	JOptionPane.showMessageDialog(null,mensagem,"Quantidade de variáveis é obrigatória",JOptionPane.ERROR_MESSAGE);
		            }else{
						 //int xvar = Integer.parseInt(varTxt.getText().trim());
						 //mqt.montarQuadro(parametros);
						 //mqc.montarQuadro(parametros);
						 try {
							MontaTabelaXlsx.gravarArquivoXlsx(parametros);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						 											 
		            }
		        } catch (ParseException e) {			        	
		        	JOptionPane.showMessageDialog(null,mensagem,e+"",JOptionPane.ERROR_MESSAGE);
		        }			 
			 
		 }
			 			 							 
	}//actionPerformed
		 	 
		    public void windowOpened(WindowEvent e) { }	 
		    public void windowIconified(WindowEvent e) { }		 
		    public void windowDeiconified(WindowEvent e) { }		 
		    public void windowActivated(WindowEvent e) { }		 
		    public void windowDeactivated(WindowEvent e) { }		 
		    public void windowGainedFocus(WindowEvent e) { }		 
		    public void windowLostFocus(WindowEvent e) { }		 
		    public void windowStateChanged(WindowEvent e) { }
		 	public void windowClosing(WindowEvent e) { }		 
		    public void windowClosed(WindowEvent e) { }
			public void itemStateChanged(ItemEvent e) {	}		
			
}//InterfaceSpliTxt

