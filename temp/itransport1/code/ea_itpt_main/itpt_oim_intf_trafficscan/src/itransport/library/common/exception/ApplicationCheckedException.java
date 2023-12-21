package itransport.library.common.exception;

import java.io.PrintStream;
import java.io.PrintWriter;

/**
 * <p>Title: </p>
 * <p>Description:</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * abstract checked exception <p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public abstract class ApplicationCheckedException extends Exception{
  private Throwable rootCause    =   null;

  /**
   * Construct a
   * <code>ApplicationCheckedException</code> with the
   * specified detail message.
   *
   * @param message String the detail message
   */
  public ApplicationCheckedException(String message){
    this(message, null);
  }

  /**
   * Construct a <code>ApplicationCheckedException</code> with the specified
   * detail message and the root cause
   *
   * @param message String the detail message
   * @param cause Throwable the root cause
   * */
  public ApplicationCheckedException (String message, Throwable cause){
    super(message);
    this.rootCause  = cause;
  }

  /**
   * get the Exception root cause
   * @return Throwable
   * */
  public Throwable getRootCause () {
    return rootCause;
  }

  /**
   * set the Exception root cause
   *
   * @param rootCause Throwable
   * */
  public void setRootCause (Throwable rootCause) {
    this.rootCause = rootCause;
  }

  /**
   * Return the detail message, including the message from the nested exception
   * if there is one.
   */
  public void printStackTrace () {
    printStackTrace(System.err);
  }

  /**
   * Print the composite message and the embedded stack trace to the specified stream.
   * @param ps PrintStream the print stream
   */
  public void printStackTrace(PrintStream ps) {
    super.printStackTrace(ps);

    if (this.rootCause != null){
      ps.println("::Caused by");
      this.rootCause.printStackTrace(ps);
    }
  }

  /**
   * Print the composite message and the embedded stack trace to the specified writer.
   * @param pw PrintWriter the print writer
   */
  public void printStackTrace(PrintWriter pw) {
    super.printStackTrace(pw);

    if (this.rootCause!=null){
      pw.println("::Caused by");
      this.rootCause.printStackTrace(pw);
    }
  }

  /**
   * Returns the error message string of this throwable object
   * @return String
   * */
  public String getMessage(){
    String result = super.getMessage();

    if(this.rootCause != null)
      result += "{" + rootCause.getMessage() + "}";

    return result;
  }
}
