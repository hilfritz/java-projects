package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SatusChange
 * <li> <b>Repository Id</b> IDL:itransport/SatusChange:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SatusChange {
  ...
};
 * </pre>
 */
public final class SatusChangeHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SatusChange value;

public SatusChangeHolder () {
}

public SatusChangeHolder (final itransport.SatusChange _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SatusChangeHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SatusChangeHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SatusChangeHelper.type();
}
}
