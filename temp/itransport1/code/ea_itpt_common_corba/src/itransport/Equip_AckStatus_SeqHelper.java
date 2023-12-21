package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Equip_AckStatus_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Equip_AckStatus_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Equip_AckStatus&gt Equip_AckStatus_Seq;
 * </pre>
 */
public final class Equip_AckStatus_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Equip_AckStatus[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.Equip_AckStatus[] result;
    final int $length238 = _input.read_long();
    if($length238 != 0) {
    result = new itransport.Equip_AckStatus[$length238];
    for (int $counter239 = 0; $counter239 < $length238; $counter239++) {
    result[$counter239] = itransport.Equip_AckStatusHelper.read(_input);
    }
    }
    else {
    result = itransport.Equip_AckStatus_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Equip_AckStatus[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter240 = 0;  $counter240 < _vis_value.length; $counter240++) {
    if (_vis_value[$counter240] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.Equip_AckStatusHelper.write(_output, _vis_value[$counter240]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Equip_AckStatus[] _vis_value) {
    any.type(itransport.Equip_AckStatus_SeqHelper.type());
    any.insert_Streamable(new itransport.Equip_AckStatus_SeqHolder(_vis_value));
  }

  public static itransport.Equip_AckStatus[] extract (final org.omg.CORBA.Any any) {
    itransport.Equip_AckStatus[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Equip_AckStatus_SeqHolder _vis_holder = new itransport.Equip_AckStatus_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.Equip_AckStatus_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.Equip_AckStatusHelper.type());
          _type = _orb().create_alias_tc(id(), "Equip_AckStatus_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Equip_AckStatus_Seq:1.0";
  }
  public final static itransport.Equip_AckStatus[] EMPTY_LIST = {};
}
