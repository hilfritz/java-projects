/**
 * 
 */
package system.properties;

/**
 * @author Harvy Torres
 *
 */
public class DatabaseProperties {

    /**
     * Retrieves the Oracle URL
     * @return Oracle URL
     */
    public static String getDbOracleUrlValue(){
        try{
            return GlobalVariable.APP_PROPS.getValue("OraCon");
        }catch(Exception e){
            e.printStackTrace();
            return "jdbc:oracle:thin:@10.66.1.190:1521:IFATDB";
        }
    }

    /**
     * Retrieves the MySQL URL
     * @return MySQL URL
     */
    public static String getDbMySqlUrlValue(){
        try{
            return GlobalVariable.APP_PROPS.getValue("MysqlCon");
        }catch(Exception e){
            e.printStackTrace();
            return "jdbc:mysql://10.66.1.190:3306/DissemDB";
        }
    }

    /**
     * Retrieves the Oracle User ID
     * @return Oracle User
     */
    public static String getDbOracleUserIdValue(){
        try{
            return GlobalVariable.APP_PROPS.getValue("OraId");
        }catch(Exception e){
            e.printStackTrace();
            return "simulator";
        }
    }

    /**
     * Retrieves the MySQL User ID
     * @return MySQL User
     */
    public static String getDbMySqlUserIdValue(){
        try{
            return GlobalVariable.APP_PROPS.getValue("MysqlId");
        }catch(Exception e){
            e.printStackTrace();
            return "itpt_sim";
        }
    }

    /**
     * Retrieves the Oracle User Password
     * @return Oracle User Password
     */
    public static String getDbOracleUserPwdValue(){
        try{
            return GlobalVariable.APP_PROPS.getValue("OraPwd");
        }catch(Exception e){
            e.printStackTrace();
            return "dbo";
        }
    }

    /**
     * Retrieves the MySQL User Password
     * @return MySQL User Password
     */
    public static String getDbMySqlUserPwdValue(){
        try{
            return GlobalVariable.APP_PROPS.getValue("MysqlPwd");
        }catch(Exception e){
            e.printStackTrace();
            return "itpt_sim";
        }
    }

}
