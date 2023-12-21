package itransport.oim.intf.umh;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

/**
 * <p>Title: UMH Interface - UCodeMapper</p>
 * <p>Description: Class for mapping message codes to the message description</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.2
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 5.2        20050421  TMY       Added logging of exception stack trace
 */

public class UCodeMapper {
    private static Properties _props = null;
    private static ULogger _log = ULogger.getLogger(UCodeMapper.class);

    public UCodeMapper() {
    }

    private static String getFilename() {
        return (UConfigs.getMsgDescFilePath() + UConfigs.getMsgDescFilePrefix() + UConfigs.getLocaleCountry() + "_" +
                UConfigs.getLocaleLanguage() + UConfigs.getMsgDescFileExt());
    }

    public static void init() throws FileNotFoundException, IOException  {
    	_props=null;
    	getProps();
    }
     private static synchronized Properties getProps() throws IOException, FileNotFoundException {
        if (_props == null) {
            _props = new Properties();
            try {
                loadProperties(getFilename());
            }
            catch (FileNotFoundException ex) {
                throw ex;
            }
            catch (IOException ex) {
                throw ex;
            }
        }
        return _props;
    }

    private static synchronized void loadProperties(String filename) throws FileNotFoundException, IOException {
        FileInputStream in = null;
        try {
            in = new FileInputStream(filename);
            getProps().load(in);
        } finally {
            if (in != null)
                in.close();
        }
    }

    public synchronized String getMsgDesc(int code) {
        String desc = "";
        try {
            desc = getProps().getProperty(Integer.toString(code), "");
        }
        catch (IOException ex) {
            // [20050421] TMY: log exception stack trace to file
            _log.exception(ex);
        }
        return desc;
    }
}