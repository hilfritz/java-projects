package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_SignalInv_Seq
 * <li> <b>Repository Id</b> IDL:itransport/UMH_SignalInv_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_SignalInv&gt UMH_SignalInv_Seq;
 * </pre>
 */
public final class UMH_SignalInv_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_SignalInv[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.UMH_SignalInv[] result;
    final int $length250 = _input.read_long();
    if($length250 != 0) {
    result = new itransport.UMH_SignalInv[$length250];
    for (int $counter251 = 0; $counter251 < $length250; $counter251++) {
    result[$counter251] = itransport.UMH_SignalInvHelper.read(_input);
    }
    }
    else {
    result = itransport.UMH_SignalInv_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_SignalInv[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter252 = 0;  $counter252 < _vis_value.length; $counter252++) {
    if (_vis_value[$counter252] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.UMH_SignalInvHelper.write(_output, _vis_value[$counter252]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_SignalInv[] _vis_value) {
    any.type(itransport.UMH_SignalInv_SeqHelper.type());
    any.insert_Streamable(new itransport.UMH_SignalInv_SeqHolder(_vis_value));
  }

  public static itransport.UMH_SignalInv[] extract (final org.omg.CORBA.Any any) {
    itransport.UMH_SignalInv[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_SignalInv_SeqHolder _vis_holder = new itransport.UMH_SignalInv_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.UMH_SignalInv_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.UMH_SignalInvHelper.type());
          _type = _orb().create_alias_tc(id(), "UMH_SignalInv_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_SignalInv_Seq:1.0";
  }
  public final static itransport.UMH_SignalInv[] EMPTY_LIST = {};
}
