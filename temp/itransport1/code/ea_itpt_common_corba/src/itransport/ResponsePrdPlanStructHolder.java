package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ResponsePrdPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/ResponsePrdPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ResponsePrdPlanStruct {
  ...
};
 * </pre>
 */
public final class ResponsePrdPlanStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ResponsePrdPlanStruct value;

public ResponsePrdPlanStructHolder () {
}

public ResponsePrdPlanStructHolder (final itransport.ResponsePrdPlanStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ResponsePrdPlanStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ResponsePrdPlanStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ResponsePrdPlanStructHelper.type();
}
}
