package itransport.oim.intf.umh;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1
 */

public class ULinkStatusContainerGLIDE extends ULinkStatusContainer {
    private static ULinkStatusContainerGLIDE _instance = null;

    private ULinkStatusContainerGLIDE() {
        this.eqptCode = UConfigs.getEqpStatusCodeGLIDELink();
    }

    public static synchronized ULinkStatusContainerGLIDE getInstance() {
        if (_instance == null)
            _instance = new ULinkStatusContainerGLIDE();
        return _instance;
    }

//    public static void main(String[] args) {
//    }
}