package itransport.sysaw.useracct;

/**
 * <p>Title: SYSAW - SYSAW_FUNCTION</p>
 * <p>Description: This class stores SYSAW function information.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100901  HG     Initial creation
 */
public class FuncInfoEntity {

    private int funcID;
    private String funcName;
    private String funcDes;

    public FuncInfoEntity(int id, String name, String des){
        funcID = id;
        funcName = name;
        funcDes = des;
    }

    public int getFuncID() {
        return funcID;
    }

    public String getFuncName() {
        return funcName;
    }

    public String getFuncDes() {
        return funcDes;
    }

}
