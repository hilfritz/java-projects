package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPEFusedDataList
 * <li> <b>Repository Id</b> IDL:itransport/KPEFusedDataList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structKPEFusedData&gt KPEFusedDataList;
 * </pre>
 */
public final class KPEFusedDataListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structKPEFusedData[] value;

public KPEFusedDataListHolder () {
}

public KPEFusedDataListHolder (final itransport.structKPEFusedData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.KPEFusedDataListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.KPEFusedDataListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.KPEFusedDataListHelper.type();
}
}
