package FinalTask;

public class Main {
    public static void main(String[] args) {
        Message message = new TextMessage("  Це повідомдення          для тесту.  ");
        System.out.println("Повідомлення:\n'" + message.getContent() + "'\n");

        message = new CompressDecorator(message);
        System.out.println("Стиснення:\n'" + message.getContent() + "'\n");

        message = new EncryptDecorator(message);
        System.out.println("Шифрування(наоборот):\n'" + message.getContent() + "'\n");

        message = new TimestampDecorator(message);
        System.out.println("Дата та час:\n'" + message.getContent() + "'\n");

        message = new AuthorDecorator(message, "Семенюк Владислав Леонідович");
        System.out.println("Автор:\n'" + message.getContent() + "'\n");

    }
}