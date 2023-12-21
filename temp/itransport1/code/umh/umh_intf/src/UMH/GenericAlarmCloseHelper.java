package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::GenericAlarmClose
 * <li> <b>Repository Id</b> IDL:UMH/GenericAlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GenericAlarmClose {
  ...
};
 * </pre>
 */
public final class GenericAlarmCloseHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.GenericAlarmClose read (final org.omg.CORBA.portable.InputStream _input) {
    final UMH.GenericAlarmClose _result = new UMH.GenericAlarmClose();
    _result.WOIDs = UMH.Seq_StringHelper.read(_input);
    _result.AlarmCloseTime = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.GenericAlarmClose _vis_value) {
    UMH.Seq_StringHelper.write(_output, _vis_value.WOIDs);
    _output.write_longlong((long)_vis_value.AlarmCloseTime);
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.GenericAlarmClose _vis_value) {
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
          if (_initializing) {
            return _orb().create_recursive_tc(id());
          }
          _initializing = true;
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[2];
          members[0] = new org.omg.CORBA.StructMember("WOIDs", UMH.Seq_StringHelper.type(), null);
          members[1] = new org.omg.CORBA.StructMember("AlarmCloseTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "GenericAlarmClose", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/GenericAlarmClose:1.0";
  }
}
