package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::OPE_Status_List
 * <li> <b>Repository Id</b> IDL:itransport/OPE_Status_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.OPE_Status&gt OPE_Status_List;
 * </pre>
 */
public final class OPE_Status_ListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.OPE_Status[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.OPE_Status[] result;
    final int $length16 = _input.read_long();
    if($length16 != 0) {
    result = new itransport.OPE_Status[$length16];
    for (int $counter17 = 0; $counter17 < $length16; $counter17++) {
    result[$counter17] = itransport.OPE_StatusHelper.read(_input);
    }
    }
    else {
    result = itransport.OPE_Status_ListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.OPE_Status[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter18 = 0;  $counter18 < _vis_value.length; $counter18++) {
    if (_vis_value[$counter18] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.OPE_StatusHelper.write(_output, _vis_value[$counter18]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.OPE_Status[] _vis_value) {
    any.type(itransport.OPE_Status_ListHelper.type());
    any.insert_Streamable(new itransport.OPE_Status_ListHolder(_vis_value));
  }

  public static itransport.OPE_Status[] extract (final org.omg.CORBA.Any any) {
    itransport.OPE_Status[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.OPE_Status_ListHolder _vis_holder = new itransport.OPE_Status_ListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.OPE_Status_ListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.OPE_StatusHelper.type());
          _type = _orb().create_alias_tc(id(), "OPE_Status_List", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/OPE_Status_List:1.0";
  }
  public final static itransport.OPE_Status[] EMPTY_LIST = {};
}
