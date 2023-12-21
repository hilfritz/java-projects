package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EquipStatusCodeValueDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/EquipStatusCodeValueDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EquipStatusCodeValueData&gt EquipStatusCodeValueDataSeq;
 * </pre>
 */
public final class EquipStatusCodeValueDataSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EquipStatusCodeValueData[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.EquipStatusCodeValueData[] result;
    final int $length64 = _input.read_long();
    if($length64 != 0) {
    result = new itransport.EquipStatusCodeValueData[$length64];
    for (int $counter65 = 0; $counter65 < $length64; $counter65++) {
    result[$counter65] = itransport.EquipStatusCodeValueDataHelper.read(_input);
    }
    }
    else {
    result = itransport.EquipStatusCodeValueDataSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EquipStatusCodeValueData[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter66 = 0;  $counter66 < _vis_value.length; $counter66++) {
    if (_vis_value[$counter66] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.EquipStatusCodeValueDataHelper.write(_output, _vis_value[$counter66]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EquipStatusCodeValueData[] _vis_value) {
    any.type(itransport.EquipStatusCodeValueDataSeqHelper.type());
    any.insert_Streamable(new itransport.EquipStatusCodeValueDataSeqHolder(_vis_value));
  }

  public static itransport.EquipStatusCodeValueData[] extract (final org.omg.CORBA.Any any) {
    itransport.EquipStatusCodeValueData[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EquipStatusCodeValueDataSeqHolder _vis_holder = new itransport.EquipStatusCodeValueDataSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.EquipStatusCodeValueDataSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.EquipStatusCodeValueDataHelper.type());
          _type = _orb().create_alias_tc(id(), "EquipStatusCodeValueDataSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EquipStatusCodeValueDataSeq:1.0";
  }
  public final static itransport.EquipStatusCodeValueData[] EMPTY_LIST = {};
}
