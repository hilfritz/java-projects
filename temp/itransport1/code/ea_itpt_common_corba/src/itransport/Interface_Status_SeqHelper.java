package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Interface_Status_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Interface_Status_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Interface_Status&gt Interface_Status_Seq;
 * </pre>
 */
public final class Interface_Status_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Interface_Status[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.Interface_Status[] result;
    final int $length274 = _input.read_long();
    if($length274 != 0) {
    result = new itransport.Interface_Status[$length274];
    for (int $counter275 = 0; $counter275 < $length274; $counter275++) {
    result[$counter275] = itransport.Interface_StatusHelper.read(_input);
    }
    }
    else {
    result = itransport.Interface_Status_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Interface_Status[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter276 = 0;  $counter276 < _vis_value.length; $counter276++) {
    if (_vis_value[$counter276] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.Interface_StatusHelper.write(_output, _vis_value[$counter276]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Interface_Status[] _vis_value) {
    any.type(itransport.Interface_Status_SeqHelper.type());
    any.insert_Streamable(new itransport.Interface_Status_SeqHolder(_vis_value));
  }

  public static itransport.Interface_Status[] extract (final org.omg.CORBA.Any any) {
    itransport.Interface_Status[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Interface_Status_SeqHolder _vis_holder = new itransport.Interface_Status_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.Interface_Status_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.Interface_StatusHelper.type());
          _type = _orb().create_alias_tc(id(), "Interface_Status_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Interface_Status_Seq:1.0";
  }
  public final static itransport.Interface_Status[] EMPTY_LIST = {};
}
