package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMAS_NoRT_Struct
 * <li> <b>Repository Id</b> IDL:itransport/EMAS_NoRT_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EMAS_NoRT_Struct {
  ...
};
 * </pre>
 */
public final class EMAS_NoRT_StructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EMAS_NoRT_Struct value;

public EMAS_NoRT_StructHolder () {
}

public EMAS_NoRT_StructHolder (final itransport.EMAS_NoRT_Struct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EMAS_NoRT_StructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EMAS_NoRT_StructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EMAS_NoRT_StructHelper.type();
}
}
