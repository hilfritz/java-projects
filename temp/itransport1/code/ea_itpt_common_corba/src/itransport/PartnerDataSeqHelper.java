package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PartnerDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/PartnerDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PartnerData&gt PartnerDataSeq;
 * </pre>
 */
public final class PartnerDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PartnerData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.PartnerData[] result;
    final int $length7 = _input.read_long();
    if($length7 != 0) {
    result = new itransport.PartnerData[$length7];
    for (int $counter8 = 0; $counter8 < $length7; $counter8++) {
    result[$counter8] = itransport.PartnerDataHelper.read(_input);
    }
    }
    else {
    result = itransport.PartnerDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PartnerData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter9 = 0;  $counter9 < _vis_value.length; $counter9++) {
    if (_vis_value[$counter9] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.PartnerDataHelper.write(_output, _vis_value[$counter9]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PartnerData[] _vis_value) {
    any.type(itransport.PartnerDataSeqHelper.type());
    any.insert_Streamable(new itransport.PartnerDataSeqHolder(_vis_value));
  }

  public static itransport.PartnerData[] extract (final org.omg.CORBA.Any any) {
    itransport.PartnerData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PartnerDataSeqHolder _vis_holder = new itransport.PartnerDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.PartnerDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.PartnerDataHelper.type());
          _type = _orb().create_alias_tc(id(), "PartnerDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PartnerDataSeq:1.0";
  }
  public final static itransport.PartnerData[] EMPTY_LIST = {};
}
