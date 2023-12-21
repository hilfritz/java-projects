package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VDO_Status
 * <li> <b>Repository Id</b> IDL:itransport/VDO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VDO_Status {
  ...
};
 * </pre>
 */
public final class VDO_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.VDO_Status value;

public VDO_StatusHolder () {
}

public VDO_StatusHolder (final itransport.VDO_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.VDO_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.VDO_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.VDO_StatusHelper.type();
}
}
