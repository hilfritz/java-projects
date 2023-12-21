package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutDetectorStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutDetectorStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SiteLayoutDetectorStruct&gt SiteLayoutDetectorStructSeq;
 * </pre>
 */
public final class SiteLayoutDetectorStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteLayoutDetectorStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SiteLayoutDetectorStruct[] result;
    final int $length128 = _input.read_long();
    if($length128 != 0) {
    result = new itransport.SiteLayoutDetectorStruct[$length128];
    for (int $counter129 = 0; $counter129 < $length128; $counter129++) {
    result[$counter129] = itransport.SiteLayoutDetectorStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SiteLayoutDetectorStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteLayoutDetectorStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter130 = 0;  $counter130 < _vis_value.length; $counter130++) {
    if (_vis_value[$counter130] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SiteLayoutDetectorStructHelper.write(_output, _vis_value[$counter130]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteLayoutDetectorStruct[] _vis_value) {
    any.type(itransport.SiteLayoutDetectorStructSeqHelper.type());
    any.insert_Streamable(new itransport.SiteLayoutDetectorStructSeqHolder(_vis_value));
  }

  public static itransport.SiteLayoutDetectorStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SiteLayoutDetectorStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteLayoutDetectorStructSeqHolder _vis_holder = new itransport.SiteLayoutDetectorStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SiteLayoutDetectorStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SiteLayoutDetectorStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SiteLayoutDetectorStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteLayoutDetectorStructSeq:1.0";
  }
  public final static itransport.SiteLayoutDetectorStruct[] EMPTY_LIST = {};
}
