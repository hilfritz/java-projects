package itransport.tem.ruleengine.db;

import java.util.Collections;
import java.util.Comparator;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import itransport.tem.ruleengine.Site;
import itransport.tem.ruleengine.SiteInfo;

public class LinkPlanGenerator {
	private static final Log LOG = LogFactory.getLog(LinkPlanGenerator.class);
	public Vector presetLinkPlan;
	public Vector region;

	private final IlrDbDataSource dataSource;

	public LinkPlanGenerator() {
		this.presetLinkPlan = new Vector();
		this.region = new Vector();
		this.dataSource = new DbSource().getDbSource();
		try {
			this.presetLinkPlan = SSLinkPlan.loadObjects(this.dataSource, new SSLinkPlanSelection(), true);

			this.region = Region.loadObjects(this.dataSource, new RegionSelection(), true);
		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				this.dataSource.disconnect();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
	}

	public Vector loadSiteVector(final int routeID, final Vector affectedSiteInfoList) {
		final Vector temp = new Vector();
		for (int i = 0; i < affectedSiteInfoList.size(); i++) {
			final int routeIDTemp = ((SiteInfo) affectedSiteInfoList.elementAt(i)).getRouteIdOnAR();

			if (routeID == routeIDTemp) {
				temp.add(affectedSiteInfoList.elementAt(i));
			}
		}
		sortVector(temp);
		return temp;
	}

	public void setNewLinkPlan(final Vector affectedSiteInfoList) {
		int proposedlinkPlan = -1;
		for (int i = 0; i <= ((SiteInfo) affectedSiteInfoList.lastElement()).getRouteIdOnAR(); i++) {
			final Vector siteListOnSameRoute = loadSiteVector(i, affectedSiteInfoList);
			Vector tempV = new Vector();
			tempV = siteListOnSameRoute;
			int tempSSID = 0xfffda3e7;

			while (tempV.size() > 0) {
				int index = 0;
				final int upSSID = ((Site) tempV.elementAt(index)).getSSID();
				final String upRegion = ((Site) tempV.elementAt(index)).getRegionName();

				int dnSSID = -1;
				int startCount = 0;

				boolean startToProposeLinkPlan = false;
				boolean sameRegion = true;
				for (int j = index; j < tempV.size(); j++) {

					final int SSID = ((Site) tempV.elementAt(j)).getSSID();
					final String region = ((Site) tempV.elementAt(j)).getRegionName();
					startCount = index;
					sameRegion = region.equals(upRegion);
					if (j > index && (upSSID != SSID || !sameRegion)) {
						dnSSID = SSID;
						index = j;
						startToProposeLinkPlan = true;
						break;
					}

					if (tempV.size() == 1) {
						startToProposeLinkPlan = true;
					}
				}

				if (startToProposeLinkPlan) {
					boolean alongARDirection = true;

					if (!sameRegion) {
						proposedlinkPlan = -1;
					} else {
						proposedlinkPlan = getProposedLinkPlan(upRegion, upSSID, dnSSID, alongARDirection);
					}

					if (proposedlinkPlan == -1) {
						alongARDirection = false;
						proposedlinkPlan = getProposedLinkPlan(upRegion, upSSID, tempSSID, alongARDirection);
					}

					if (proposedlinkPlan == -1) {
						alongARDirection = false;
						proposedlinkPlan = getProposedLinkPlan(upRegion, dnSSID, upSSID, alongARDirection);
					}
					tempSSID = upSSID;

					for (int m = startCount; m < index; m++) {
						((SiteInfo) tempV.elementAt(m)).setNewLinkPlan(proposedlinkPlan);
						((SiteInfo) tempV.elementAt(m)).setLinkedGroupNo(dnSSID);
					}

					((SiteInfo) tempV.elementAt(index)).setLinkedGroupNo(upSSID);
					if (tempV.size() == 1) {
						((SiteInfo) tempV.elementAt(0)).setNewLinkPlan(proposedlinkPlan);
						((SiteInfo) tempV.elementAt(0)).setLinkedGroupNo(dnSSID);
						tempV.removeElementAt(0);
					} else {

						for (int m = startCount; m < index; m++) {
							tempV.removeElementAt(0);
						}
					}
				} else {
					for (int m = startCount; m < index; m++) {
						((SiteInfo) tempV.elementAt(m)).setNewLinkPlan(-1);
						((SiteInfo) tempV.elementAt(m)).setProposeOffset(-999);
					}

					tempV.removeAllElements();
				}
			}
		}
	}

	public int getProposedLinkPlan(final String regionName, final int upSSID, final int dnSSID,
			final boolean alongARDirection) {

		int offSet_2_4[] = { -999, -999 };
		offSet_2_4 = getOffsetValues(regionName, upSSID, dnSSID);
		return getProposedPlan(alongARDirection, offSet_2_4[0], offSet_2_4[1]);
	}

	public int[] getOffsetValues(final String regionName, final int SSID1, final int SSID2) {
		int SSIDtemp = -1;
		int presetlinkPlanNo = -1;
		int offSet_2_4[] = { -999, -999 };
		String regionNameTemp = "";
		int ssTemp = -1;
		for (int i = 0; i < this.presetLinkPlan.size(); i++) {
			ssTemp = ((SSLinkPlan) this.presetLinkPlan.elementAt(i)).getSsNo();
			regionNameTemp = ((SSLinkPlan) this.presetLinkPlan.elementAt(i)).getRegionName();
			if (ssTemp != SSID1 || !regionNameTemp.equals(regionName)) {
				continue;
			}
			final int nextSiteID = ((SSLinkPlan) this.presetLinkPlan.elementAt(i)).getSiteId();
			SSIDtemp = getSSID(nextSiteID);
			presetlinkPlanNo = ((SSLinkPlan) this.presetLinkPlan.elementAt(i)).getPlanNo();
			if (nextSiteID <= 0) {
				break;
			}

			if (SSIDtemp == SSID2 && presetlinkPlanNo == 2) {
				offSet_2_4[0] = ((SSLinkPlan) this.presetLinkPlan.elementAt(i)).getHclOffset();
			} else if (SSIDtemp == SSID2 && presetlinkPlanNo == 4) {
				offSet_2_4[1] = ((SSLinkPlan) this.presetLinkPlan.elementAt(i)).getHclOffset();
			}

			if (offSet_2_4[0] != -999 && offSet_2_4[1] != -999) {
				break;
			}
		}

		return offSet_2_4;
	}

	public int getSSID(final int siteId) {
		int SSIDTemp = -1;
		for (int i = 0; i < this.region.size(); ++i) {
			if (siteId == ((Region) this.region.elementAt(i)).getSiteId()) {
				SSIDTemp = ((Region) this.region.elementAt(i)).getSsNo();
				break;
			}
		}
		return SSIDTemp;
	}

	public static void sortVector(final Vector v) {
		Collections.sort(v, new Comparator() {
			int value = 0;

			public int compare(final Object o1, final Object o2) {
				final int spV1 = ((SiteInfo) o1).getSeqID();
				final int spV2 = ((SiteInfo) o2).getSeqID();
				if (spV1 < spV2) {
					this.value = -1;
				} else if (spV1 > spV2) {
					this.value = 1;
				} else if (spV1 == spV2) {
					this.value = 0;
				}
				return this.value;
			}
		});
	}

	public int getProposedPlan(final boolean alongARDirection, final int offset_2, final int offset_4) {
		int out = -1;
		if (alongARDirection) {
			if (offset_2 > 0) {
				out = 4;
			} else if (offset_4 > 0) {
				out = 2;
			}

		} else if (offset_2 > 0) {
			out = 2;
		} else if (offset_4 > 0) {
			out = 4;
		}

		return out;
	}
}