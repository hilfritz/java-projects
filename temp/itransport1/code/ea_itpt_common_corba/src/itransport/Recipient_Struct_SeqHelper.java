package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Recipient_Struct_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Recipient_Struct_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Recipient_Struct&gt Recipient_Struct_Seq;
 * </pre>
 */
public final class Recipient_Struct_SeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Recipient_Struct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.Recipient_Struct[] result;
    final int $length56 = _input.read_long();
    if($length56 != 0) {
    result = new itransport.Recipient_Struct[$length56];
    for (int $counter57 = 0; $counter57 < $length56; $counter57++) {
    result[$counter57] = itransport.Recipient_StructHelper.read(_input);
    }
    }
    else {
    result = itransport.Recipient_Struct_SeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Recipient_Struct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter58 = 0;  $counter58 < _vis_value.length; $counter58++) {
    if (_vis_value[$counter58] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.Recipient_StructHelper.write(_output, _vis_value[$counter58]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Recipient_Struct[] _vis_value) {
    any.type(itransport.Recipient_Struct_SeqHelper.type());
    any.insert_Streamable(new itransport.Recipient_Struct_SeqHolder(_vis_value));
  }

  public static itransport.Recipient_Struct[] extract (final org.omg.CORBA.Any any) {
    itransport.Recipient_Struct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Recipient_Struct_SeqHolder _vis_holder = new itransport.Recipient_Struct_SeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.Recipient_Struct_SeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.Recipient_StructHelper.type());
          _type = _orb().create_alias_tc(id(), "Recipient_Struct_Seq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Recipient_Struct_Seq:1.0";
  }
  public final static itransport.Recipient_Struct[] EMPTY_LIST = {};
}
