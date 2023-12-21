package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::STEquipment_Seq
 * <li> <b>Repository Id</b> IDL:itransport/STEquipment_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.STEquipment&gt STEquipment_Seq;
 * </pre>
 */
public final class STEquipment_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.STEquipment[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.STEquipment[] result;
    final int $length291 = _input.read_long();
    if($length291 != 0) {
    result = new itransport.STEquipment[$length291];
    for (int $counter292 = 0; $counter292 < $length291; $counter292++) {
    result[$counter292] = itransport.STEquipmentHelper.read(_input);
    }
    }
    else {
    result = itransport.STEquipment_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.STEquipment[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter293 = 0;  $counter293 < _vis_value.length; $counter293++) {
    if (_vis_value[$counter293] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.STEquipmentHelper.write(_output, _vis_value[$counter293]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.STEquipment[] _vis_value) {
    any.type(itransport.STEquipment_SeqHelper.type());
    any.insert_Streamable(new itransport.STEquipment_SeqHolder(_vis_value));
  }

  public static itransport.STEquipment[] extract (final org.omg.CORBA.Any any) {
    itransport.STEquipment[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.STEquipment_SeqHolder _vis_holder = new itransport.STEquipment_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.STEquipment_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.STEquipmentHelper.type());
          _type = _orb().create_alias_tc(id(), "STEquipment_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/STEquipment_Seq:1.0";
  }
  public final static itransport.STEquipment[] EMPTY_LIST = {};
}
