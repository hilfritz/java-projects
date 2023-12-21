/*
 * This script is used by the company.jws web service.
 *
 * See the comments in that file for details of the XML schema and
 * declarations of the Java classes used.
 */
 
/* 
 * Import the Java classes used in the script.
 */
 
import java.util.ArrayList;
import java.lang.System;

function GetUserToXML(columnsFromOutside)
{
    System.out.println("call the GetUserToXML Method");

    var timeTestStart=System.currentTimeMillis();
    var retval = <User/>;
  
    var iterator = columnsFromOutside.iterator();

    while (iterator.hasNext())
    {
       var tmplist = iterator.next();
       var innerIterator=tmplist.iterator();

       while(innerIterator.hasNext()){
	       var element=innerIterator.next();     
	       retval.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
       }
    }

    var timeTestEnd=System.currentTimeMillis();
    System.out.println("GetUserToXML:" + (timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetUserToXML Method");

    return retval;
}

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
    System.out.println("GetWorkOrderToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetWorkOrderToXML Method");
 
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
 
        var xmlnodes = <LocationObj/>;
        var tmplist = iterator.next();
        var innerIterator=tmplist.iterator();
        
        while(innerIterator.hasNext()){
           var element=innerIterator.next();
           xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
   
    var timeTestEnd=System.currentTimeMillis();
    System.out.println("GetLocationToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetLocationToXML Method");
 
    return retval;
}

function GetEquipmentToXML(columnsFromOutside)
{
    System.out.println("call the GetEquipmentToXML Method");
    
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
    System.out.println("GetEquipmentToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetEquipmentToXML Method");
       
 
    return retval;
}

function GetCompanyToXML(columnsFromOutside)
{
    System.out.println("call the GetCompanyToXML Method");

    var timeTestStart=System.currentTimeMillis();
    var retval= <CompanySet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
        var xmlnodes = <CompanyObj/>;
        var tmplist = iterator.next();        
        var innerIterator=tmplist.iterator();

        while(innerIterator.hasNext()){
           var element=innerIterator.next();
           xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
   
    var timeTestEnd=System.currentTimeMillis();
    System.out.println("GetCompanyToXML: " + (timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetCompanyToXML Method ");
       
 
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
    System.out.println("GetLaborToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetLaborToXML Method");
        
    return retval;
}

function GetEquipmentTypeToXML(columnsFromOutside)
{
    System.out.println("call the GetEquipmentTypeToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <EquipmentTypeSet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
        var xmlnodes = <EquipmentType/>;
        var tmplist = iterator.next();
        var innerIterator = tmplist.iterator();
        
        while(innerIterator.hasNext()){
           var element=innerIterator.next();
           xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
   
    var timeTestEnd=System.currentTimeMillis();
    System.out.println("GetEquipmentTypeToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetEquipmentTypeToXML Method");
 
    return retval;
}

function GetLocationTypeToXML(columnsFromOutside)
{
    System.out.println("call the GetLocationTypeToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <LocationTypeSet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
        var xmlnodes = <LocationType/>;
        var tmplist = iterator.next();
        var innerIterator=tmplist.iterator();
        
        while(innerIterator.hasNext()){
           var element=innerIterator.next();
           xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
   
    var timeTestEnd=System.currentTimeMillis();
    System.out.println("GetLocationTypeToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetLocationTypeToXML Method");
 
    return retval;
}

function GetLaborGroupsToXML(columnsFromOutside)
{
    System.out.println("call the GetLaborGroupsToXML Method");
    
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
    System.out.println("GetLaborGroupsToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetLaborGroupsToXML Method");
 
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
    System.out.println("GetServiceContractToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetServiceContractToXML Method");
 
    return retval;
}


function GetPriorityToXML(columnsFromOutside)
{
    System.out.println("call the GetPriorityToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <PrioritySet/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
        var xmlnodes = <PriorityObj/>;
        var tmplist = iterator.next();
        var innerIterator=tmplist.iterator();
        
        while(innerIterator.hasNext()){
          var element=innerIterator.next();
          xmlnodes.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
        }
 
        retval.appendChild(xmlnodes);
    }
   
    var timeTestEnd=System.currentTimeMillis();
    System.out.println("GetPriorityToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetPriorityToXML Method");
 
    return retval;
}


function GetFailureClassToXML(columnsFromOutside)
{
    System.out.println("call the GetFailureClassToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <FailureClassSet/>;
  
    var iterator = columnsFromOutside.iterator();

    if (iterator.hasNext())
    {
       var mapElement = iterator.next();
       var failureCodeIterator=mapElement.keySet().iterator();
       while (failureCodeIterator.hasNext())
       {
	  var failureXmlnodes = <FailureClass/>;
	  var failureMapElement = failureCodeIterator.next();
	  var failureElement = mapElement.get(failureMapElement);

	  if (failureElement.columnName.indexOf("CODE") != -1) { 
	     failureXmlnodes.appendChild(<RefCode>{failureElement.value}</RefCode>);
	  }
	  if (failureElement.columnDescName.indexOf("DESC") != -1) { 
	     failureXmlnodes.appendChild(<RefDescription>{failureElement.descValue}</RefDescription>);
	  }
	  if (failureElement.siteId != null) {
	     failureXmlnodes.appendChild(<ServiceType>{failureElement.siteId}</ServiceType>);
	  }
       
	  /**
	   * Iterates problem code
	   */
	  var problemSetXmlnodes = <ProblemCodeSet/>;
	  var problemCodeIterator= failureElement.childs.keySet().iterator();

	  while(problemCodeIterator.hasNext()){
	    var problemXmlnodes = <ProblemCode/>;
	    var problemMapElement=problemCodeIterator.next();
	    var problemElement = failureElement.childs.get(problemMapElement);

	    if (problemElement.columnName.indexOf("CODE") != -1) { 
	       problemXmlnodes.appendChild(<RefCode>{problemElement.value}</RefCode>);
	    }
	    if (problemElement.columnDescName.indexOf("DESC") != -1) { 
	       problemXmlnodes.appendChild(<RefDescription>{problemElement.descValue}</RefDescription>);
	    }

	    /**
	     * Iterates cause code
	     */
	     var causeSetXmlnodes = <CauseCodeSet/>;
	     var causeCodeIterator=problemElement.childs.keySet().iterator();
 
	     while(causeCodeIterator.hasNext()){
	       var causeXmlnodes = <CauseCode/>;
	       var causeMapElement=causeCodeIterator.next();
	       var causeElement = problemElement.childs.get(causeMapElement);

	       if (causeElement.columnName.indexOf("CODE") != -1) { 
		  causeXmlnodes.appendChild(<RefCode>{causeElement.value}</RefCode>);
	       }
	       if (causeElement.columnDescName.indexOf("DESC") != -1) { 
	         causeXmlnodes.appendChild(<RefDescription>{causeElement.descValue}</RefDescription>);
	       }

	       /**
	        * Iterates remedy code
	        */
	        var remedySetXmlnodes = <RemedyCodeSet/>;
	        var remedyCodeIterator=causeElement.childs.keySet().iterator();

	        while(remedyCodeIterator.hasNext()){
		   var remedyXmlnodes = <RemedyCode/>;
		   var remedyMapElement=remedyCodeIterator.next();
		   var remedyElement = causeElement.childs.get(remedyMapElement);

		   if (remedyElement.columnName.indexOf("CODE") != -1) { 
		      remedyXmlnodes.appendChild(<RefCode>{remedyElement.value}</RefCode>);
		   }
		   if (remedyElement.columnDescName.indexOf("DESC") != -1) { 
		      remedyXmlnodes.appendChild(<RefDescription>{remedyElement.descValue}</RefDescription>);
		   }

		   remedySetXmlnodes.appendChild(remedyXmlnodes);
	         }

	         causeXmlnodes.appendChild(remedySetXmlnodes);

	       causeSetXmlnodes.appendChild(causeXmlnodes);
	    }

	    problemXmlnodes.appendChild(causeSetXmlnodes);

	    problemSetXmlnodes.appendChild(problemXmlnodes);
	  }
 
	  failureXmlnodes.appendChild(problemSetXmlnodes);

	  retval.appendChild(failureXmlnodes);
       }
    }
   
    var timeTestEnd=System.currentTimeMillis();
    System.out.println("GetFailureClassToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the GetFailureClassToXML Method");
 
    return retval;
}


function RequestWorkorderIDToXML(columnsFromOutside)
{
    System.out.println("call the RequestWorkorderIDToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <ResponseMsg/>;
  
    var iterator = columnsFromOutside.iterator();
    
    while (iterator.hasNext())
    {
        var element = iterator.next();
        retval.appendChild(<{element.columnName}>{element.value}</{element.columnName}>);
    }
   
    var timeTestEnd=System.currentTimeMillis();
    System.out.println("RequestWorkorderIDToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the RequestWorkorderIDToXML Method");
 
    return retval;
}

function UpdateWOStatusToXML(columnsFromOutside)
{
    System.out.println("call the UpdateWOStatusToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <ResponseMsg/>;
  
    var iterator = columnsFromOutside.iterator();

    while (iterator.hasNext())
    {
        var element = iterator.next();
        var iterator1 = element.wonumList.iterator();

        var woSet = <Workorder/>;
        while (iterator1.hasNext())
        {
	   var woElement = iterator1.next();
           woSet.appendChild(<{woElement.columnName}>{woElement.value}</{woElement.columnName}>);
        }

	retval.appendChild(woSet);
    }
   
    var timeTestEnd=System.currentTimeMillis();
    System.out.println("UpdateWOStatusToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the UpdateWOStatusToXML Method");
 
    return retval;
}

function UpdateWorkOrderToXML(columnsFromOutside)
{
    System.out.println("call the UpdateWorkOrderToXML Method");
    
    var timeTestStart=System.currentTimeMillis();
    var retval = <ResponseMsg/>;
  
    var iterator = columnsFromOutside.iterator();

    while (iterator.hasNext())
    {
        var element = iterator.next();
        var iterator1 = element.wonumList.iterator();

        var woSet = <Workorder/>;
        while (iterator1.hasNext())
        {
	   var woElement = iterator1.next();
           woSet.appendChild(<{woElement.columnName}>{woElement.value}</{woElement.columnName}>);
        }

	retval.appendChild(woSet);
    }
   
    var timeTestEnd=System.currentTimeMillis();
    System.out.println("UpdateWorkOrderToXML :"+(timeTestEnd-timeTestStart));
    System.out.println("Returning from the UpdateWorkOrderToXML Method");
 
    return retval;
}

function CreateWOToXML(columnsFromOutside)
{
    System.out.println("call the CreateWOToXML Method");

    var timeTestStart=System.currentTimeMillis();
    var retval = <ResponseMsg/>;
  
    var iterator = columnsFromOutside.iterator();

    while (iterator.hasNext())
    {
        var element = iterator.next();
        var iterator1 = element.wonumList.iterator();

        var woSet = <Workorder/>;
        while (iterator1.hasNext())
        {
           var woElement = iterator1.next();
           woSet.appendChild(<{woElement.columnName}>{woElement.value}</{woElement.columnName}>);
        }

    retval.appendChild(woSet);
    }

    var timeTestEnd=System.currentTimeMillis();
    System.out.println("CreateWOToXML:" + (timeTestEnd-timeTestStart));
    System.out.println("Returning from the CreateWOToXML Method");

    return retval;
}