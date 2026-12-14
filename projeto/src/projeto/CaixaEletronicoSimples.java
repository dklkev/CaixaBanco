package projeto;
  import java.util.*;
public class CaixaEletronicoSimples {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		
		  //dados
		 String nomeCorreto="ana carolina";
		  String senhaCorreta="124";
		   double saldo=1000.0;
		    boolean logado= false;
		       System.out.println(" \tbem-vindo! ");
		        System.out.println("  Digite seu nome e senha");
		        
		    //login
		     for(int tentativa=1; tentativa<=3; tentativa++) { 
		    	 System.out.println(" nome");
		    	 String nome=sc.nextLine();
		    	 System.out.println(" senha");
		    	 String senha=sc.nextLine();
		    	  if(nome.equals(nomeCorreto)&&senha.equals(senhaCorreta)) {
		    		  logado = true;
		    		   break;
		    	  }System.out.println("senha incorreta| tentativas "+(3-tentativa));
		     }
		     
		     if(!logado) { 
		    	 System.out.println("conta bloqueada");
		    	
		    	 return; 
		    	 
		     }
		     //banco 
		      System.out.println("      bem-vindo para");
		      System.out.println("      _____________");
		        System.out.println(" Doutrend conta bancaria");
		        ArrayList<String> extrato=new ArrayList<String>();
		         
		         int opcao; 
		        
		     do{
		    	  System.out.println("Oque deseja!");
		          System.out.println("1-ver saldo \n2-deposita \n3-sacar;\n4-extrato \n0-sair");
		    	 
		    	 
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