package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::STEqtStatus
 * <li> <b>Repository Id</b> IDL:itransport/STEqtStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct STEqtStatus {
  ...
};
 * </pre>
 */
public final class STEqtStatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.STEqtStatus value;

public STEqtStatusHolder () {
}

public STEqtStatusHolder (final itransport.STEqtStatus _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.STEqtStatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.STEqtStatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.STEqtStatusHelper.type();
}
}
