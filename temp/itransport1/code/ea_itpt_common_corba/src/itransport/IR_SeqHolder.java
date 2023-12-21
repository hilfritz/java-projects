package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Seq
 * <li> <b>Repository Id</b> IDL:itransport/IR_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IR&gt IR_Seq;
 * </pre>
 */
public final class IR_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR[] value;

public IR_SeqHolder () {
}

public IR_SeqHolder (final itransport.IR[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_SeqHelper.type();
}
}
