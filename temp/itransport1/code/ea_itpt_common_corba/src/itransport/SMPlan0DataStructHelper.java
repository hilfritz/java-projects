package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMPlan0DataStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMPlan0DataStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMPlan0DataStruct {
  ...
};
 * </pre>
 */
public final class SMPlan0DataStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SMPlan0DataStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SMPlan0DataStruct _result = new itransport.SMPlan0DataStruct();
    final int $length122 = _input.read_long();
    if($length122 != 0) {
    _result.phaseTimes = new byte[$length122];
    _input.read_octet_array(_result.phaseTimes, 0, $length122);
    }
    else {
    _result.phaseTimes = itransport.octetSeqHelper.EMPTY_LIST;
    }
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SMPlan0DataStruct _vis_value) {
    if(_vis_value.phaseTimes == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.phaseTimes.length);
    _output.write_octet_array(_vis_value.phaseTimes, 0, _vis_value.phaseTimes.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SMPlan0DataStruct _vis_value) {
    any.insert_Streamable(new itransport.SMPlan0DataStructHolder(_vis_value));
  }

  public static itransport.SMPlan0DataStruct extract (final org.omg.CORBA.Any any) {
    itransport.SMPlan0DataStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SMPlan0DataStructHolder _vis_holder = new itransport.SMPlan0DataStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SMPlan0DataStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[1];
          members[0] = new org.omg.CORBA.StructMember("phaseTimes", _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet)), null);
          _type = _orb().create_struct_tc(id(), "SMPlan0DataStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SMPlan0DataStruct:1.0";
  }
}
