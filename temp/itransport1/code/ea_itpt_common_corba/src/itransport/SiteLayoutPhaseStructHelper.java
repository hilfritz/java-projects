package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutPhaseStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutPhaseStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutPhaseStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutPhaseStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteLayoutPhaseStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteLayoutPhaseStruct _result = new itransport.SiteLayoutPhaseStruct();
    _result.phaseName = _input.read_string();
    final int $length119 = _input.read_long();
    if($length119 != 0) {
    _result.sigGrpNos = new short[$length119];
    _input.read_ushort_array(_result.sigGrpNos, 0, $length119);
    }
    else {
    _result.sigGrpNos = itransport.WordSeqHelper.EMPTY_LIST;
    }
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteLayoutPhaseStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.phaseName);
    if(_vis_value.sigGrpNos == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.sigGrpNos.length);
    _output.write_ushort_array(_vis_value.sigGrpNos, 0, _vis_value.sigGrpNos.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteLayoutPhaseStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteLayoutPhaseStructHolder(_vis_value));
  }

  public static itransport.SiteLayoutPhaseStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteLayoutPhaseStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteLayoutPhaseStructHolder _vis_holder = new itransport.SiteLayoutPhaseStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteLayoutPhaseStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("phaseName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("sigGrpNos", _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort)), null);
          _type = _orb().create_struct_tc(id(), "SiteLayoutPhaseStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteLayoutPhaseStruct:1.0";
  }
}
