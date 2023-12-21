package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrRdwkTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrRdwkTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrRdwkTypeStruct&gt IrRdwkTypeStructSeq;
 * </pre>
 */
public final class IrRdwkTypeStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrRdwkTypeStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrRdwkTypeStruct[] result;
    final int $length132 = _input.read_long();
    if($length132 != 0) {
    result = new itransport.IrRdwkTypeStruct[$length132];
    for (int $counter133 = 0; $counter133 < $length132; $counter133++) {
    result[$counter133] = itransport.IrRdwkTypeStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrRdwkTypeStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrRdwkTypeStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter134 = 0;  $counter134 < _vis_value.length; $counter134++) {
    if (_vis_value[$counter134] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrRdwkTypeStructHelper.write(_output, _vis_value[$counter134]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrRdwkTypeStruct[] _vis_value) {
    any.type(itransport.IrRdwkTypeStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrRdwkTypeStructSeqHolder(_vis_value));
  }

  public static itransport.IrRdwkTypeStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrRdwkTypeStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrRdwkTypeStructSeqHolder _vis_holder = new itransport.IrRdwkTypeStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrRdwkTypeStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrRdwkTypeStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrRdwkTypeStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrRdwkTypeStructSeq:1.0";
  }
  public final static itransport.IrRdwkTypeStruct[] EMPTY_LIST = {};
}
