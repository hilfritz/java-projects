package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Partner_Seq
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Partner_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.T_ELS_Partner&gt T_ELS_Partner_Seq;
 * </pre>
 */
public final class T_ELS_Partner_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_ELS_Partner[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.T_ELS_Partner[] result;
    final int $length17 = _input.read_long();
    if($length17 != 0) {
    result = new itransport.T_ELS_Partner[$length17];
    for (int $counter18 = 0; $counter18 < $length17; $counter18++) {
    result[$counter18] = itransport.T_ELS_PartnerHelper.read(_input);
    }
    }
    else {
    result = itransport.T_ELS_Partner_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_ELS_Partner[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter19 = 0;  $counter19 < _vis_value.length; $counter19++) {
    if (_vis_value[$counter19] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.T_ELS_PartnerHelper.write(_output, _vis_value[$counter19]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_ELS_Partner[] _vis_value) {
    any.type(itransport.T_ELS_Partner_SeqHelper.type());
    any.insert_Streamable(new itransport.T_ELS_Partner_SeqHolder(_vis_value));
  }

  public static itransport.T_ELS_Partner[] extract (final org.omg.CORBA.Any any) {
    itransport.T_ELS_Partner[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_ELS_Partner_SeqHolder _vis_holder = new itransport.T_ELS_Partner_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.T_ELS_Partner_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.T_ELS_PartnerHelper.type());
          _type = _orb().create_alias_tc(id(), "T_ELS_Partner_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_ELS_Partner_Seq:1.0";
  }
  public final static itransport.T_ELS_Partner[] EMPTY_LIST = {};
}
