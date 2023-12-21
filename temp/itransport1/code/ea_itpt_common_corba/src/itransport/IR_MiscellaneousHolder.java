package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Miscellaneous
 * <li> <b>Repository Id</b> IDL:itransport/IR_Miscellaneous:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Miscellaneous {
  ...
};
 * </pre>
 */
public final class IR_MiscellaneousHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Miscellaneous value;

public IR_MiscellaneousHolder () {
}

public IR_MiscellaneousHolder (final itransport.IR_Miscellaneous _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_MiscellaneousHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_MiscellaneousHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_MiscellaneousHelper.type();
}
}
