package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Label_Struct_Seq
 * <li> <b>Repository Id</b> IDL:itransport/IR_Label_Struct_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IR_Label_Struct&gt IR_Label_Struct_Seq;
 * </pre>
 */
public final class IR_Label_Struct_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Label_Struct[] value;

public IR_Label_Struct_SeqHolder () {
}

public IR_Label_Struct_SeqHolder (final itransport.IR_Label_Struct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_Label_Struct_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_Label_Struct_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_Label_Struct_SeqHelper.type();
}
}
