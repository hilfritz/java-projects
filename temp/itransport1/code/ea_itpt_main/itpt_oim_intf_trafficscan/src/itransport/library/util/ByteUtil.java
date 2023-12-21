package itransport.library.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class ByteUtil {

  private ByteUtil(){}

  /**
   * Only objects that implement the java.io.Serializable interface
   * can be written into streams. Convert Serializable Object to byte[]
   *
   * @param obj Object
   * @return byte[]
   * @throws IOException
   * */
  public static byte[] toBytes(Object obj) throws IOException {
    byte[] result = null;

    if (obj != null) {
      ByteArrayOutputStream bout = new ByteArrayOutputStream();
      ObjectOutputStream oout = new ObjectOutputStream(bout);
      oout.writeObject(obj);
      oout.flush();

      result = bout.toByteArray();

      oout.close();
      bout.close();
    }

    return result;
  }

  /**
   * Convert byte[] to Object
   *
   * @param m_byte byte[]
   * @return Object
   * @throws IOException
   * @throws ClassNotFoundException
   * */
  public static Object toObject(byte[] m_byte)
      throws IOException, ClassNotFoundException {

    Object obj = null;
    if (m_byte != null) {
      ByteArrayInputStream bin = new ByteArrayInputStream(m_byte);

      ObjectInputStream ois = new ObjectInputStream(bin);
      obj = ois.readObject();

      ois.close();
      bin.close();
    }
    return obj;
  }
}