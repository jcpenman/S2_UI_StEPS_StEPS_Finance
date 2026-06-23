/**
 * 
 */
package com.webmethods.caf.runreceiptbatch;

/**
 * Allows a button to be displayed that invokes the batch receipt process for a spread sheet
 * @author John Wynne
 */
public class RunReceiptBatchDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.runreceiptbatch.RunReceiptBatch runReceiptBatch = null;
	private com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.TrigMainProcReturns_WSC triggerMainProcessReturns = null;
	private com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.CckReceiptsSpreadsheet_WSC checkReceiptsSpreadsheet = null;
	private java.lang.Boolean isLocked;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] TRIGGERMAINPROCESSRETURNS_PROPERTY_BINDINGS = new String[][] {
		{"#{triggerMainProcessReturns.authCredentials.requiresAuth}", "true"},
		{"#{triggerMainProcessReturns.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_Payments.returns.WSD:TriggerMainProcessReturns_WSD"},
		{"#{triggerMainProcessReturns.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{triggerMainProcessReturns.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] CHECKRECEIPTSSPREADSHEET_PROPERTY_BINDINGS = new String[][] {
		{"#{checkReceiptsSpreadsheet.authCredentials.requiresAuth}", "true"},
		{"#{checkReceiptsSpreadsheet.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_Payments.returns.WSD:CheckReceiptsSpreadsheet_WSD"},
		{"#{checkReceiptsSpreadsheet.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{checkReceiptsSpreadsheet.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	@Override
	protected void beforeRenderResponse() {	
		super.beforeRenderResponse();
		this.getCheckReceiptsSpreadsheet().refresh();
		this.setIsLocked( this.getCheckReceiptsSpreadsheet().getResult().isIsSpreadSheet());		
	}

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.runreceiptbatch.RunReceiptBatch getRunReceiptBatch()  {
		if (runReceiptBatch == null) {
		    runReceiptBatch = (com.webmethods.caf.runreceiptbatch.RunReceiptBatch)resolveExpression("#{RunReceiptBatch}");
		}
		return runReceiptBatch;
	}

	public com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.TrigMainProcReturns_WSC getTriggerMainProcessReturns()  {
		if (triggerMainProcessReturns == null) {
		    triggerMainProcessReturns = (com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.triggermainprocessreturns_wsd.TrigMainProcReturns_WSC)resolveExpression("#{TriggerMainProcessReturns}");
		}
	
	    resolveDataBinding(TRIGGERMAINPROCESSRETURNS_PROPERTY_BINDINGS, triggerMainProcessReturns, "triggerMainProcessReturns", false, false);
		return triggerMainProcessReturns;
	}

	public com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.CckReceiptsSpreadsheet_WSC getCheckReceiptsSpreadsheet()  {
		if (checkReceiptsSpreadsheet == null) {
		    checkReceiptsSpreadsheet = (com.webmethods.caf.is.wsclient.steps_payments.returns.wsd.checkreceiptsspreadsheet_wsd.CckReceiptsSpreadsheet_WSC)resolveExpression("#{CheckReceiptsSpreadsheet}");
		}
	
	    resolveDataBinding(CHECKRECEIPTSSPREADSHEET_PROPERTY_BINDINGS, checkReceiptsSpreadsheet, "checkReceiptsSpreadsheet", false, false);
		return checkReceiptsSpreadsheet;
	}

	/**
	 * Get is locked - gets the value of variable isLocked
	 * Used top define if button is enabled
	 * @return Boolean
	 */
	public java.lang.Boolean getIsLocked()  {		
		return isLocked;
	}

	/**
	 * Set is locked - sets the value of boolean isLocked
	 * Defines if button is enabled
	 * @param isLocked - Boolean
	 */
	public void setIsLocked(java.lang.Boolean isLocked)  {
		this.isLocked = isLocked;
	}

	/**
	 * triggerBatchJob : - Action: triggers the main process for collecting batch receipt spread sheets
	 * @return String
	 */
	public String triggerBatchJob() {
	    		
		try {
		 	this.getTriggerMainProcessReturns().refresh();
		} catch (Exception e) {
			error(e);
			log("Error" + e);
		}	
		return null;			
	}
	
}