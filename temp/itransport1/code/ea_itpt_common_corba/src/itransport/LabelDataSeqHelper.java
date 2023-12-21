package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LabelDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/LabelDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.LabelData&gt LabelDataSeq;
 * </pre>
 */
public final class LabelDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LabelData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.LabelData[] result;
    final int $length20 = _input.read_long();
    if($length20 != 0) {
    result = new itransport.LabelData[$length20];
    for (int $counter21 = 0; $counter21 < $length20; $counter21++) {
    result[$counter21] = itransport.LabelDataHelper.read(_input);
    }
    }
    else {
    result = itransport.LabelDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LabelData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter22 = 0;  $counter22 < _vis_value.length; $counter22++) {
    if (_vis_value[$counter22] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.LabelDataHelper.write(_output, _vis_value[$counter22]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LabelData[] _vis_value) {
    any.type(itransport.LabelDataSeqHelper.type());
    any.insert_Streamable(new itransport.LabelDataSeqHolder(_vis_value));
  }

  public static itransport.LabelData[] extract (final org.omg.CORBA.Any any) {
    itransport.LabelData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LabelDataSeqHolder _vis_holder = new itransport.LabelDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.LabelDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.LabelDataHelper.type());
          _type = _orb().create_alias_tc(id(), "LabelDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LabelDataSeq:1.0";
  }
  public final static itransport.LabelData[] EMPTY_LIST = {};
}
