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
public final class Recipient_Struct_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Recipient_Struct[] value;

public Recipient_Struct_SeqHolder () {
}

public Recipient_Struct_SeqHolder (final itransport.Recipient_Struct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Recipient_Struct_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Recipient_Struct_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Recipient_Struct_SeqHelper.type();
}
}
