package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::DissemUser
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/DissemUser:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DissemUser {
  ...
};
 * </pre>
 */
public final class DissemUserHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.sysaw.corba.DissemUser read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.sysaw.corba.DissemUser _result = new itransport.sysaw.corba.DissemUser();
    _result.name = _input.read_string();
    _result.password = _input.read_string();
    _result.ipAddress = _input.read_string();
    _result.portNumber = _input.read_long();
    _result.isActive = _input.read_boolean();
    _result.dataTypes = itransport.StringListHelper.read(_input);
    _result.staticFiles = itransport.StringListHelper.read(_input);
    _result.cameraIDs = itransport.StringListHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.sysaw.corba.DissemUser _vis_value) {
    _output.write_string((java.lang.String)_vis_value.name);
    _output.write_string((java.lang.String)_vis_value.password);
    _output.write_string((java.lang.String)_vis_value.ipAddress);
    _output.write_long((int)_vis_value.portNumber);
    _output.write_boolean((boolean)_vis_value.isActive);
    itransport.StringListHelper.write(_output, _vis_value.dataTypes);
    itransport.StringListHelper.write(_output, _vis_value.staticFiles);
    itransport.StringListHelper.write(_output, _vis_value.cameraIDs);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.sysaw.corba.DissemUser _vis_value) {
    any.insert_Streamable(new itransport.sysaw.corba.DissemUserHolder(_vis_value));
  }

  public static itransport.sysaw.corba.DissemUser extract (final org.omg.CORBA.Any any) {
    itransport.sysaw.corba.DissemUser _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.sysaw.corba.DissemUserHolder _vis_holder = new itransport.sysaw.corba.DissemUserHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.sysaw.corba.DissemUserHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[8];
          members[0] = new org.omg.CORBA.StructMember("name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("password", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("ipAddress", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("portNumber", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("isActive", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[5] = new org.omg.CORBA.StructMember("dataTypes", itransport.StringListHelper.type(), null);
          members[6] = new org.omg.CORBA.StructMember("staticFiles", itransport.StringListHelper.type(), null);
          members[7] = new org.omg.CORBA.StructMember("cameraIDs", itransport.StringListHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "DissemUser", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/sysaw/corba/DissemUser:1.0";
  }
}
