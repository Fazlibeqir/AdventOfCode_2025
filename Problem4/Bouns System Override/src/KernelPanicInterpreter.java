import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class KernelPanicInterpreter{
    public static void main() {
        String fileName = "user_input.txt";
        try(BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine().trim();

            ParserContext context = new ParserContext(line);
            Expression expression = context.parse();

            System.out.println(expression.interpret());
        }catch (IOException e){
            System.err.println("File error: " + e.getMessage());
        }
    }
}