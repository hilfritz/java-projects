package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FaxIrItemStruct
 * <li> <b>Repository Id</b> IDL:itransport/FaxIrItemStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FaxIrItemStruct {
  ...
};
 * </pre>
 */
public final class FaxIrItemStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FaxIrItemStruct value;

public FaxIrItemStructHolder () {
}

public FaxIrItemStructHolder (final itransport.FaxIrItemStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FaxIrItemStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FaxIrItemStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FaxIrItemStructHelper.type();
}
}
