package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::GLIDEAlarmClose
 * <li> <b>Repository Id</b> IDL:UMH/GLIDEAlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef UMH.GenericAlarmClose GLIDEAlarmClose;
 * </pre>
 */
public final class GLIDEAlarmCloseHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.GenericAlarmClose read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.GenericAlarmClose result;
    result = UMH.GenericAlarmCloseHelper.read(_input);
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.GenericAlarmClose _vis_value) {
    UMH.GenericAlarmCloseHelper.write(_output, _vis_value);
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.GenericAlarmClose _vis_value) {
    any.type(UMH.GLIDEAlarmCloseHelper.type());
    any.insert_Streamable(new UMH.GenericAlarmCloseHolder(_vis_value));
  }

  public static UMH.GenericAlarmClose extract (final org.omg.CORBA.Any any) {
    UMH.GenericAlarmClose _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.GenericAlarmCloseHolder _vis_holder = new UMH.GenericAlarmCloseHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = UMH.GenericAlarmCloseHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = UMH.GenericAlarmCloseHelper.type();
          _type = _orb().create_alias_tc(id(), "GLIDEAlarmClose", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/GLIDEAlarmClose:1.0";
  }
}
