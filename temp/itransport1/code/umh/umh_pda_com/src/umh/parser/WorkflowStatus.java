package umh.parser;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.Vector;

import org.apache.commons.lang.StringUtils;

/**
 * Class to handle workflow object.
 * 
 * @author Suharman.Djaja
 *
 */
public class WorkflowStatus 
{
	public Hashtable sites;

	public WorkflowStatus()
	{
		sites = new Hashtable();
	}

	public class Site
	{
		private String name;
		private Vector statuses;
		
		public Site()
		{
			this(null);
		}

		public Site(String name)
		{
			this.name = name;
			statuses = new Vector();
		}

		public void addStatus(Status status)
		{
			statuses.add(status);
		}

		public Vector getStatus()
		{
			return this.statuses;
		}
		
		public String getName()
		{
			return this.name;
		}
	}

	public class Status
	{
		private String id;
		private Vector nextStatus;

		public Status()
		{
			this(null);
		}

		public Status(String id)
		{
			this.id = id;
			this.nextStatus = new Vector();
		}
		
		public String getId()
		{
			return this.id;
		}

		public void addNextStatus(NextStatus status)
		{
			this.nextStatus.add(status);
		}

		public Vector getNextStatus()
		{
			return this.nextStatus;
		}
	}

	public class NextStatus
	{
		private String status;
		private String id;

		public NextStatus(String id, String status)
		{
			this.id = id;
			this.status = status;
		}
		
		public String getId()
		{
			return this.id;
		}
		
		public String getStatus()
		{
			return this.status;
		}
	}

	public void addSite(String name, Site site)
	{
		sites.put(name, site);
	}
	
	public Site getSite(String name)
	{
		return (Site) sites.get(name);
	}
	
	public void print()
	{
		if (this.sites != null)
		{
			for(Iterator itr = sites.keySet().iterator(); itr.hasNext(); )
			{
				Site site = (Site) sites.get(itr.next());
				if (site != null)
				{
					System.out.println("<"+site.getName()+">");
					if (site.getStatus() != null)
					{
						for(Iterator itr1 = site.getStatus().iterator(); itr1.hasNext(); )
						{
							Status status = (Status) itr1.next();
							System.out.println("  <Status id='"+status.getId()+"'>");
							Vector nextStatuses = status.getNextStatus();
							if (nextStatuses != null)
							{
								for(Iterator itr2 = nextStatuses.iterator(); itr2.hasNext(); )
								{
									NextStatus nextStatus = (NextStatus)itr2.next();
									String value = nextStatus.getStatus();

									if (!StringUtils.isEmpty(nextStatus.getId()))
									{
										System.out.println("    <NextStatus skipId='"+nextStatus.getId()+"'>"+value+"</NextStatus>");
									}
									else
									{
										System.out.println("    <NextStatus>"+value+"</NextStatus>");
									}
								}
							}
							System.out.println("  </Status>");
						}
					}
					
					System.out.println("</"+site.getName()+">");
				}
			}
		}
	}
}
