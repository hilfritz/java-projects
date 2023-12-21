package itransport.oim.intf.umh;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * <p>Title: UMH Interface - UCmdExec</p>
 * <p>Description: Provide functionality for invocation of an external executable (command/script)</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.5.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050302  TMY       modified execCmd() for CmdExec to take in incident ID as an argument
 * 1.1        20050302  TMY       modified constructor for StreamPiper to take in incident ID & ULocator as arguments
 * 1.1        20050302  TMY       added logging for StreamPiper
 * 3.3        20050411  TMY       change severity level of IO exception in run() of UStreamPiper to WARN
 * 3.3        20050413  TMY       explicitly close error & output streams from process after process execution
 * 3.3        20050413  TMY       added stream piper description to log entries
 * 5.2        20050421  TMY       log exception stack trace to file
 * 5.2        20050421  TMY       log console output from stream piper to file
 * 5.5        20050513  TMY       suppress logging of InterruptedException when thread is notified
 * 5.5        20050516  TMY       change logging level for methods in UCmdExec to debug
 * 5.5        20050516  TMY       modify identifiers for error & output stream from "ERROR" & "OUTPUT" to "ERRORSTREAM" & "OUTPUTSTREAM" respectively
 * 5.5        20050516  TMY       add UStreamPiper.log() to display screen output & link it to ULogger (for centralising control of screen output)
 * 5.5.1      20050608  TMY       explicitly kill the subprocess in execCmd() if an exception is encountered
 * 5.5.1      20050608  TMY       ensure that the stdin, stdout, stderr streams for the subprocess are closed when an exception is encountered in execCmd()
 */

public class UCmdExec {

	private static ULogger _log = ULogger.getLogger(UCmdExec.class);
    private static ULocator _locator = null;

    // [20050516] TMY: modify identifiers for error & output stream from "ERROR" & "OUTPUT" to "ERRORSTREAM" & "OUTPUTSTREAM" respectively
    private static final String SPTYPE_ERROR  = "ERRORSTREAM";
    private static final String SPTYPE_OUTPUT = "OUTPUTSTREAM";

    public UCmdExec(ULocator locator) {
        _locator = locator;
    }

