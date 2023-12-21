package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLocCodeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrLocCodeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrLocCodeStruct&gt IrLocCodeStructSeq;
 * </pre>
 */
public final class IrLocCodeStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrLocCodeStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrLocCodeStruct[] result;
    final int $length99 = _input.read_long();
    if($length99 != 0) {
    result = new itransport.IrLocCodeStruct[$length99];
    for (int $counter100 = 0; $counter100 < $length99; $counter100++) {
    result[$counter100] = itransport.IrLocCodeStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrLocCodeStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrLocCodeStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter101 = 0;  $counter101 < _vis_value.length; $counter101++) {
    if (_vis_value[$counter101] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrLocCodeStructHelper.write(_output, _vis_value[$counter101]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrLocCodeStruct[] _vis_value) {
    any.type(itransport.IrLocCodeStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrLocCodeStructSeqHolder(_vis_value));
  }

  public static itransport.IrLocCodeStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrLocCodeStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrLocCodeStructSeqHolder _vis_holder = new itransport.IrLocCodeStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrLocCodeStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrLocCodeStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrLocCodeStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrLocCodeStructSeq:1.0";
  }
  public final static itransport.IrLocCodeStruct[] EMPTY_LIST = {};
}
