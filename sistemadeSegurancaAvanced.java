import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

class meuPv { //minha classe operradora de controle de exmplo de dados 
	private String nome = "NOME: ";
    private int id = 0;
    private String email = "nomefulanotal@gmail.com";
    private String senha = "senhaParticular[x]";
    
    public String getNome() { return nome; } // meu Override de dados exemplares
    public void setNome(String meuNome) { this.nome = meuNome; }
    public int getId() { return id; }
    public void setId(int meuId) { this.id = meuId; }
    public String getEmail() { return email;  }
    public void setEmail(String meuEmail) { this.email = meuEmail; }
    public String getSenha() { return senha; }
    public void setSenha(String minhaSenha) { this.senha = minhaSenha; }
    
    @Override // como ele deve chamar e no formato que quero 
    public String toString() { return " [ | " + nome + " [ | " + id + " [ | " + email + " [ | " + senha + " [ | "; }
    
    public static void main(String[] args) { // puxo meu primeiro S[] args para trazer um novo objeto de chamada
    	meuPv dadosColetados = new meuPv();
        
        System.out.println(dadosColetados.nome); // replico isso chamando em um getters
        System.out.println(dadosColetados.id);
        System.out.println(dadosColetados.email); //TA ERRADO!
        // agr ta certo kkk
        System.out.println(dadosColetados.senha);
    } 
}

class AnaliseDeDados { // crio minha segund class para criar a configuração real do que pretendo criar do sistema 
	String nome;
    int id;
    String email;
    String senha;
    
    public AnaliseDeDados() {}; // crio meu 2° obj para chamar na hora de imprimir o relatorio final de dados 
    
    public AnaliseDeDados(String nome, int id, String email, String senha) {
    	this.nome = nome; // confirmação dos dados preenchidos
        this.id = id;
        this.email = email;
        this.senha = senha;
    }
}
//GENTE??? FUI HACKEADO??? OXIIIIII
// crio minha class principal MAIN

public class sistemadeSegurancaAvanced {
	public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        Map<Integer, String> dados1 = new HashMap<>(); // crio meus 2 banco de dados 
        Map<String, String> dados2 = new HashMap<>();
        
        dados1.put(1, "Eduardo");
        dados1.put(2, "Ana");
        dados1.put(3, "Julia");
        dados1.put(4, "João");
        
        System.out.println("======================================");
        
        dados2.put("eduzinho@gmail.com", "SenhaPartI1¨&&%**[CRIPTOGRAFIELD!!******]!!");
        dados2.put("anaMria@gmail.com", "SenhaPartI2¨&&%**[CRIPTOGRAFIELD!!*******]!!");
        dados2.put("juliamagre@hotmail.com", "SenhaPartI3¨&&%**[CRIPTOGRAFIELD!!********]!!");
		dados2.put("joaopereiradasilva@Outlook.com", "SenhaPartI4¨&&%**[CRIPTOGRAFIELD!!*********]!!");
        
        System.out.println("======================================");
        
        //Aqui é onde o usuario irá digitar seus dados 
        
        System.out.print("NOME: ");
        String nomes = sc.nextLine();
        
        System.out.print("ID: (ex: 1,2,3....)");
        int ids = sc.nextInt();
        sc.nextLine();
        
        System.out.print("EMAIL: (ex: meunome@gmail.com)");
        String endereco_email = sc.nextLine();
        
        System.out.print("SENHA: ");
        String pass = sc.nextLine(); // da raiva por que sem querer clico no insert sem perceber ... saco!
        
        System.out.println("======================================");
        
        AnaliseDeDados ADD = new AnaliseDeDados(nomes, ids, endereco_email, pass);
        
        
        if(nomes.equals("Eduardo")) { System.out.println(" CORRETO! "); }
        else if(nomes.equals("Ana")) { System.out.println(" CORRETO! "); }
        else if(nomes.equals("Julia")) { System.out.println(" CORRETO! "); }
        else if(nomes.equals("João")) { System.out.println(" CORRETO! "); }
        else {
        	System.out.println("NOME INCORRETO ! POR FAVOR, TENTE NOVAMENTE !");
        }
        
        if(ids == 1) { System.out.println(" CORRETO! "); }
        else if(ids == 2) { System.out.println(" CORRETO! "); }
        else if(ids == 3) { System.out.println(" CORRETO! "); }
        else if(ids == 4) { System.out.println(" CORRETO! "); }
        else {
        	System.out.println("ID INCORRETO ! POR FAVOR, TENTE NOVAMENTE !");
        }
        
        if(endereco_email.equals("eduzinho@gmail.com")) { System.out.println(" CORRETO! "); }
        else if(endereco_email.equals("anaMria@gmail.com")) { System.out.println(" CORRETO! "); }
        else if(endereco_email.equals("juliamagre@hotmail.com")) { System.out.println(" CORRETO! "); }
        else if(endereco_email.equals("joaopereiradasilva@Outlook.com")) { System.out.println(" CORRETO! "); }
        else {
        	System.out.println("EMAIL INCORRETO ! POR FAVOR, TENTE NOVAMENTE !");
        }
        
        if(pass.equals("SenhaPartI1¨&&%**[CRIPTOGRAFIELD!!******]!!")) { System.out.println(" CORRETO! "); }
        else if(pass.equals("SenhaPartI2¨&&%**[CRIPTOGRAFIELD!!*******]!!")) { System.out.println(" CORRETO! "); }
        else if(pass.equals("SenhaPartI3¨&&%**[CRIPTOGRAFIELD!!********]!!")) { System.out.println(" CORRETO! "); }
        else if(pass.equals("SenhaPartI4¨&&%**[CRIPTOGRAFIELD!!*********]!!")) { System.out.println(" CORRETO! "); }
        else {
        	System.out.println("SENHA INCORRETA ! POR FAVOR, TENTE NOVAMENTE !");
        }
        
