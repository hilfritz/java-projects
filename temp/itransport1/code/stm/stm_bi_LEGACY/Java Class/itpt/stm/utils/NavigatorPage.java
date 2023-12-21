package itpt.stm.utils;

import java.util.StringTokenizer;

/**
 * This class is used to generates the paginating
 *
 */
public class NavigatorPage 
{
	private static int DEFAULT_ROW_PER_PAGE = 15;

	private int pageNo = 1;
	private int pages = 1;
	private int onPage;
	private long totalRows;
	private String targetLink;
	private String classTarget = "";
	private String classPaginated = "";

	public NavigatorPage(int totalRows)
	{
		this(totalRows, DEFAULT_ROW_PER_PAGE);
	}

	public NavigatorPage(long totalRows, int onPage)
	{
		this.totalRows = totalRows;
		this.onPage = onPage;
		
		if( totalRows > 0 && onPage > 0 )
		{
			this.pages = new Double( Math.floor( totalRows / onPage ) ).intValue();
			if ( ( totalRows % onPage ) > 0 )
				this.pages++;
		}
	}

	public void setClassTarget(String classTarget) 
	{
		this.classTarget = classTarget;
	}

	private String getClassTarget()
	{
		return this.classTarget;
	}

	public void setClassPaginated(String classPaginated) 
	{
		this.classPaginated = classPaginated;
	}

	private String getClassPaginated()
	{
		return this.classPaginated;
	}

	public void setPage( int pageNo )
	{
		if (pageNo < 1) pageNo = 1;
		if (pageNo > 1 && pageNo > this.pages) 
		{
			pageNo = pages;
		}

		this.pageNo = pageNo;
		if (this.pages < this.pageNo)
			this.pageNo = this.pages;
	}

	public int getMaxPage() 
	{
	    return (this.pages);
	}

	public int getStartIndex()
	{
		return ( this.pageNo - 1 ) * this.onPage;
	}
	
	public int getOnPage() 
	{
	    return this.onPage;
	}

	public long getEndIndex()
	{
		long maxPages = this.pageNo * this.onPage;
		if( maxPages >= this.totalRows )
		{
			maxPages = this.totalRows;
		}

		return maxPages;
	}
	
	public String prevLink()
	{
		String concatChar = "";
		int prevPage = 0;

		if( this.pageNo != 1 )
		{
			prevPage = this.pageNo - 1;
			StringTokenizer st = new StringTokenizer((getTargetLink() != null) ? getTargetLink() : "", "?");
			if(st.countTokens() > 1)
			{
				concatChar = "&"; 
			}
			else 
			{
				concatChar = "?";
			}
			return "<a href=\""+getTargetLink()+concatChar+"pg=1\" class=\""+getClassPaginated()+"\"> [First] </a>&nbsp;&nbsp;<a href=\""+getTargetLink()+concatChar+"pg="+prevPage+"\" class=\""+getClassPaginated()+"\">&lt;&lt;</a>";
		}
		return  "";
	}
	
	public String nextLink()
	{
		String concatChar = "";
		int nextPage = 0;
		if( this.pageNo != this.pages )
		{
			nextPage = this.pageNo + 1;
			StringTokenizer st = new StringTokenizer((getTargetLink() != null) ? getTargetLink() : "", "?");
			if(st.countTokens() > 1)
			{
				concatChar = "&"; 
			}
			else 
			{
				concatChar = "?";
			}

			return "<a href=\""+getTargetLink()+concatChar+"pg="+nextPage+"\" class=\""+getClassPaginated()+"\">&gt;&gt;</a>&nbsp;&nbsp;<a href=\""+getTargetLink()+concatChar+"pg="+this.pages+"\" class=\""+getClassPaginated()+"\"> [Last] </a>";
		}
		return  "";
	}
	
	public String pageLink( int pageNo )
	{
		String concatChar = "";
		StringTokenizer st = new StringTokenizer((getTargetLink() != null) ? getTargetLink() : "", "?");
		if(st.countTokens() > 1)
		{
			concatChar = "&"; 
		}
		else 
		{
			concatChar = "?";
		}

		if( pageNo == this.pageNo )
			return "<span class=\""+getClassTarget()+"\">"+pageNo+"</span>";
		else
			return "<a href=\""+getTargetLink()+concatChar+"pg="+pageNo+"\" class=\""+getClassPaginated()+"\">"+pageNo+"</a>";
	}

	public String generate()
	{
		StringBuffer rc = new StringBuffer();

		if( this.pages == 1 )
		{
			return "&nbsp;";
		}

		rc.append(this.prevLink());
		rc.append("&nbsp;");

		int start_no = Math.max( 1 , this.pageNo - this.onPage );
		int end_no = Math.min( this.pages , this.pageNo + this.onPage );
		for( int i = start_no; i <= end_no; i++ )
		{
			rc.append(this.pageLink( i ));
			rc.append("&nbsp;");
		}

		rc.append(this.nextLink());

		return rc.append("<br>").toString();
	}

	public String getTargetLink() 
	{
		return targetLink;
	}

	public void setTargetLink(String targetLink) 
	{
		this.targetLink = targetLink;
	}
}