    // [20050513] TMY: suppress logging of InterruptedException when thread is notified
    // [20050516] TMY: change logging level for methods in UCmdExec to debug
    public static int execCmd(String id, String cmd) {
        _log.debug( "", id + " " + cmd, UConsts.ERRCODE_CMDEXEC_START);
        int res = UConsts.RES_FAILURE;

        // [20050413] TMY: use named variables to represent error & output streams
        Runtime rt = null;
        Process proc = null;
        InputStream errorStream = null;
        InputStream outputStream = null;

        try {
            rt = Runtime.getRuntime();
            proc = rt.exec(cmd);

            // [20050413] TMY: get error & output streams as named variables so that they can be explicitly closed when the process terminates
            errorStream = proc.getErrorStream();
            outputStream = proc.getInputStream();

            // Pipe error messages
            UStreamPiper errorStreamPiper = new UStreamPiper(_locator, id, errorStream, SPTYPE_ERROR);
            // Pipe output messages
            UStreamPiper outputStreamPiper = new UStreamPiper(_locator, id, outputStream, SPTYPE_OUTPUT);

            // Pipe error messages
//            UStreamPiper errorStreamPiper = new UStreamPiper(_locator, id, proc.getErrorStream(), SPTYPE_ERROR);

            // Pipe output messages
//            UStreamPiper outputStreamPiper = new UStreamPiper(_locator, id, proc.getInputStream(), SPTYPE_OUTPUT);

            errorStreamPiper.start();
            outputStreamPiper.start();

            res = proc.waitFor();
            _log.debug( "", id + " RET=" + Integer.toString(res) + " " + cmd, UConsts.ERRCODE_CMDEXEC_DONE);
        }
        catch (IOException ex) {
            _log.warn( ex.toString(), id + " " + cmd, UConsts.ERRCODE_CMDEXEC_FAIL);
            // [20050421] TMY: log exception stack trace to file
            _log.exception(ex);

            // [20050608] TMY: explicitly destroy the subprocess when an exception is encountered
            if (proc != null) {
                try {
                    proc.getErrorStream().close();
                }
                catch (IOException ex1) {
                    _log.exception(ex1);
                }
                try {
                    proc.getInputStream().close();
                }
                catch (IOException ex2) {
                    _log.exception(ex2);
                }
                try {
                    proc.getOutputStream().close();
                }
                catch (IOException ex3) {
                    _log.exception(ex3);
                }
                proc.destroy();
                proc = null;
            }
        }
        catch (InterruptedException ex) {
            //_log.warn( ex.toString(), id + " " + cmd, UConsts.ERRCODE_CMDEXEC_FAIL);
            // [20050421] TMY: log exception stack trace to file
            //_log.exception(ex);

            // [20050608] TMY: explicitly destroy the subprocess when an exception is encountered
            if (proc != null) {
                try {
                    proc.getErrorStream().close();
                }
                catch (IOException ex1) {
                    _log.exception(ex1);
                }
                try {
                    proc.getInputStream().close();
                }
                catch (IOException ex2) {
                    _log.exception(ex2);
                }
                try {
                    proc.getOutputStream().close();
                }
                catch (IOException ex3) {
                    _log.exception(ex3);
                }
                proc.destroy();
                proc = null;
            }
        }
        finally {
            //// [20050413] TMY: close error & output streams if they are open
//            try {
//                if (errorStream != null)
//                    errorStream.close();
//                if (outputStream != null)
//                    outputStream.close();
//            }
//            catch (IOException ex1) {
//                _log.warn( ex1.toString(), id + " " + cmd + " (Close streams)", UConsts.ERRCODE_CMDEXEC_FAIL);
//            }

            rt = null;
            proc = null;
            errorStream = null;
            outputStream = null;
        }

        return res;
    }
}


class UStreamPiper extends Thread {
	private ULogger _log = ULogger.getLogger(this.getClass());
    private ULocator _locator = null;
    private String id = "";
    private InputStream _inputStream = null;
    private String _desc = "";

    public UStreamPiper(ULocator locator, String id, InputStream inputStream, String desc) {
        _locator = locator;
        _inputStream = inputStream;
        _desc = desc;
    }

    // [20050413] TMY: added stream piper description to log entries
    // [20050516] TMY: use log() for centralising the control of screen output
    @Override
	public void run() {
        if (_locator != null)
            _log.debug( "", id + " " + _desc, UConsts.ERRCODE_STREAMPIPER_START);

        // [20050415] TMY: create inputstream reader & buffered reader outside try...catch
        InputStreamReader inputStreamReader = new InputStreamReader(_inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        try {
            String line = null;
            while ( (line = bufferedReader.readLine()) != null) {
                // TODO: do something with the line piped from the console
                _log.info(_desc + "\t" + line);
           }
            if (_locator != null)
                _log.debug( "", id + " " + _desc, UConsts.ERRCODE_STREAMPIPER_DONE);
        }
        catch (IOException ex) {
            // [20050411] TMY: change severity level of IO exception to WARN
            if (_locator != null) {
                _log.warn( ex.toString(), id + " " + _desc, UConsts.ERRCODE_STREAMPIPER_FAIL);
                // [20050421] TMY: log exception stack trace to file
                _log.exception(ex);
            }
        }
        finally {
            // [20050415] TMY: explicitly close the input stream, along with the stream & buffered reader
            try {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                if (_inputStream != null) {
                    _inputStream.close();
                }
            }
            catch (IOException ex1) {
                _log.warn( ex1.toString(), id + " Close " + _desc + " StreamPiper failure", UConsts.ERRCODE_STREAMPIPER_FAIL);
                // [20050421] TMY: log exception stack trace to file
                _log.exception(ex1);
            }

            bufferedReader = null;
            inputStreamReader = null;
            _inputStream = null;
        }
    }

}