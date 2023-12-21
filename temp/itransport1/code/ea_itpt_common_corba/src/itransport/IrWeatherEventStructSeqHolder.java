package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrWeatherEventStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrWeatherEventStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrWeatherEventStruct&gt IrWeatherEventStructSeq;
 * </pre>
 */
public final class IrWeatherEventStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrWeatherEventStruct[] value;

public IrWeatherEventStructSeqHolder () {
}

public IrWeatherEventStructSeqHolder (final itransport.IrWeatherEventStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrWeatherEventStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrWeatherEventStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrWeatherEventStructSeqHelper.type();
}
}
