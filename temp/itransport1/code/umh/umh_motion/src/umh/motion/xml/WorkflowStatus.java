package umh.motion.xml;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.motion.common.util.StringUtil;

/**
 * Class to handle workflow object.
 * 
 * @author Suharman.Djaja
 * 
 */
public class WorkflowStatus {
	private static Log logger = LogFactory.getLog(WorkflowStatus.class);

	public Hashtable sites;

	public WorkflowStatus() {
		sites = new Hashtable();
	}

	public class Site {
		private String name;
		private Vector statuses;

		public Site() {
			this(null);
		}

		public Site(final String name) {
			this.name = name;
			statuses = new Vector();
		}

		public void addStatus(final Status status) {
			statuses.add(status);
		}

		public Vector getStatus() {
			return this.statuses;
		}

		public String getName() {
			return this.name;
		}
	}

	public class Status {
		private String id;
		private Vector nextStatus;

		public Status() {
			this(null);
		}

		public Status(String id) {
			this.id = id;
			this.nextStatus = new Vector();
		}

		public String getId() {
			return this.id;
		}

		public void addNextStatus(final NextStatus status) {
			this.nextStatus.add(status);
		}

		public Vector getNextStatus() {
			return this.nextStatus;
		}
	}

	public class NextStatus {
		private String status;
		private String id;

		public NextStatus(final String id, final String status) {
			this.id = id;
			this.status = status;
		}

		public String getId() {
			return this.id;
		}

		public String getStatus() {
			return this.status;
		}
	}

	public void addSite(final String name, final Site site) {
		sites.put(name, site);
	}

	public final Site getSite(final String name) {
		return (Site) sites.get(name);
	}

	public void print() {
		if (this.sites != null) {
			for (final Iterator itr = sites.keySet().iterator(); itr.hasNext();) {
				final Site site = (Site) sites.get(itr.next());
				if (site != null) {
					logger.debug("<" + site.getName() + ">");

					if (site.getStatus() != null) {
						for (Iterator itr1 = site.getStatus().iterator(); itr1.hasNext();) {
							final Status status = (Status) itr1.next();
							logger.debug("  <Status id='" + status.getId() + "'>");

							final Vector nextStatuses = status.getNextStatus();
							if (nextStatuses != null) {
								for (final Iterator itr2 = nextStatuses.iterator(); itr2.hasNext();) {
									final NextStatus nextStatus = (NextStatus) itr2.next();
									final String value = nextStatus.getStatus();

									if (!StringUtil.isEmptyString(nextStatus.getId())) {
										logger.debug("    <NextStatus skipId='" + nextStatus.getId() + "'>" + value
												+ "</NextStatus>");
									} else {
										logger.debug("    <NextStatus>" + value + "</NextStatus>");
									}
								}
							}
							logger.debug("  </Status>");
						}
					}

					logger.debug("</" + site.getName() + ">");
				}
			}
		}
	}
}
