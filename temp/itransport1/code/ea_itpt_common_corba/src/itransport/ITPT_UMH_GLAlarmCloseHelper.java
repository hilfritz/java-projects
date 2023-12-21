package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ITPT_UMH_GLAlarmClose
 * <li> <b>Repository Id</b> IDL:itransport/ITPT_UMH_GLAlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ITPT_UMH_GLAlarmClose {
  ...
};
 * </pre>
 */
public final class ITPT_UMH_GLAlarmCloseHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ITPT_UMH_GLAlarmClose read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ITPT_UMH_GLAlarmClose _result = new itransport.ITPT_UMH_GLAlarmClose();
    _result.Work_Order_ID = itransport.String_ArrayHelper.read(_input);
    _result.Alarm_Cose_Time = _input.read_longlong();
    _result.unique_id = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ITPT_UMH_GLAlarmClose _vis_value) {
    itransport.String_ArrayHelper.write(_output, _vis_value.Work_Order_ID);
    _output.write_longlong((long)_vis_value.Alarm_Cose_Time);
    _output.write_long((int)_vis_value.unique_id);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ITPT_UMH_GLAlarmClose _vis_value) {
    any.insert_Streamable(new itransport.ITPT_UMH_GLAlarmCloseHolder(_vis_value));
  }

  public static itransport.ITPT_UMH_GLAlarmClose extract (final org.omg.CORBA.Any any) {
    itransport.ITPT_UMH_GLAlarmClose _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ITPT_UMH_GLAlarmCloseHolder _vis_holder = new itransport.ITPT_UMH_GLAlarmCloseHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ITPT_UMH_GLAlarmCloseHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[3];
          members[0] = new org.omg.CORBA.StructMember("Work_Order_ID", itransport.String_ArrayHelper.type(), null);
          members[1] = new org.omg.CORBA.StructMember("Alarm_Cose_Time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("unique_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "ITPT_UMH_GLAlarmClose", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ITPT_UMH_GLAlarmClose:1.0";
  }
}
