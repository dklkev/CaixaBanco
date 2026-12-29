package projeto;
  import java.util.*;
  import javax.swing.JOptionPane;
public class CaixaEletronicoSimples { 

	public static void main(String[] args) {
		JOptionPane jp=new JOptionPane();
		Scanner sc=new Scanner(System.in); 
		
		
		PessoaFisica conta=new PessoaFisica();
		  //dados
		     
		 String nomeCorreto="dm";
		 String senhaCorreta="123";
		 double saldo=1000.0;
		     
		    boolean logado= false;
		    
		   //login
		     String texto="        bem vindo!"+ "\nEm forme nome e senha";
		    JOptionPane.showMessageDialog(jp, texto);
		     for(int tentativa=1; tentativa<=3; tentativa++) { 
		    	 String nome=jp.showInputDialog(" Nome");
		    	 String senha=jp.showInputDialog(" Senha");
		    	  if(nome.equals(nomeCorreto)&&senha.equals(senhaCorreta)) {
		    		  logado = true;
		    		   break;
		    		  
		    	  }String test= "senha incorreta| tentativas "+ tentativa;
		    	   JOptionPane.showMessageDialog(jp, test);
		     }
		     
		     if(!logado) { 
		    	String erro="Erro";
		    	 JOptionPane.showMessageDialog(jp, erro);
		    	
		    	 return; 
		    	 
		     }
		     //banco 
		     String face="    ================"+" \n     bem-vindo para"+"  \n   ================"+" \nDoutrend conta bancaria";
		       JOptionPane.showMessageDialog(jp,face);
		        ArrayList<String> extrato=new ArrayList<String>();
		         
		         int opcao; 
		        
		     do{
		    	  System.out.println("Oque deseja!");
		          String text="1-ver saldo \n2-deposita \n3-sacar;\n4-extrato \n0-sair";
		    	 JOptionPane.showInputDialog(text);
		    	opcao=sc.nextInt();
		    switch(opcao) {
		    	case 1:
		    		//aria de saldo
		    		
		    		if(opcao>=1) {
		    		  System.out.println(" saldo "+(saldo));	
		    		}break;
		    		//aria de deposito
		    	 case 2:
		    		  
		    		 if(opcao>=0) {
		    			System.out.println("Quanto vc deseja depositar ");
		    			   double valor=sc.nextDouble();
		    			 saldo+=valor;
		    			  extrato.add("extrato do deposito R$="+valor);
		    			  System.out.println("Deposito bem sucedido");
		    		 }else{
		    			 System.out.println("deposito invalido");
		    		 }break;
		    		 //aria de saquer
		    	  case 3:
		    		   System.out.println(" Quanto voçe deseja sacar");
		    		double sacartest=sc.nextDouble();
		    		     if(sacartest<=0 ) {
		    			
		    			     
		    			}else if(sacartest >saldo) {
		    				
		    			  	 System.out.println("saque insuficinte");
		    			}else{
		    				saldo-=sacartest;
		    				extrato.add("extrato  do saquer R$="+sacartest);
		    				 System.out.println("saque feito com suceso");
		    			} break;
		         case 4:
		        	 if(extrato.isEmpty()) { 
		        		 System.out.println("nenhuma operação");
		        	 }else {
		        		 System.out.println("--extrato--");
		        	 }for (String operacao : extrato){ 
		        		 System.out.println(operacao);
		        	 }break;
		   }
		     }while(opcao!=0 );
		     System.out.println("Ate logo!");
		    
		     	     
	


} }