import java.io.FileWriter;

public class person {

    public static void main(String[] args) {

        try {

            FileWriter fw = new FileWriter("output.txt",true);
            fw.append("hyy");
            fw.write("Hello world");
            fw.close();
            System.out.println("success");
        } catch (Exception e) {
            System.out.println("somee..hapen");
        }
    }
}
