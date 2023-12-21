package itransport.oim.intf.umh;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1
 */

public class ULinkStatusContainerEMAS extends ULinkStatusContainer {
    private static ULinkStatusContainerEMAS _instance = null;

    private ULinkStatusContainerEMAS() {
        this.eqptCode = UConfigs.getEqpStatusCodeEMASLink();
    }

    public static synchronized ULinkStatusContainerEMAS getInstance() {
        if (_instance == null)
            _instance = new ULinkStatusContainerEMAS();
        return _instance;
    }

//    public static void main(String[] args) {
//    }
}