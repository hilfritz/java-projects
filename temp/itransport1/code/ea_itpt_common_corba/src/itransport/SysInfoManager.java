package itransport;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.StringTokenizer;

/**
 * This class is to execute AIX command and process the outputs to get AIX
 * system information for SYSAW's use.
 * Only tested under AIX.
 * Date Jun 21, 2010
 */
public class SysInfoManager{

    private static final short minUpdateInterval = 3;
    //to convert system momery size from segment into KB
    private static final int segmentToKB = 4;
    private short interval;//in second, default value 3 is recommanded
    private float cpuRatio; //average cpu usage ratio
    private long physicalMemoryTotal = -1;
    private long physicalMemoryInUse = -1;
    private long virtualMemoryTotal = -1;
    private long virtualMemoryInUse = -1;
    private long localDiskTotal = -1;
    private long localDiskInUse = -1;
    private long sanDiskTotal = -1;
    private long sanDiskInUse = -1;
    private String hostName;
    private String hostIp;
    private String cmd = "";//for AIX command
    private String s = "";//for output
    private String[] cpuRateList = null;
    private StringTokenizer st = null;
    private InputStreamReader isReader = null;
    private BufferedReader stdInput = null;
    private BufferedReader stdErr = null;
    private Process p = null; //system process

    private SysInfo sysState = new SysInfo();

    public SysInfoManager(short interval){
        setInterval(interval);
    }

    /**
     * @param interval the time interval within which system information
     * is collected. Minimum value is set to 3. To change this threshold
     * value, modify the value of minUpdateInterval in this class
     */
    public void setInterval(short interval) {
        if (interval >= minUpdateInterval) {
            this.interval = interval;
        } else {
            this.interval = SysInfoManager.minUpdateInterval;
        }
    }

    public short getInterval(){
        return this.interval;
    }

    /**
     * @return return the object of SysInfoState
     */
    public SysInfo getSysInfoState(){
		updateSysInfoState();
        return sysState;
    }

    private void  updateSysInfoState() {
        String osName = System.getProperty("os.name");
        //System.out.println(osName);
        if (osName.toLowerCase().startsWith("windows")) {
            //to be extended to windows server
        } else if (osName.toLowerCase().startsWith("aix")) {
            updateSysCPUStatusForAIX();
            updateSysMemoryStatusForAIX();
            updateSysNameAndIpForAIX();
            updateLocalDiskForAIX();
            updateSanDiskForAIX();
        }
        sysState.serverName = hostName;
        sysState.serverIP = hostIp;
        sysState.cpuUsage = cpuRatio;
        sysState.physicalMemoryTotal = physicalMemoryTotal;
        sysState.physicalMemoryInUse = physicalMemoryInUse;
        sysState.virtualMemoryTotal = virtualMemoryTotal;
        sysState.virtualMemoryInUse = virtualMemoryInUse;
        sysState.localDiskSpaceTotal = localDiskTotal;
        sysState.localDiskSpaceInUse = localDiskInUse;
        sysState.sanDiskSpaceTotal = sanDiskTotal;
        sysState.sanDiskSpaceInUse = sanDiskInUse;
        sysState.applicationStatus = true;
    }

