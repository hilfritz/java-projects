package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutSigGrpStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutSigGrpStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteLayoutSigGrpStruct&gt SiteLayoutSigGrpStructSeq;
 * </pre>
 */
public final class SiteLayoutSigGrpStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteLayoutSigGrpStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SiteLayoutSigGrpStruct[] result;
    final int $length116 = _input.read_long();
    if($length116 != 0) {
    result = new itransport.SiteLayoutSigGrpStruct[$length116];
    for (int $counter117 = 0; $counter117 < $length116; $counter117++) {
    result[$counter117] = itransport.SiteLayoutSigGrpStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SiteLayoutSigGrpStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteLayoutSigGrpStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter118 = 0;  $counter118 < _vis_value.length; $counter118++) {
    if (_vis_value[$counter118] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SiteLayoutSigGrpStructHelper.write(_output, _vis_value[$counter118]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteLayoutSigGrpStruct[] _vis_value) {
    any.type(itransport.SiteLayoutSigGrpStructSeqHelper.type());
    any.insert_Streamable(new itransport.SiteLayoutSigGrpStructSeqHolder(_vis_value));
  }

  public static itransport.SiteLayoutSigGrpStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SiteLayoutSigGrpStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteLayoutSigGrpStructSeqHolder _vis_holder = new itransport.SiteLayoutSigGrpStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SiteLayoutSigGrpStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SiteLayoutSigGrpStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SiteLayoutSigGrpStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteLayoutSigGrpStructSeq:1.0";
  }
  public final static itransport.SiteLayoutSigGrpStruct[] EMPTY_LIST = {};
}
