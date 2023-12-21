package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_Contractor
 * <li> <b>Repository Id</b> IDL:itransport/UMH_Contractor:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_Contractor {
  ...
};
 * </pre>
 */
public final class UMH_ContractorHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_Contractor value;

public UMH_ContractorHolder () {
}

public UMH_ContractorHolder (final itransport.UMH_Contractor _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_ContractorHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_ContractorHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_ContractorHelper.type();
}
}
