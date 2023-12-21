package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_Inference
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_Inference:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Traffic_Alert_Inference {
  ...
};
 * </pre>
 */
public final class Traffic_Alert_InferenceHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Traffic_Alert_Inference value;

public Traffic_Alert_InferenceHolder () {
}

public Traffic_Alert_InferenceHolder (final itransport.Traffic_Alert_Inference _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Traffic_Alert_InferenceHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Traffic_Alert_InferenceHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Traffic_Alert_InferenceHelper.type();
}
}
