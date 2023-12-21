package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::dupListOrgAlarm
 * <li> <b>Repository Id</b> IDL:UMH/dupListOrgAlarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef UMH.GenericAlarmOpen dupListOrgAlarm;
 * </pre>
 */
public final class dupListOrgAlarmHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.GenericAlarmOpen read (final org.omg.CORBA.portable.InputStream _input) {
    UMH.GenericAlarmOpen result;
    result = UMH.GenericAlarmOpenHelper.read(_input);
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.GenericAlarmOpen _vis_value) {
    UMH.GenericAlarmOpenHelper.write(_output, _vis_value);
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.GenericAlarmOpen _vis_value) {
    any.type(UMH.dupListOrgAlarmHelper.type());
    any.insert_Streamable(new UMH.GenericAlarmOpenHolder(_vis_value));
  }

  public static UMH.GenericAlarmOpen extract (final org.omg.CORBA.Any any) {
    UMH.GenericAlarmOpen _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.GenericAlarmOpenHolder _vis_holder = new UMH.GenericAlarmOpenHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = UMH.GenericAlarmOpenHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = UMH.GenericAlarmOpenHelper.type();
          _type = _orb().create_alias_tc(id(), "dupListOrgAlarm", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/dupListOrgAlarm:1.0";
  }
}
