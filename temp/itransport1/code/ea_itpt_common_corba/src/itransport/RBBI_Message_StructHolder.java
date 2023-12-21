package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RBBI_Message_Struct
 * <li> <b>Repository Id</b> IDL:itransport/RBBI_Message_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RBBI_Message_Struct {
  ...
};
 * </pre>
 */
public final class RBBI_Message_StructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RBBI_Message_Struct value;

public RBBI_Message_StructHolder () {
}

public RBBI_Message_StructHolder (final itransport.RBBI_Message_Struct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RBBI_Message_StructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RBBI_Message_StructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RBBI_Message_StructHelper.type();
}
}
