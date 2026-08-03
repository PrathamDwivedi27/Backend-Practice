import java.util.Random;

public class RandomAlphaNumericStrategy implements ShorteningStrategy {
    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int CODE_LENGTH = 6;
    private Random random = new Random();

    @Override
    public String generateCode(){
        StringBuilder code = new StringBuilder();
        for(int i=0;i<CODE_LENGTH;i++){
            int randomIndex=random.nextInt(CHARACTERS.length());
            code.append(CHARACTERS.charAt(randomIndex));
        }
        return code.toString();
    }
}
