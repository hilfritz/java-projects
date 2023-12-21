package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Word
 * <li> <b>Repository Id</b> IDL:itransport/Word:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef unsigned short Word;
 * </pre>
 */
public final class WordHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static short read (final org.omg.CORBA.portable.InputStream _input) {
    short result;
    result = _input.read_ushort();
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final short _vis_value) {
    _output.write_ushort((short)_vis_value);
  }

  public static void insert (final org.omg.CORBA.Any any, final short _vis_value) {
    any.type(itransport.WordHelper.type());
    any.insert_ushort((short)_vis_value);
  }

  public static short extract (final org.omg.CORBA.Any any) {
    short _vis_value;
    _vis_value = any.extract_ushort();

    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort);
          _type = _orb().create_alias_tc(id(), "Word", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Word:1.0";
  }
}
