package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::NEAAmbientPSIList
 * <li> <b>Repository Id</b> IDL:itransport/NEAAmbientPSIList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structNEAAmbientPSI&gt NEAAmbientPSIList;
 * </pre>
 */
public final class NEAAmbientPSIListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structNEAAmbientPSI[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.structNEAAmbientPSI[] result;
    final int $length61 = _input.read_long();
    if($length61 != 0) {
    result = new itransport.structNEAAmbientPSI[$length61];
    for (int $counter62 = 0; $counter62 < $length61; $counter62++) {
    result[$counter62] = itransport.structNEAAmbientPSIHelper.read(_input);
    }
    }
    else {
    result = itransport.NEAAmbientPSIListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structNEAAmbientPSI[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter63 = 0;  $counter63 < _vis_value.length; $counter63++) {
    if (_vis_value[$counter63] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.structNEAAmbientPSIHelper.write(_output, _vis_value[$counter63]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structNEAAmbientPSI[] _vis_value) {
    any.type(itransport.NEAAmbientPSIListHelper.type());
    any.insert_Streamable(new itransport.NEAAmbientPSIListHolder(_vis_value));
  }

  public static itransport.structNEAAmbientPSI[] extract (final org.omg.CORBA.Any any) {
    itransport.structNEAAmbientPSI[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.NEAAmbientPSIListHolder _vis_holder = new itransport.NEAAmbientPSIListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.NEAAmbientPSIListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.structNEAAmbientPSIHelper.type());
          _type = _orb().create_alias_tc(id(), "NEAAmbientPSIList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/NEAAmbientPSIList:1.0";
  }
  public final static itransport.structNEAAmbientPSI[] EMPTY_LIST = {};
}
