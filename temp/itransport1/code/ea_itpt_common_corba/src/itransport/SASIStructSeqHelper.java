package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SASIStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SASIStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SASIStruct&gt SASIStructSeq;
 * </pre>
 */
public final class SASIStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SASIStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.SASIStruct[] result;
    final int $length99 = _input.read_long();
    if($length99 != 0) {
    result = new itransport.SASIStruct[$length99];
    for (int $counter100 = 0; $counter100 < $length99; $counter100++) {
    result[$counter100] = itransport.SASIStructHelper.read(_input);
    }
    }
    else {
    result = itransport.SASIStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SASIStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter101 = 0;  $counter101 < _vis_value.length; $counter101++) {
    if (_vis_value[$counter101] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.SASIStructHelper.write(_output, _vis_value[$counter101]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SASIStruct[] _vis_value) {
    any.type(itransport.SASIStructSeqHelper.type());
    any.insert_Streamable(new itransport.SASIStructSeqHolder(_vis_value));
  }

  public static itransport.SASIStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.SASIStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SASIStructSeqHolder _vis_holder = new itransport.SASIStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.SASIStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.SASIStructHelper.type());
          _type = _orb().create_alias_tc(id(), "SASIStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SASIStructSeq:1.0";
  }
  public final static itransport.SASIStruct[] EMPTY_LIST = {};
}
