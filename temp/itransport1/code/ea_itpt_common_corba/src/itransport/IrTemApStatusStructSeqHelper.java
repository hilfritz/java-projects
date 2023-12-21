package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTemApStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrTemApStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrTemApStatusStruct&gt IrTemApStatusStructSeq;
 * </pre>
 */
public final class IrTemApStatusStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrTemApStatusStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrTemApStatusStruct[] result;
    final int $length159 = _input.read_long();
    if($length159 != 0) {
    result = new itransport.IrTemApStatusStruct[$length159];
    for (int $counter160 = 0; $counter160 < $length159; $counter160++) {
    result[$counter160] = itransport.IrTemApStatusStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrTemApStatusStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrTemApStatusStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter161 = 0;  $counter161 < _vis_value.length; $counter161++) {
    if (_vis_value[$counter161] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrTemApStatusStructHelper.write(_output, _vis_value[$counter161]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrTemApStatusStruct[] _vis_value) {
    any.type(itransport.IrTemApStatusStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrTemApStatusStructSeqHolder(_vis_value));
  }

  public static itransport.IrTemApStatusStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrTemApStatusStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrTemApStatusStructSeqHolder _vis_holder = new itransport.IrTemApStatusStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrTemApStatusStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrTemApStatusStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrTemApStatusStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrTemApStatusStructSeq:1.0";
  }
  public final static itransport.IrTemApStatusStruct[] EMPTY_LIST = {};
}
