package umh.parser;

import java.util.Iterator;
import java.util.Vector;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import umh.parser.WorkflowStatus.NextStatus;

public class WorkflowStatusXMLParser extends DefaultHandler 
{
	private WorkflowStatus workflowStatus;
	private String siteName;
	private String statusId;
	private String nextStatusId;
	private boolean nextStatusOK;

	public WorkflowStatusXMLParser()
	{
		workflowStatus = new WorkflowStatus();
	}

	public WorkflowStatus getWorkflowStatus()
	{
		return workflowStatus;
	}

	public void startElement( String uri, String localName, String qName, Attributes attribs ) 
	{
		if( qName.equals( "WorkflowStatus" ) ) 
		{
		}
		else if( qName.equals( "Site" ) ) 
		{
			/*if (attribs != null) 
			{
		    	for (int i = 0; i < attribs.getLength (); i++) 
		    	{
		        	System.out.println (attribs.getQName(i)+"=\""+attribs.getValue (i)+"\"");
		        }
		    }*/

			this.statusId = null;
			this.siteName = attribs.getValue(0);
			workflowStatus.addSite(attribs.getValue(0), workflowStatus.new Site(this.siteName));
		}
		else if( qName.equals( "Status" ) ) 
		{
			this.nextStatusId = null;

			WorkflowStatus.Site site = workflowStatus.getSite(this.siteName);
			if (site != null)
			{
				this.statusId = attribs.getValue(0);
				site.addStatus(workflowStatus.new Status(this.statusId));
			}
		}
		else if( qName.equals( "NextStatus" ) ) 
		{
			nextStatusOK = true;
			this.nextStatusId = attribs.getValue(0);
		}
		//System.out.println("Start Tag = " + qName);
	}
	 
	public void endElement( String uri, String localName, String qName ) 
	{
		if( qName.equals( "Status" ) ) 
		{
			this.statusId = null;
		} 
		else if( qName.equals( "NextStatus" ) ) 
		{
			nextStatusOK = false;
		}

		//System.out.println("End Tag = " + qName);
	}
	 
	public void characters( char[] data, int start, int length ) 
	{
		if (nextStatusOK)
		{
			String value = new String(data, start, length);
			//System.out.println("Value : " +  value);

			WorkflowStatus.Site site = workflowStatus.getSite(this.siteName);
			if (site != null)
			{
				Vector statuses = site.getStatus();
				if (statuses != null)
				{
					for(Iterator itr = statuses.iterator(); itr.hasNext(); )
					{
						WorkflowStatus.Status status = (WorkflowStatus.Status) itr.next();
						if (status != null && status.getId().equalsIgnoreCase(this.statusId))
						{
							NextStatus nextStatus = workflowStatus.new NextStatus(this.nextStatusId, value);
							status.addNextStatus(nextStatus);
						}
					}
				}
			}
		}
	}
}
