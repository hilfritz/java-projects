package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrAccidentTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrAccidentTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrAccidentTypeStruct&gt IrAccidentTypeStructSeq;
 * </pre>
 */
public final class IrAccidentTypeStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrAccidentTypeStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrAccidentTypeStruct[] result;
    final int $length117 = _input.read_long();
    if($length117 != 0) {
    result = new itransport.IrAccidentTypeStruct[$length117];
    for (int $counter118 = 0; $counter118 < $length117; $counter118++) {
    result[$counter118] = itransport.IrAccidentTypeStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrAccidentTypeStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrAccidentTypeStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter119 = 0;  $counter119 < _vis_value.length; $counter119++) {
    if (_vis_value[$counter119] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrAccidentTypeStructHelper.write(_output, _vis_value[$counter119]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrAccidentTypeStruct[] _vis_value) {
    any.type(itransport.IrAccidentTypeStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrAccidentTypeStructSeqHolder(_vis_value));
  }

  public static itransport.IrAccidentTypeStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrAccidentTypeStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrAccidentTypeStructSeqHolder _vis_holder = new itransport.IrAccidentTypeStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrAccidentTypeStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrAccidentTypeStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrAccidentTypeStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrAccidentTypeStructSeq:1.0";
  }
  public final static itransport.IrAccidentTypeStruct[] EMPTY_LIST = {};
}
