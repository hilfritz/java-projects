package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Interface_Status_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Interface_Status_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Interface_Status&gt Interface_Status_Seq;
 * </pre>
 */
public final class Interface_Status_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Interface_Status[] value;

public Interface_Status_SeqHolder () {
}

public Interface_Status_SeqHolder (final itransport.Interface_Status[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Interface_Status_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Interface_Status_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Interface_Status_SeqHelper.type();
}
}
