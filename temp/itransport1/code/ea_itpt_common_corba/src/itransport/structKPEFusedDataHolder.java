package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structKPEFusedData
 * <li> <b>Repository Id</b> IDL:itransport/structKPEFusedData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structKPEFusedData {
  ...
};
 * </pre>
 */
public final class structKPEFusedDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structKPEFusedData value;

public structKPEFusedDataHolder () {
}

public structKPEFusedDataHolder (final itransport.structKPEFusedData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structKPEFusedDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structKPEFusedDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structKPEFusedDataHelper.type();
}
}
