package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMAS_NoRT_StructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EMAS_NoRT_StructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EMAS_NoRT_Struct&gt EMAS_NoRT_StructSeq;
 * </pre>
 */
public final class EMAS_NoRT_StructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EMAS_NoRT_Struct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.EMAS_NoRT_Struct[] result;
    final int $length297 = _input.read_long();
    if($length297 != 0) {
    result = new itransport.EMAS_NoRT_Struct[$length297];
    for (int $counter298 = 0; $counter298 < $length297; $counter298++) {
    result[$counter298] = itransport.EMAS_NoRT_StructHelper.read(_input);
    }
    }
    else {
    result = itransport.EMAS_NoRT_StructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EMAS_NoRT_Struct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter299 = 0;  $counter299 < _vis_value.length; $counter299++) {
    if (_vis_value[$counter299] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.EMAS_NoRT_StructHelper.write(_output, _vis_value[$counter299]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EMAS_NoRT_Struct[] _vis_value) {
    any.type(itransport.EMAS_NoRT_StructSeqHelper.type());
    any.insert_Streamable(new itransport.EMAS_NoRT_StructSeqHolder(_vis_value));
  }

  public static itransport.EMAS_NoRT_Struct[] extract (final org.omg.CORBA.Any any) {
    itransport.EMAS_NoRT_Struct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EMAS_NoRT_StructSeqHolder _vis_holder = new itransport.EMAS_NoRT_StructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.EMAS_NoRT_StructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.EMAS_NoRT_StructHelper.type());
          _type = _orb().create_alias_tc(id(), "EMAS_NoRT_StructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EMAS_NoRT_StructSeq:1.0";
  }
  public final static itransport.EMAS_NoRT_Struct[] EMPTY_LIST = {};
}