        System.out.println("======================================");
        
        System.out.println("|===================================|");
        System.out.println("|          DADOS SALVOS!            |");
        System.out.println("|===================================|");
        
        System.out.println("======================================");
        
        System.out.print("ESQUECEU A SENHA? ");
        String s_n = sc.nextLine();
        
        System.out.println("|===================================|");
        System.out.println("|     CONFIRMAÇÃO DE NOVA SENHA     |");
        System.out.println("|===================================|");
        
        System.out.println("======================================");
        
        if(s_n.equals("sim")) {
        	System.out.print("SEU EMAIL: ");
            String novoEmail = sc.nextLine();
            if(novoEmail.equals("eduzinho@gmail.com")) {
            	System.out.print("DIGITE O TOKEN: ");
                String token1 = sc.nextLine();
                if(token1.equals("87678") || token1.equals("76286") || token1.equals("02754") || token1.equals("12345")) {
                	System.out.println("OK, ACESSO PERMITIDO !");
                    System.out.print("NOVA SENHA: ");
                    String novaSenha1 = sc.nextLine();
                    dados2.remove("SenhaPartI1¨&&%**[CRIPTOGRAFIELD!!******]!!");
                    dados2.put("eduzinho@gmail.com", novaSenha1);
                    System.out.println(" | DADOS REPRESENTADOS | TABELA A SEGUIR | ");
        			System.out.println(" | NOME: " + ADD.nome + " | ");
        			System.out.println(" | ID: " + ADD.id + " | ");
        			System.out.println(" | EMAIL: " + ADD.email + " | ");			
        			System.out.println("| SENHA: " + novaSenha1 + " | ");
                }
                else {
                	System.out.println("TOKEN INCORRETO! POR FAVOR, DIGITE NOVAMENTE !");
                }
            }
            
            else if(novoEmail.equals("anaMria@gmail.com")) {
            	System.out.print("DIGITE O TOKEN: ");
                String token2 = sc.nextLine();
                if(token2.equals("37567") || token2.equals("63237") || token2.equals("04873") || token2.equals("54321")) {
                	System.out.println("OK, ACESSO PERMITIDO !");
                    System.out.print("NOVA SENHA: ");
                    String novaSenha2 = sc.nextLine();
                    dados2.remove("SenhaPartI2¨&&%**[CRIPTOGRAFIELD!!*******]!!");
                    dados2.put("anaMria@gmail.com", novaSenha2);
                    System.out.println("| DADOS REPRESENTADOS | TABELA A SEGUIR | ");	
        			System.out.println(" | NOME: " + ADD.nome + " | ");
        			System.out.println(" | ID: " + ADD.id + " | ");
        			System.out.println(" | EMAIL: " + ADD.email + " | ");
        			System.out.println(" | SENHA: " + novaSenha2 + " | ");
                }
                else {
                	System.out.println("TOKEN INCORRETO! POR FAVOR, DIGITE NOVAMENTE !");
                }
                
           }     
           else if(novoEmail.equals("juliamagre@hotmail.com")) {
             	System.out.print("DIGITE O TOKEN: ");
             	String token3 = sc.nextLine();
             	if(token3.equals("82354") || token3.equals("48892") || token3.equals("61078") || token3.equals("04721")) {
                      System.out.println("OK, ACESSO PERMITIDO !");
                      System.out.print("NOVA SENHA: ");
                      String novaSenha3 = sc.nextLine();
                      dados2.remove("SenhaPartI3¨&&%**[CRIPTOGRAFIELD!!********]!!");
                      dados2.put("juliamagre@hotmail.com", novaSenha3);
                      System.out.println("| DADOS REPRESENTADOS | TABELA A SEGUIR | ");	
                      System.out.println(" | NOME: " + ADD.nome + " | ");
                      System.out.println(" | ID: " + ADD.id + " | ");
                      System.out.println(" | EMAIL: " + ADD.email + " | ");
                      System.out.println(" | SENHA: " + novaSenha3 + " | ");
                }      
                      
                else {
                	System.out.println("TOKEN INCORRETO! POR FAVOR, DIGITE NOVAMENTE !");
                }
             
          }      
          else if(novoEmail.equals("joaopereiradasilva@Outlook.com")) {
            	System.out.print("DIGITE O TOKEN: ");
                String token4 = sc.nextLine();
                if(token4.equals("02837") || token4.equals("15370") || token4.equals("23543") || token4.equals("03983")) {
                      System.out.println("OK, ACESSO PERMITIDO !");
                      System.out.print("NOVA SENHA: ");
                      String novaSenha4 = sc.nextLine();
                      dados2.remove("SenhaPartI4¨&&%**[CRIPTOGRAFIELD!!*********]!!");
                      dados2.put("joaopereiradasilva@Outlook.com", novaSenha4);
                      System.out.println("| DADOS REPRESENTADOS | TABELA A SEGUIR | ");	
                      System.out.println(" | NOME: " + ADD.nome + " | ");
                      System.out.println(" | ID: " + ADD.id + " | ");
                      System.out.println(" | EMAIL: " + ADD.email + " | ");
                      System.out.println(" | SENHA: " + novaSenha4 + " | ");
                }
                    
                else {
               		System.out.println("TOKEN INCORRETO! POR FAVOR, DIGITE NOVAMENTE !");
                }
          }      
          else {
          	System.out.println("EMAIL INCORRETO! POR FAVOR, DIGITE NOVAMENTE !");
          }   
        }
        
        else if(s_n.equals("não")) {
        	System.out.println("ERROR... | TRY ANGAIN ! ");
        }
        
        else {
          System.out.println(" TENTE NOVAMENTE ! ");
        }
    }
}