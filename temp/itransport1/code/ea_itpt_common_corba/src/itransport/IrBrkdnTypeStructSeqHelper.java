package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrBrkdnTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrBrkdnTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrBrkdnTypeStruct&gt IrBrkdnTypeStructSeq;
 * </pre>
 */
public final class IrBrkdnTypeStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrBrkdnTypeStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.IrBrkdnTypeStruct[] result;
    final int $length144 = _input.read_long();
    if($length144 != 0) {
    result = new itransport.IrBrkdnTypeStruct[$length144];
    for (int $counter145 = 0; $counter145 < $length144; $counter145++) {
    result[$counter145] = itransport.IrBrkdnTypeStructHelper.read(_input);
    }
    }
    else {
    result = itransport.IrBrkdnTypeStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrBrkdnTypeStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter146 = 0;  $counter146 < _vis_value.length; $counter146++) {
    if (_vis_value[$counter146] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IrBrkdnTypeStructHelper.write(_output, _vis_value[$counter146]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrBrkdnTypeStruct[] _vis_value) {
    any.type(itransport.IrBrkdnTypeStructSeqHelper.type());
    any.insert_Streamable(new itransport.IrBrkdnTypeStructSeqHolder(_vis_value));
  }

  public static itransport.IrBrkdnTypeStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.IrBrkdnTypeStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrBrkdnTypeStructSeqHolder _vis_holder = new itransport.IrBrkdnTypeStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.IrBrkdnTypeStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.IrBrkdnTypeStructHelper.type());
          _type = _orb().create_alias_tc(id(), "IrBrkdnTypeStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrBrkdnTypeStructSeq:1.0";
  }
  public final static itransport.IrBrkdnTypeStruct[] EMPTY_LIST = {};
}
