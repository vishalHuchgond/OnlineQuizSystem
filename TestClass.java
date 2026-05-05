public class TestClass {
    public static void main(String[] args) {
        try {
            Class.forName("Gui.AdminDashboardFrame");
            System.out.println("Found Gui.AdminDashboardFrame");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
