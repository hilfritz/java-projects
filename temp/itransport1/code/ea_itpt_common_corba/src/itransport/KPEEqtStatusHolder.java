package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_kpe_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPEEqtStatus
 * <li> <b>Repository Id</b> IDL:itransport/KPEEqtStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct KPEEqtStatus {
  ...
};
 * </pre>
 */
public final class KPEEqtStatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.KPEEqtStatus value;

public KPEEqtStatusHolder () {
}

public KPEEqtStatusHolder (final itransport.KPEEqtStatus _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.KPEEqtStatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.KPEEqtStatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.KPEEqtStatusHelper.type();
}
}
