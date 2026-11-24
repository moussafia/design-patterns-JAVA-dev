package ma.enset;

public class Main {
    public static void main(String[] args) {

        Folder root = new Folder("/");
        root.addChild(new File("Main.java"));
        Folder entities = (Folder) root.addChild(new Folder("entities"));
        entities.addChild(new File("User.java"));
        Folder dao = (Folder) root.addChild(new Folder("dao"));
        dao.addChild(new File("UserDao.java"));
        root.print();
    }
}