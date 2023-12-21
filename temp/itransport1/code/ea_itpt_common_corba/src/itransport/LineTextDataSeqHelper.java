package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LineTextDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/LineTextDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.LineTextData&gt LineTextDataSeq;
 * </pre>
 */
public final class LineTextDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LineTextData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.LineTextData[] result;
    final int $length37 = _input.read_long();
    if($length37 != 0) {
    result = new itransport.LineTextData[$length37];
    for (int $counter38 = 0; $counter38 < $length37; $counter38++) {
    result[$counter38] = itransport.LineTextDataHelper.read(_input);
    }
    }
    else {
    result = itransport.LineTextDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LineTextData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter39 = 0;  $counter39 < _vis_value.length; $counter39++) {
    if (_vis_value[$counter39] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.LineTextDataHelper.write(_output, _vis_value[$counter39]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LineTextData[] _vis_value) {
    any.type(itransport.LineTextDataSeqHelper.type());
    any.insert_Streamable(new itransport.LineTextDataSeqHolder(_vis_value));
  }

  public static itransport.LineTextData[] extract (final org.omg.CORBA.Any any) {
    itransport.LineTextData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LineTextDataSeqHolder _vis_holder = new itransport.LineTextDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.LineTextDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.LineTextDataHelper.type());
          _type = _orb().create_alias_tc(id(), "LineTextDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LineTextDataSeq:1.0";
  }
  public final static itransport.LineTextData[] EMPTY_LIST = {};
}
