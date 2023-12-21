package itransport.oim.intf.umh.corba;


/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::DupAlarmWOList
 * <li> <b>Repository Id</b> IDL:UMH/DupAlarmWOList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DupAlarmWOList {
  ...
};
 * </pre>
 */
public final class DupAlarmWOListHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.oim.intf.umh.corba.DupAlarmWOList read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.oim.intf.umh.corba.DupAlarmWOList _result = new itransport.oim.intf.umh.corba.DupAlarmWOList();
    _result.AlarmObj = itransport.oim.intf.umh.corba.GenericAlarmOpenHelper.read(_input);
    _result.WOIDs = itransport.oim.intf.umh.corba.Seq_StringHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.oim.intf.umh.corba.DupAlarmWOList _vis_value) {
    if (_vis_value.AlarmObj == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.oim.intf.umh.corba.GenericAlarmOpenHelper.write(_output, _vis_value.AlarmObj);
    itransport.oim.intf.umh.corba.Seq_StringHelper.write(_output, _vis_value.WOIDs);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.oim.intf.umh.corba.DupAlarmWOList _vis_value) {
    any.insert_Streamable(new itransport.oim.intf.umh.corba.DupAlarmWOListHolder(_vis_value));
  }

  public static itransport.oim.intf.umh.corba.DupAlarmWOList extract (final org.omg.CORBA.Any any) {
    itransport.oim.intf.umh.corba.DupAlarmWOList _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.oim.intf.umh.corba.DupAlarmWOListHolder _vis_holder = new itransport.oim.intf.umh.corba.DupAlarmWOListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.oim.intf.umh.corba.DupAlarmWOListHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("AlarmObj", itransport.oim.intf.umh.corba.dupListOrgAlarmHelper.type(), null);
          members[1] = new org.omg.CORBA.StructMember("WOIDs", itransport.oim.intf.umh.corba.Seq_StringHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "DupAlarmWOList", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/DupAlarmWOList:1.0";
  }
}
