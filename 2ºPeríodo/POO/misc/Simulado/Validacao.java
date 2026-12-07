import java.util.ArrayList;

public class Validacao{
    public static boolean validaSenha(String senhaUser,ArrayList<String> senhas){
        for(String senha : senhas ){
            if(senhaUser.equals(senha)){
                return true;
            }
        }
        return false;
    }   
}
