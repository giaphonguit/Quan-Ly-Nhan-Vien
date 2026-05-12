import view.EmployeeView;
import view.EmployeeView_test;

public class Main {

    public static void main(String[] args) {

        javax.swing.SwingUtilities.invokeLater(() -> {
            new EmployeeView_test().setVisible(true);
        });


    }
}
