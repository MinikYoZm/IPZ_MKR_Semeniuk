package FinalTask;

public class AuthorDecorator extends MessageDecorator {
    private String authorName;

    public AuthorDecorator(Message message, String authorName) {
        super(message);
        this.authorName = authorName;
    }

    @Override
    public String getContent() {
        String originalContent = super.getContent();
        return originalContent + " [AUTHOR: " + this.authorName + "]";
    }
}