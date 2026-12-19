import ui.StudentForm;
import javax.swing.SwingUtilities;
public class Main {public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        StudentForm form = new StudentForm();
        form.setVisible(true);
    });
}
}
