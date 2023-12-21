package itransport.oim.intf.umh;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: Utility class containing common database-related methods</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 */

public class UDBUtils {
    /**
     * Return the number of rows affected by a batch execution.
     * @param execRes int[] containing the execution result of a batch execution
     * @return
     */
    public static int execRes2AffectedRowCnt(int[] execRes) {
        int affectedRowCnt = 0;
        if ((execRes != null) && (execRes.length > 0)) {
            int execResCnt = execRes.length;
            for (int i=0; i<execResCnt; i++) {
                if (execRes[i] > 0) {
                    // operation completed successfully
                    affectedRowCnt += execRes[i];
                }
                else if (execRes[i] == -2) {
                    // operation completed successfully but affected row count cannot be determined
                    affectedRowCnt ++;
                }
            }
        }
        return affectedRowCnt;
    }
}