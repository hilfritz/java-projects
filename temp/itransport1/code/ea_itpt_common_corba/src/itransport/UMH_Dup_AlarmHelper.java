package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_Dup_Alarm
 * <li> <b>Repository Id</b> IDL:itransport/UMH_Dup_Alarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_Dup_Alarm {
  ...
};
 * </pre>
 */
public final class UMH_Dup_AlarmHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_Dup_Alarm read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.UMH_Dup_Alarm _result = new itransport.UMH_Dup_Alarm();
    _result.alarm = itransport.ITPT_UMH_ITSAlarmOpenHelper.read(_input);
    _result.wo_list = itransport.String_ArrayHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_Dup_Alarm _vis_value) {
    if (_vis_value.alarm == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.ITPT_UMH_ITSAlarmOpenHelper.write(_output, _vis_value.alarm);
    itransport.String_ArrayHelper.write(_output, _vis_value.wo_list);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_Dup_Alarm _vis_value) {
    any.insert_Streamable(new itransport.UMH_Dup_AlarmHolder(_vis_value));
  }

  public static itransport.UMH_Dup_Alarm extract (final org.omg.CORBA.Any any) {
    itransport.UMH_Dup_Alarm _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_Dup_AlarmHolder _vis_holder = new itransport.UMH_Dup_AlarmHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.UMH_Dup_AlarmHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("alarm", itransport.ITPT_UMH_ITSAlarmOpenHelper.type(), null);
          members[1] = new org.omg.CORBA.StructMember("wo_list", itransport.String_ArrayHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "UMH_Dup_Alarm", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_Dup_Alarm:1.0";
  }
}
