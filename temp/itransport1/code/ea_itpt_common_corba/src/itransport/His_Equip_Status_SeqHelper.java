package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::His_Equip_Status_Seq
 * <li> <b>Repository Id</b> IDL:itransport/His_Equip_Status_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.His_Equip_Status&gt His_Equip_Status_Seq;
 * </pre>
 */
public final class His_Equip_Status_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.His_Equip_Status[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.His_Equip_Status[] result;
    final int $length222 = _input.read_long();
    if($length222 != 0) {
    result = new itransport.His_Equip_Status[$length222];
    for (int $counter223 = 0; $counter223 < $length222; $counter223++) {
    result[$counter223] = itransport.His_Equip_StatusHelper.read(_input);
    }
    }
    else {
    result = itransport.His_Equip_Status_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.His_Equip_Status[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter224 = 0;  $counter224 < _vis_value.length; $counter224++) {
    if (_vis_value[$counter224] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.His_Equip_StatusHelper.write(_output, _vis_value[$counter224]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.His_Equip_Status[] _vis_value) {
    any.type(itransport.His_Equip_Status_SeqHelper.type());
    any.insert_Streamable(new itransport.His_Equip_Status_SeqHolder(_vis_value));
  }

  public static itransport.His_Equip_Status[] extract (final org.omg.CORBA.Any any) {
    itransport.His_Equip_Status[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.His_Equip_Status_SeqHolder _vis_holder = new itransport.His_Equip_Status_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.His_Equip_Status_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.His_Equip_StatusHelper.type());
          _type = _orb().create_alias_tc(id(), "His_Equip_Status_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/His_Equip_Status_Seq:1.0";
  }
  public final static itransport.His_Equip_Status[] EMPTY_LIST = {};
}
