public class Dog {
    //нельза называть собаку именем Валенок
    public static final String incorrectName = "Валенок";
    public static void checkName(String name) throws nameException{
        if(name.equals(incorrectName)){
            throw new nameException("Недопустимое имя");
        }
    }
}
