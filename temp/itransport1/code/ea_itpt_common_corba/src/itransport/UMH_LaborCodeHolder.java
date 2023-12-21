package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_LaborCode
 * <li> <b>Repository Id</b> IDL:itransport/UMH_LaborCode:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_LaborCode {
  ...
};
 * </pre>
 */
public final class UMH_LaborCodeHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_LaborCode value;

public UMH_LaborCodeHolder () {
}

public UMH_LaborCodeHolder (final itransport.UMH_LaborCode _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_LaborCodeHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_LaborCodeHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_LaborCodeHelper.type();
}
}
