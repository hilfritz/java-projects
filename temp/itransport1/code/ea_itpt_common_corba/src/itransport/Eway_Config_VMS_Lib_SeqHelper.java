package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Eway_Config_VMS_Lib_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Eway_Config_VMS_Lib_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Eway_Config_VMS_Lib&gt Eway_Config_VMS_Lib_Seq;
 * </pre>
 */
public final class Eway_Config_VMS_Lib_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Eway_Config_VMS_Lib[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.Eway_Config_VMS_Lib[] result;
    final int $length241 = _input.read_long();
    if($length241 != 0) {
    result = new itransport.Eway_Config_VMS_Lib[$length241];
    for (int $counter242 = 0; $counter242 < $length241; $counter242++) {
    result[$counter242] = itransport.Eway_Config_VMS_LibHelper.read(_input);
    }
    }
    else {
    result = itransport.Eway_Config_VMS_Lib_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Eway_Config_VMS_Lib[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter243 = 0;  $counter243 < _vis_value.length; $counter243++) {
    if (_vis_value[$counter243] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.Eway_Config_VMS_LibHelper.write(_output, _vis_value[$counter243]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Eway_Config_VMS_Lib[] _vis_value) {
    any.type(itransport.Eway_Config_VMS_Lib_SeqHelper.type());
    any.insert_Streamable(new itransport.Eway_Config_VMS_Lib_SeqHolder(_vis_value));
  }

  public static itransport.Eway_Config_VMS_Lib[] extract (final org.omg.CORBA.Any any) {
    itransport.Eway_Config_VMS_Lib[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Eway_Config_VMS_Lib_SeqHolder _vis_holder = new itransport.Eway_Config_VMS_Lib_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.Eway_Config_VMS_Lib_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.Eway_Config_VMS_LibHelper.type());
          _type = _orb().create_alias_tc(id(), "Eway_Config_VMS_Lib_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Eway_Config_VMS_Lib_Seq:1.0";
  }
  public final static itransport.Eway_Config_VMS_Lib[] EMPTY_LIST = {};
}
