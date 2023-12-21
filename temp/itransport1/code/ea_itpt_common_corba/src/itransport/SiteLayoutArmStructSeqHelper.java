package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutArmStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutArmStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteLayoutArmStruct&gt SiteLayoutArmStructSeq;
 * </pre>
 */
public final class SiteLayoutArmStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteLayoutArmStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SiteLayoutArmStruct[] result;
    final int $length113 = _input.read_long();
    if($length113 != 0) {
    result = new itransport.SiteLayoutArmStruct[$length113];
    for (int $counter114 = 0; $counter114 < $length113; $counter114++) {
    result[$counter114] = itransport.SiteLayoutArmStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SiteLayoutArmStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteLayoutArmStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter115 = 0;  $counter115 < _vis_value.length; $counter115++) {
    if (_vis_value[$counter115] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SiteLayoutArmStructHelper.write(_output, _vis_value[$counter115]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteLayoutArmStruct[] _vis_value) {
    any.type(itransport.SiteLayoutArmStructSeqHelper.type());
    any.insert_Streamable(new itransport.SiteLayoutArmStructSeqHolder(_vis_value));
  }

  public static itransport.SiteLayoutArmStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SiteLayoutArmStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteLayoutArmStructSeqHolder _vis_holder = new itransport.SiteLayoutArmStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SiteLayoutArmStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SiteLayoutArmStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SiteLayoutArmStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteLayoutArmStructSeq:1.0";
  }
  public final static itransport.SiteLayoutArmStruct[] EMPTY_LIST = {};
}
