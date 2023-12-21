package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Label_Struct
 * <li> <b>Repository Id</b> IDL:itransport/IR_Label_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Label_Struct {
  ...
};
 * </pre>
 */
public final class IR_Label_StructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Label_Struct value;

public IR_Label_StructHolder () {
}

public IR_Label_StructHolder (final itransport.IR_Label_Struct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_Label_StructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_Label_StructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_Label_StructHelper.type();
}
}
