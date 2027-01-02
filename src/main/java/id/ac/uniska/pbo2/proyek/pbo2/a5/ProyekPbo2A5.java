package id.ac.uniska.pbo2.proyek.pbo2.a5;
import com.formdev.flatlaf.FlatLightLaf; import javax.swing.*; import id.ac.uniska.pbo2.proyek.pbo2.a5.view.DialogLogin;
public class ProyekPbo2A5 { public static void main(String[] args) { FlatLightLaf.setup(); UIManager.put("Button.arc", 12); UIManager.put("Component.arc", 10); UIManager.put("TextComponent.arc", 8); SwingUtilities.invokeLater(() -> new DialogLogin(null,true).setVisible(true)); } }
