package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrDirStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrDirStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrDirStruct&gt IrDirStructSeq;
 * </pre>
 */
public final class IrDirStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrDirStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrDirStruct[] result;
    final int $length93 = _input.read_long();
    if($length93 != 0) {
    result = new itransport.IrDirStruct[$length93];
    for (int $counter94 = 0; $counter94 < $length93; $counter94++) {
    result[$counter94] = itransport.IrDirStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrDirStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrDirStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter95 = 0;  $counter95 < _vis_value.length; $counter95++) {
    if (_vis_value[$counter95] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrDirStructHelper.write(_output, _vis_value[$counter95]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrDirStruct[] _vis_value) {
    any.type(itransport.IrDirStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrDirStructSeqHolder(_vis_value));
  }

  public static itransport.IrDirStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrDirStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrDirStructSeqHolder _vis_holder = new itransport.IrDirStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrDirStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrDirStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrDirStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrDirStructSeq:1.0";
  }
  public final static itransport.IrDirStruct[] EMPTY_LIST = {};
}
