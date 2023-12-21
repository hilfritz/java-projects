package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::StrategyClass_Status
 * <li> <b>Repository Id</b> IDL:itransport/StrategyClass_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct StrategyClass_Status {
  ...
};
 * </pre>
 */
public final class StrategyClass_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.StrategyClass_Status value;

public StrategyClass_StatusHolder () {
}

public StrategyClass_StatusHolder (final itransport.StrategyClass_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.StrategyClass_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.StrategyClass_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.StrategyClass_StatusHelper.type();
}
}