    private void updateSysNameAndIpForAIX() {
        try {
            InetAddress addr = InetAddress.getLocalHost();
            hostIp = addr.getHostAddress();
            hostName = addr.getHostName();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
    }

    private void updateLocalDiskForAIX() {
        //cmd = "df -kP | grep hd";
        cmd = "df -kP";
        try {
            p = Runtime.getRuntime().exec(cmd);
            int i = p.waitFor();
            isReader = new InputStreamReader(p.getInputStream());
            if (i == 0) {
                stdInput = new BufferedReader(isReader);
                localDiskTotal = 0;
                localDiskInUse = 0;
                stdInput.readLine();//skip the 1st line
                while ((s = stdInput.readLine()) != null) {
                    st = new StringTokenizer(s);
                    if(st.nextToken().indexOf("hd")>0){
                        localDiskTotal = localDiskTotal + convertStringToLong(st.nextToken());
                        localDiskInUse = localDiskInUse + convertStringToLong(st.nextToken());
                    }
                }
                stdInput.close();
            } else {
                System.out.println("Fatal error while invoking " + cmd + ". Process exit value:" + i);
            }
            isReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateSanDiskForAIX(){
        //TODO
        sanDiskTotal = -1;
        sanDiskInUse = -1;
    }

    /**
     * This method is to execute AIX command to get real time system memory 
     * status including physical and virtual memory usage status
     */
    private void updateSysMemoryStatusForAIX() {
        cmd = "svmon -G";
        try {
            p = Runtime.getRuntime().exec(cmd);
            int i = p.waitFor();
            isReader = new InputStreamReader(p.getInputStream());
            if (i == 0) {
                stdInput = new BufferedReader(isReader);
                while ((s = stdInput.readLine()) != null) {
                    if (s.startsWith("memory")) {
                        st = new StringTokenizer(s);
                        st.nextToken();
                        this.setRAMMemoryStatus(st.nextToken(), st.nextToken());
                    } else if (s.startsWith("pg space")) {
                        st = new StringTokenizer(s);
                        st.nextToken();
                        st.nextToken();
                        this.setVirtualMemoryStatus(st.nextToken(), st.nextToken());
                    }
                }
                stdInput.close();
            } else {
                stdErr = new BufferedReader(isReader);
                while ((s = stdErr.readLine()) != null) {
                    System.err.println(s);
                }
                stdErr.close();
            }
            isReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * This method is to execute AIX command to get avaerage cpu usage in
     * interval seconds
     */
    private void updateSysCPUStatusForAIX() {
        cpuRateList = new String[this.interval];
        cmd = "lparstat 1 " + this.interval;
        try {
            p = Runtime.getRuntime().exec(cmd);
            int i = p.waitFor();
            isReader = new InputStreamReader(p.getInputStream());
            if (i == 0) {
                stdInput = new BufferedReader(isReader);
                //skip the first 5 lines
                for (int j = 0; j < 5; j++) {
                    stdInput.readLine();
                }
                //read the cpu usage rate within interval seconds
                for (int k = 0; k < this.interval; k++) {
                    s = stdInput.readLine();
                    st = new StringTokenizer(s);
                    st.nextToken();//cpu usage for user, skip
                    st.nextToken();//cpu usage for kernel, skip
                    st.nextToken();//cpu usage for input and output, skip
                    //cpu usage for overal, add into list
                    cpuRateList[k] = st.nextToken();
                }
                stdInput.close();
                setCPUUsageStatus(cpuRateList);
            } else {
                stdErr = new BufferedReader(isReader);
                while ((s = stdErr.readLine()) != null) {
                    System.err.println(s);
                }
                stdErr.close();
            }
            isReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            cpuRateList = null;
        }
    }

    private void setRAMMemoryStatus(String ramSize, String usedRamSize) {
        this.physicalMemoryTotal = Long.parseLong(ramSize) * segmentToKB;
        this.physicalMemoryInUse = Long.parseLong(usedRamSize) * segmentToKB;
    }

    private void setVirtualMemoryStatus(String pagingSize, String usedPagingSize) {
        this.virtualMemoryTotal = Long.parseLong(pagingSize) * segmentToKB;
        this.virtualMemoryInUse = Long.parseLong(usedPagingSize) * segmentToKB;
    }

    private void setCPUUsageStatus(String[] cpuRatios) {
        float rawCPURatio = 0;
        for (int i = 0; i < this.interval; i++) {
            rawCPURatio = rawCPURatio + Float.parseFloat(cpuRatios[i]);
        }
        //get the average cpu usage
        this.cpuRatio = 100 - rawCPURatio / this.interval;
    }

    private long convertStringToLong(final String str){
        long result = -1;
        try{
            result = Long.parseLong(str);
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            return result;
        }
    }
}
