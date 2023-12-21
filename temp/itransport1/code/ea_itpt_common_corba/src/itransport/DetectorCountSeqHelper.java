package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DetectorCountSeq
 * <li> <b>Repository Id</b> IDL:itransport/DetectorCountSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.DetectorCountStruct&gt DetectorCountSeq;
 * </pre>
 */
public final class DetectorCountSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.DetectorCountStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.DetectorCountStruct[] result;
    final int $length15 = _input.read_long();
    if($length15 != 0) {
    result = new itransport.DetectorCountStruct[$length15];
    for (int $counter16 = 0; $counter16 < $length15; $counter16++) {
    result[$counter16] = itransport.DetectorCountStructHelper.read(_input);
    }
    }
    else {
    result = itransport.DetectorCountSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.DetectorCountStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter17 = 0;  $counter17 < _vis_value.length; $counter17++) {
    if (_vis_value[$counter17] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.DetectorCountStructHelper.write(_output, _vis_value[$counter17]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.DetectorCountStruct[] _vis_value) {
    any.type(itransport.DetectorCountSeqHelper.type());
    any.insert_Streamable(new itransport.DetectorCountSeqHolder(_vis_value));
  }

  public static itransport.DetectorCountStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.DetectorCountStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.DetectorCountSeqHolder _vis_holder = new itransport.DetectorCountSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.DetectorCountSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.DetectorCountStructHelper.type());
          _type = _orb().create_alias_tc(id(), "DetectorCountSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/DetectorCountSeq:1.0";
  }
  public final static itransport.DetectorCountStruct[] EMPTY_LIST = {};
}
