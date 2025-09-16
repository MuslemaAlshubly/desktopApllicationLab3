package qa.udst;
import com.google.common.base.Joiner;

public class WelcomeECommerce {
        public static void main(String[] args){
            String result = Joiner.on(" ").join("Welcome", "to" ,"the", "E-Commerce", "System!");
            System.out.println(result); 
        }
    
}