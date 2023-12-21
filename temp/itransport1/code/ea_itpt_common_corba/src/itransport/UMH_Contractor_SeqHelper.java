package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_Contractor_Seq
 * <li> <b>Repository Id</b> IDL:itransport/UMH_Contractor_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.UMH_Contractor&gt UMH_Contractor_Seq;
 * </pre>
 */
public final class UMH_Contractor_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_Contractor[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.UMH_Contractor[] result;
    final int $length256 = _input.read_long();
    if($length256 != 0) {
    result = new itransport.UMH_Contractor[$length256];
    for (int $counter257 = 0; $counter257 < $length256; $counter257++) {
    result[$counter257] = itransport.UMH_ContractorHelper.read(_input);
    }
    }
    else {
    result = itransport.UMH_Contractor_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_Contractor[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter258 = 0;  $counter258 < _vis_value.length; $counter258++) {
    if (_vis_value[$counter258] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.UMH_ContractorHelper.write(_output, _vis_value[$counter258]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_Contractor[] _vis_value) {
    any.type(itransport.UMH_Contractor_SeqHelper.type());
    any.insert_Streamable(new itransport.UMH_Contractor_SeqHolder(_vis_value));
  }

  public static itransport.UMH_Contractor[] extract (final org.omg.CORBA.Any any) {
    itransport.UMH_Contractor[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_Contractor_SeqHolder _vis_holder = new itransport.UMH_Contractor_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.UMH_Contractor_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.UMH_ContractorHelper.type());
          _type = _orb().create_alias_tc(id(), "UMH_Contractor_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_Contractor_Seq:1.0";
  }
  public final static itransport.UMH_Contractor[] EMPTY_LIST = {};
}
