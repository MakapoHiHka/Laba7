//исключение для неправильного имени
public class nameException extends RuntimeException {
    public nameException(String message) {
        super(message); // Передаем сообщение родительскому конструктору
    }
}