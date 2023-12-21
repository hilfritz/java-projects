package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RecipientGroupStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/RecipientGroupStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RecipientGroupStruct&gt RecipientGroupStructSeq;
 * </pre>
 */
public final class RecipientGroupStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RecipientGroupStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.RecipientGroupStruct[] result;
    final int $length25 = _input.read_long();
    if($length25 != 0) {
    result = new itransport.RecipientGroupStruct[$length25];
    for (int $counter26 = 0; $counter26 < $length25; $counter26++) {
    result[$counter26] = itransport.RecipientGroupStructHelper.read(_input);
    }
    }
    else {
    result = itransport.RecipientGroupStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RecipientGroupStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter27 = 0;  $counter27 < _vis_value.length; $counter27++) {
    if (_vis_value[$counter27] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.RecipientGroupStructHelper.write(_output, _vis_value[$counter27]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RecipientGroupStruct[] _vis_value) {
    any.type(itransport.RecipientGroupStructSeqHelper.type());
    any.insert_Streamable(new itransport.RecipientGroupStructSeqHolder(_vis_value));
  }

  public static itransport.RecipientGroupStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.RecipientGroupStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RecipientGroupStructSeqHolder _vis_holder = new itransport.RecipientGroupStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.RecipientGroupStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.RecipientGroupStructHelper.type());
          _type = _orb().create_alias_tc(id(), "RecipientGroupStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RecipientGroupStructSeq:1.0";
  }
  public final static itransport.RecipientGroupStruct[] EMPTY_LIST = {};
}
