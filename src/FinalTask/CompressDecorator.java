package FinalTask;

public class CompressDecorator extends MessageDecorator {
    public CompressDecorator(Message message) {
        super(message);
    }

    @Override
    public String getContent() {
        String originalContent = super.getContent();
        return originalContent.trim().replaceAll("\\s+", " ");
    }
}
