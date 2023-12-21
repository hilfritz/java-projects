package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Partner_Seq
 * <li> <b>Repository Id</b> IDL:itransport/IR_Partner_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IR_Partner&gt IR_Partner_Seq;
 * </pre>
 */
public final class IR_Partner_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Partner[] value;

public IR_Partner_SeqHolder () {
}

public IR_Partner_SeqHolder (final itransport.IR_Partner[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_Partner_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_Partner_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_Partner_SeqHelper.type();
}
}
