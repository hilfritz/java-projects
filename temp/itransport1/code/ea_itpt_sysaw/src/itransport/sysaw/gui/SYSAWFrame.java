package itransport.sysaw.gui;

import itransport.sysaw.utils.SYSAWPpty;
import javax.swing.ImageIcon;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * <p>Title: SYSAW - SYSAWFrame</p>
 * <p>Description: This class extends JAVA InternalFrame and initialize the 
 * common settings for internal frames in SYSAW.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100902  HG     Initial creation
 */
public class SYSAWFrame extends JInternalFrame {

    private static ImageIcon icon = null;

    static {
        try {
            if (SYSAWPpty.sysawIconFile != null && !SYSAWPpty.sysawIconFile.isEmpty()) {
                icon = new ImageIcon(SYSAWPpty.sysawIconFile);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public SYSAWFrame() {
        initIcon();
        initSetting();
    }

    public void showWindow(){
        setVisible(true);
    }

    private void initIcon() {
        try {
            if (icon != null) {
                setFrameIcon(icon);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initSetting() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        SYSAWGUI.desktop.add(this, javax.swing.JLayeredPane.DEFAULT_LAYER);
        setIconifiable(true);
    }

    public int showComfirmationDialog(SYSAWFrame c, String msg){
        return JOptionPane.showConfirmDialog(c, msg, "Warning", JOptionPane.YES_NO_OPTION);
    }

    public void showInfoWindow(SYSAWFrame c,String msg){
        JOptionPane.showInternalMessageDialog(c, msg, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    public void showErrWindow(SYSAWFrame c,String msg){
        JOptionPane.showInternalMessageDialog(c, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public String showInputWindow(SYSAWFrame c,String msg) {
        return JOptionPane.showInputDialog(c, msg);
    }

    public static boolean inputIsEmpty(JTextField input) {
        boolean isEmpty = false;
        if (input.getText().trim().equals("") || input.getText() == null) {
            isEmpty = true;
        }
        return isEmpty;
    }

    public static boolean inputIsEmpty(JPasswordField input) {
        boolean isEmpty = false;
        String pwdStr = new String(input.getPassword());
        if (pwdStr == null || pwdStr.trim().equals("")) {
            isEmpty = true;
        }
        return isEmpty;
    }

    public static boolean inputContainsEmptyChar(JTextField input){
        boolean isInvalid = false;
        if(!inputIsEmpty(input)){
            if(input.getText().indexOf(" ")>0) isInvalid = true;
        }
        return isInvalid;
    }
}
