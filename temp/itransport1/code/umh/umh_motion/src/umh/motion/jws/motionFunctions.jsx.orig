/*
 * This script is used by the ConsolidateAddress.jws web service.
 *
 * See the comments in that file for details of the XML schema and
 * declarations of the Java classes used.
 */
 
/* 
 * Import the Java classes used in the script.
 */
 
import java.util.ArrayList;
import MotionSecondPart.Column;
import java.lang.System;
 

  
function GetWorkOrderToXML(columnsFromOutside)
{
    System.out.println("call the GetWorkOrderToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <WorkOrderSet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
 
        var xmlnodes = <WorkOrder/>;
        
        var tmplist = iterator.next();
        
        var innerIterator=tmplist.iterator();
        
        while(innerIterator.hasNext()){
        var element=innerIterator.next();
        xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
        var timeTestEnd=System.currentTimeMillis();
        System.out.println("GenerateXmlCostTime:"+(timeTestEnd-timeTestStart));
       System.out.println("begin to return <<< the GetWorkOrderToXML Method");
       
 
    return retval;
}

 function GetLocationToXML(columnsFromOutside)
{
    System.out.println("call the GetLocationToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <LocationSet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
 
        var xmlnodes = <Locations/>;
        
        var tmplist = iterator.next();
        
        var innerIterator=tmplist.iterator();
        
        while(innerIterator.hasNext()){
        var element=innerIterator.next();
        xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
        var timeTestEnd=System.currentTimeMillis();
        System.out.println("GenerateXmlCostTime:"+(timeTestEnd-timeTestStart));
       System.out.println("begin to return <<< the GetLocationToXML Method");
       
 
    return retval;
}

function GetEquipmentToXML(columnsFromOutside)
{
    System.out.println("call the GetLocationToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <EquipmentSet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
 
        var xmlnodes = <Equipment/>;
        
        var tmplist = iterator.next();
        
        var innerIterator=tmplist.iterator();
        
        while(innerIterator.hasNext()){
        var element=innerIterator.next();
        xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
        var timeTestEnd=System.currentTimeMillis();
        System.out.println("GenerateXmlCostTime:"+(timeTestEnd-timeTestStart));
       System.out.println("begin to return <<< the GetEquipmentToXML Method");
       
 
    return retval;
}

function GetCompanyToXML(columnsFromOutside)
{
    System.out.println("call the GetCompanyToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <CompanySet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
 
        var xmlnodes = <Company/>;        
        var tmplist = iterator.next();        
        var innerIterator=tmplist.iterator();        
        while(innerIterator.hasNext()){
        var element=innerIterator.next();
        xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
        var timeTestEnd=System.currentTimeMillis();
        System.out.println("GenerateXmlCostTime:"+(timeTestEnd-timeTestStart));
       System.out.println("begin to return <<< the GetCompanyToXML Method");
       
 
    return retval;
}


function GetLaborToXML(columnsFromOutside)
{
    System.out.println("call the GetLaborToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <LaborSet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
 
        var xmlnodes = <Labor/>;
        
        var tmplist = iterator.next();
        
        var innerIterator=tmplist.iterator();
        
        while(innerIterator.hasNext()){
        var element=innerIterator.next();
        xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
        var timeTestEnd=System.currentTimeMillis();
        System.out.println("GenerateXmlCostTime:"+(timeTestEnd-timeTestStart));
       System.out.println("begin to return <<< the GetLaborToXML Method");
        
    return retval;
}



function GetDynaListToXML(columnsFromOutside)
{
    System.out.println("call the GetDynaListToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <DynaListSet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
 
        var xmlnodes = <DynaList/>;
        
        var tmplist = iterator.next();
        
        var innerIterator=tmplist.iterator();
        
        while(innerIterator.hasNext()){
        var element=innerIterator.next();
        xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
        var timeTestEnd=System.currentTimeMillis();
        System.out.println("GenerateXmlCostTime:"+(timeTestEnd-timeTestStart));
       System.out.println("begin to return <<< the GetDynaListToXML Method");
       
 
    return retval;
}


function GetLaborGroupToXML(columnsFromOutside)
{
    System.out.println("call the GetLaborGroupToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <LaborGroupSet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
 
        var xmlnodes = <LaborGroup/>;
        
        var tmplist = iterator.next();
        
        var innerIterator=tmplist.iterator();
        
        while(innerIterator.hasNext()){
        var element=innerIterator.next();
        xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
        var timeTestEnd=System.currentTimeMillis();
        System.out.println("GenerateXmlCostTime:"+(timeTestEnd-timeTestStart));
       System.out.println("begin to return <<< the GetLaborGroupToXML Method");
       
 
    return retval;
}

function GetServiceContractToXML(columnsFromOutside)
{
    System.out.println("call the GetServiceContractToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <ServiceContractSet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
 
        var xmlnodes = <ServiceContract/>;
        
        var tmplist = iterator.next();
        
        var innerIterator=tmplist.iterator();
        
        while(innerIterator.hasNext()){
        var element=innerIterator.next();
        xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
        var timeTestEnd=System.currentTimeMillis();
        System.out.println("GenerateXmlCostTime:"+(timeTestEnd-timeTestStart));
       System.out.println("begin to return <<< the GetServiceContractToXML Method");
       
 
    return retval;
}
