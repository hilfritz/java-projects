package itransport.oim.intf.ts.gui;

import itransport.oim.intf.ts.util.PropertiesTSIntf;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.UIManager;

import org.apache.log4j.Logger;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * user interface main function object <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20051010  TMY       use log4j's DailyRollingFileAppender for logging; remove date info from default log filename
 * 1.1        20051010  TMY       rollover existing default log file if TS Intf GUI is restarted on a day different from the last log day
 */

public class ITTSApp {
    private static Logger log = Logger.getLogger(ITTSApp.class);
    boolean packFrame = false;

    //Construct the application
    public ITTSApp() {
        GUIMainFrame frame = new GUIMainFrame();
        //Validate frames that have preset sizes
        //Pack frames that have useful preferred size info, e.g. from their layout
        if (packFrame) {
            frame.pack();
        }
        else {
            frame.validate();
        }
        //Center the window
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension frameSize = frame.getSize();
        if (frameSize.height > screenSize.height) {
            frameSize.height = screenSize.height;
        }
        if (frameSize.width > screenSize.width) {
            frameSize.width = screenSize.width;
        }
        frame.setLocation( (screenSize.width - frameSize.width) / 2,
                          (screenSize.height - frameSize.height) / 2);
        frame.setVisible(true);
    }

    //Main method
    public static void main(String[] args) {
        try {
            if (args == null || args.length != 1) {
                log.fatal("Invalid invocation parameters. Application will now exit.");
                System.exit(0);
            }
            PropertiesTSIntf.loadPropertiesByPath(args[0]);

            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            new ITTSApp();
        }
        catch (Exception e) {
            GUIUtil.getLogger().fatal("Application startup Error.", e);
            System.exit(0);
        }
    }
}