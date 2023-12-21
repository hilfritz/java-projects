package umh.logging;

import java.io.OutputStream;
import java.io.PrintStream;

import org.apache.commons.logging.Log;

/**
 * Extends the capability of print stream
 * @author suharman.djaja
 *
 */
public class LogToPrintStream extends PrintStream
{
	private final Log logger;

    public LogToPrintStream(OutputStream outputstream, Log logger)
    {
        super(outputstream, true);

        this.logger = logger;
    }

    public void println()
    {
        super.println();
        flush();
    }

    public void println(String s)
    {
        super.println(s);
        logger.info(s);

        flush();
    }

    public void println(Object obj)
    {
        super.println(obj);
        logger.info(obj);

        flush();
    }
    
    public void flush()
    { 
        synchronized(this) 
        { 
            super.flush(); 
        } 
    } 

}