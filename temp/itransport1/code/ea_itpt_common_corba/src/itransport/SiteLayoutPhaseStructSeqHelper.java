package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutPhaseStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutPhaseStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteLayoutPhaseStruct&gt SiteLayoutPhaseStructSeq;
 * </pre>
 */
public final class SiteLayoutPhaseStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteLayoutPhaseStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SiteLayoutPhaseStruct[] result;
    final int $length122 = _input.read_long();
    if($length122 != 0) {
    result = new itransport.SiteLayoutPhaseStruct[$length122];
    for (int $counter123 = 0; $counter123 < $length122; $counter123++) {
    result[$counter123] = itransport.SiteLayoutPhaseStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SiteLayoutPhaseStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteLayoutPhaseStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter124 = 0;  $counter124 < _vis_value.length; $counter124++) {
    if (_vis_value[$counter124] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SiteLayoutPhaseStructHelper.write(_output, _vis_value[$counter124]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteLayoutPhaseStruct[] _vis_value) {
    any.type(itransport.SiteLayoutPhaseStructSeqHelper.type());
    any.insert_Streamable(new itransport.SiteLayoutPhaseStructSeqHolder(_vis_value));
  }

  public static itransport.SiteLayoutPhaseStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SiteLayoutPhaseStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteLayoutPhaseStructSeqHolder _vis_holder = new itransport.SiteLayoutPhaseStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SiteLayoutPhaseStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SiteLayoutPhaseStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SiteLayoutPhaseStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteLayoutPhaseStructSeq:1.0";
  }
  public final static itransport.SiteLayoutPhaseStruct[] EMPTY_LIST = {};
}
