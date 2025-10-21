package FinalTask;

public class EncryptDecorator extends MessageDecorator {
    public EncryptDecorator(Message message) {
        super(message);
    }

    @Override
    public String getContent() {
        String originalContent = super.getContent();
        String encryptedContent = new StringBuilder(originalContent).reverse().toString();
        return encryptedContent;
    }
}