package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RecipientStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/RecipientStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RecipientStruct&gt RecipientStructSeq;
 * </pre>
 */
public final class RecipientStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RecipientStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.RecipientStruct[] result;
    final int $length22 = _input.read_long();
    if($length22 != 0) {
    result = new itransport.RecipientStruct[$length22];
    for (int $counter23 = 0; $counter23 < $length22; $counter23++) {
    result[$counter23] = itransport.RecipientStructHelper.read(_input);
    }
    }
    else {
    result = itransport.RecipientStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RecipientStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter24 = 0;  $counter24 < _vis_value.length; $counter24++) {
    if (_vis_value[$counter24] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.RecipientStructHelper.write(_output, _vis_value[$counter24]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RecipientStruct[] _vis_value) {
    any.type(itransport.RecipientStructSeqHelper.type());
    any.insert_Streamable(new itransport.RecipientStructSeqHolder(_vis_value));
  }

  public static itransport.RecipientStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.RecipientStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RecipientStructSeqHolder _vis_holder = new itransport.RecipientStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.RecipientStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.RecipientStructHelper.type());
          _type = _orb().create_alias_tc(id(), "RecipientStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RecipientStructSeq:1.0";
  }
  public final static itransport.RecipientStruct[] EMPTY_LIST = {};
}
