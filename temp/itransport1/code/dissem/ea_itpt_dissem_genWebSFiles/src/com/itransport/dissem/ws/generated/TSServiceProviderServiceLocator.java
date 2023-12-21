/**
 * TSServiceProviderServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.itransport.dissem.ws.generated;

public class TSServiceProviderServiceLocator extends org.apache.axis.client.Service implements com.itransport.dissem.ws.generated.TSServiceProviderService {

    public TSServiceProviderServiceLocator() {
    }


    public TSServiceProviderServiceLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public TSServiceProviderServiceLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for TSServiceProvider
    private java.lang.String TSServiceProvider_address = "http://localhost:8080/axis/services/TSServiceProvider";

    public java.lang.String getTSServiceProviderAddress() {
        return TSServiceProvider_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String TSServiceProviderWSDDServiceName = "TSServiceProvider";

    public java.lang.String getTSServiceProviderWSDDServiceName() {
        return TSServiceProviderWSDDServiceName;
    }

    public void setTSServiceProviderWSDDServiceName(java.lang.String name) {
        TSServiceProviderWSDDServiceName = name;
    }

    public com.itransport.dissem.ws.generated.TSServiceProvider_PortType getTSServiceProvider() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(TSServiceProvider_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getTSServiceProvider(endpoint);
    }

    public com.itransport.dissem.ws.generated.TSServiceProvider_PortType getTSServiceProvider(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.itransport.dissem.ws.generated.TSServiceProviderSoapBindingStub _stub = new com.itransport.dissem.ws.generated.TSServiceProviderSoapBindingStub(portAddress, this);
            _stub.setPortName(getTSServiceProviderWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setTSServiceProviderEndpointAddress(java.lang.String address) {
        TSServiceProvider_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (com.itransport.dissem.ws.generated.TSServiceProvider_PortType.class.isAssignableFrom(serviceEndpointInterface)) {
                com.itransport.dissem.ws.generated.TSServiceProviderSoapBindingStub _stub = new com.itransport.dissem.ws.generated.TSServiceProviderSoapBindingStub(new java.net.URL(TSServiceProvider_address), this);
                _stub.setPortName(getTSServiceProviderWSDDServiceName());
                return _stub;
            }
        }
        catch (java.lang.Throwable t) {
            throw new javax.xml.rpc.ServiceException(t);
        }
        throw new javax.xml.rpc.ServiceException("There is no stub implementation for the interface:  " + (serviceEndpointInterface == null ? "null" : serviceEndpointInterface.getName()));
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(javax.xml.namespace.QName portName, Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        if (portName == null) {
            return getPort(serviceEndpointInterface);
        }
        java.lang.String inputPortName = portName.getLocalPart();
        if ("TSServiceProvider".equals(inputPortName)) {
            return getTSServiceProvider();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("urn:com.itransport.dissem.ws.TSServiceProvider", "TSServiceProviderService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("urn:com.itransport.dissem.ws.TSServiceProvider", "TSServiceProvider"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("TSServiceProvider".equals(portName)) {
            setTSServiceProviderEndpointAddress(address);
        }
        else 
{ // Unknown Port Name
            throw new javax.xml.rpc.ServiceException(" Cannot set Endpoint Address for Unknown Port" + portName);
        }
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(javax.xml.namespace.QName portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        setEndpointAddress(portName.getLocalPart(), address);
    }

}
