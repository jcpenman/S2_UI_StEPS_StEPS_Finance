/**
 * 
 */
package com.webmethods.caf.paymentandadifiles;

import com.webmethods.portal.framework.impl.PortalServlet;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Paddy
 *
 */

@ManagedBean(name = "PaymentAndADIFilesDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "PaymentAndADIFiles/default", beanType = BeanType.PAGE)
public class PaymentAndADIFilesDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.paymentandadifiles.ClientSideError clientSideError = null;
	private com.webmethods.caf.paymentandadifiles.PaymentAndADIFiles paymentAndADIFiles = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider adiprovider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider bacsprovider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CREATECLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] DELETEPAYMENTFILE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.GetUnprocessedPaymentFiles_WSC getUnprocessedPaymentFiles = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.RemovePaymentFile_WSC removePaymentFile = null;
	private static final String[][] ADIPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{adiprovider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.UnprocessedPaymentFile"},
		{"#{adiprovider.rowVariable}", "ADI"},
		{"#{adiprovider.rowIdBinding}", "#{ADI.PAYMENT_FILE_ID}"},
		{"#{adiprovider.array}", "#{PaymentAndADIFilesDefaultviewView.getUnprocessedPaymentFiles.result.ADI}"},
	};
	private static final String[][] BACSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{bacsprovider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.UnprocessedPaymentFile"},
		{"#{bacsprovider.rowVariable}", "BACS"},
		{"#{bacsprovider.rowIdBinding}", "#{BACS.PAYMENT_FILE_ID}"},
		{"#{bacsprovider.array}", "#{PaymentAndADIFilesDefaultviewView.getUnprocessedPaymentFiles.result.BACS}"},
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.autoRefresh}", "false"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETUNPROCESSEDPAYMENTFILES_PROPERTY_BINDINGS = new String[][] {
		{"#{getUnprocessedPaymentFiles.authCredentials.requiresAuth}", "true"},
		{"#{getUnprocessedPaymentFiles.autoRefresh}", "false"},
		{"#{getUnprocessedPaymentFiles.socketTimeout}", "300000"},
		{"#{getUnprocessedPaymentFiles.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.PmtFiles.WSD:getFiles_WSD"},
		{"#{getUnprocessedPaymentFiles.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getUnprocessedPaymentFiles.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] REMOVEPAYMENTFILE_PROPERTY_BINDINGS = new String[][] {
		{"#{removePaymentFile.authCredentials.requiresAuth}", "true"},
		{"#{removePaymentFile.autoRefresh}", "false"},
		{"#{removePaymentFile.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.PmtFiles.WSD:removeFiles_WSD"},
		{"#{removePaymentFile.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{removePaymentFile.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.is.wsclient.stepsreports.feepaymentreports.service.sendfeepaymentreportasync_wsd.SendFeePaymentReportAsync1 sendFeePaymentReportAsync = null;
	private static final String[][] SENDFEEPAYMENTREPORTASYNC_PROPERTY_BINDINGS = new String[][] {
		{"#{sendFeePaymentReportAsync.authCredentials.authenticationMethod}", "1"},
		{"#{sendFeePaymentReportAsync.authCredentials.requiresAuth}", "true"},
		{"#{sendFeePaymentReportAsync.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{sendFeePaymentReportAsync.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{sendFeePaymentReportAsync.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPSReports.FeePaymentReports.service:sendFeePaymentReportAsync_WSD"},
	};
	private transient com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.Fs_jobstatus1 fs_jobstatus = null;
	private static final String[][] FS_JOBSTATUS_PROPERTY_BINDINGS = new String[][] {
		{"#{fs_jobstatus.authCredentials.authenticationMethod}", "1"},
		{"#{fs_jobstatus.authCredentials.requiresAuth}", "true"},
		{"#{fs_jobstatus.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{fs_jobstatus.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{fs_jobstatus.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/SAAS_Utilities.jobrunlog.service:jobStatus_WSD"},
	};
	private transient com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.Getjobrunlog getjobrunlog = null;
	private String job_name = "Send Fee Payment Report";
	private static final String[][] GETJOBRUNLOG_PROPERTY_BINDINGS = new String[][] {
		{"#{getjobrunlog.authCredentials.authenticationMethod}", "1"},
		{"#{getjobrunlog.authCredentials.requiresAuth}", "true"},
		{ "#{getjobrunlog.autoRefresh}", "false" }, 
		{ "#{getjobrunlog.parameters.fs_getjobrunlog.jobName}", "#{PaymentAndADIFilesDefaultviewView.job_name}" },	
		{"#{getjobrunlog.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/SAAS_Utilities.jobrunlog.service:getJobRunLog_WSD"},
		{"#{getjobrunlog.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getjobrunlog.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider jrl_cursorprovider = null;
	private static final String[][] JRL_CURSORPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{Jrl_cursorprovider.rowType}", "com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.JRL_CURSOR"},
		{"#{Jrl_cursorprovider.rowVariable}", "JRL_CURSOR"},
		{"#{Jrl_cursorprovider.array}", "#{PaymentAndADIFilesDefaultviewView.getjobrunlog.result.JRL_CURSOR}"},
	};
	
	private java.util.ArrayList<com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.JRL_CURSOR> jrlList = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.PostPaymentFile1 postPaymentFile = null;
	private static final String[][] POSTPAYMENTFILE_PROPERTY_BINDINGS = new String[][] {
		{"#{postPaymentFile.authCredentials.authenticationMethod}", "1"},
		{"#{postPaymentFile.authCredentials.requiresAuth}", "true"},
		{"#{postPaymentFile.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{postPaymentFile.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{postPaymentFile.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.PmtFiles.WSD:postPaymentFile_WSD"},
	};
	private java.lang.Boolean showPostPaymentFileError;
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		   
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.paymentandadifiles.PaymentAndADIFiles getPaymentAndADIFiles()  {
		if (paymentAndADIFiles == null) {
		    paymentAndADIFiles = (com.webmethods.caf.paymentandadifiles.PaymentAndADIFiles)resolveExpression("#{PaymentAndADIFiles}");
		}
		return paymentAndADIFiles;
	}

	public com.webmethods.caf.paymentandadifiles.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
		    clientSideError = (com.webmethods.caf.paymentandadifiles.ClientSideError)resolveExpression("#{ClientSideError}");
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public java.lang.Boolean getIsClientSideMessageRequested()  {
		
		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.GetUnprocessedPaymentFiles_WSC getGetUnprocessedPaymentFiles()  {
		if (getUnprocessedPaymentFiles == null) {
		    getUnprocessedPaymentFiles = (com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.getfiles_wsd.GetUnprocessedPaymentFiles_WSC)resolveExpression("#{GetUnprocessedPaymentFiles}");
		}
	
	    resolveDataBinding(GETUNPROCESSEDPAYMENTFILES_PROPERTY_BINDINGS, getUnprocessedPaymentFiles, "getUnprocessedPaymentFiles", false, false);
		return getUnprocessedPaymentFiles;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.RemovePaymentFile_WSC getRemovePaymentFile()  {
		if (removePaymentFile == null) {
		    removePaymentFile = (com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.removefiles_wsd.RemovePaymentFile_WSC)resolveExpression("#{RemovePaymentFile}");
		}
	
	    resolveDataBinding(REMOVEPAYMENTFILE_PROPERTY_BINDINGS, removePaymentFile, "removePaymentFile", false, false);
		return removePaymentFile;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getAdiprovider()  {
		if (adiprovider == null) {
		    adiprovider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{Adiprovider}");
		}
	
	    resolveDataBinding(ADIPROVIDER_PROPERTY_BINDINGS, adiprovider, "adiprovider", false, false);
		return adiprovider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getBacsprovider()  {
		if (bacsprovider == null) {
		    bacsprovider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{Bacsprovider}");
		}
	
	    resolveDataBinding(BACSPROVIDER_PROPERTY_BINDINGS, bacsprovider, "bacsprovider", false, false);
		return bacsprovider;
	}

	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
	    this.setIsClientSideMessageRequested(true);
	    
		return OUTCOME_OK;
	}

	public String deletePaymentFile() {
	    String paymentFileId = this.getPaymentFileId();
	    this.getRemovePaymentFile().getParameters().getRemovePaymentFile().setPayment_file_id_in(paymentFileId);
	    this.getRemovePaymentFile().refresh();
	
		return OUTCOME_OK;
	}

	public String sendPaymentFile() {
		if ("STARTED".equalsIgnoreCase(this.getFs_jobstatus().getResult().getJobStatus())){
		    this.getFs_jobstatus().refresh();
		}
		else{			
			this.getSendFeePaymentReportAsync().refresh();
	    	this.getFs_jobstatus().refresh();
		}
	
		return OUTCOME_OK;
	}
	
	public String sendADIPaymentFile() {
	    String paymentFileId = this.getPaymentFileId();
	    
	    this.getPostPaymentFile().getParameters().getPostPaymentFile().setPaymentFileId(paymentFileId);
	    this.getPostPaymentFile().getParameters().getPostPaymentFile().setUser(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
	    this.getPostPaymentFile().refresh();
	    
	    
	    if (this.getPostPaymentFile().getResult().getErrorBoolean().equalsIgnoreCase("true")) {
	    	this.setShowPostPaymentFileError(true);
	    } else {
	    	this.setShowPostPaymentFileError(false);
	    }
	    
	    
	    
		return OUTCOME_OK;
	}
	
	public void postPaymentErrorModalButton() {
		this.setShowPostPaymentFileError(false);
		
	}
	
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetUnprocessedPaymentFiles().refresh();
	    this.getFs_jobstatus().refresh();

	    this.getGetjobrunlog().getParameters().getFs_getjobrunlog().setJobName(job_name);
	    this.getGetjobrunlog().refresh();

	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
	}

	/**
	 * @return paymentFileId
	 */
	private String getPaymentFileId() {
		return PortalServlet.getCurrentRequest().getParameter("paymentFileId");
	}

	/**
	 * @param title
	 * @param style
	 * @param message
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
	    this.getCreateErrorTag().refresh();
	}

	public com.webmethods.caf.is.wsclient.stepsreports.feepaymentreports.service.sendfeepaymentreportasync_wsd.SendFeePaymentReportAsync1 getSendFeePaymentReportAsync()  {
		if (sendFeePaymentReportAsync == null) {
		    sendFeePaymentReportAsync = (com.webmethods.caf.is.wsclient.stepsreports.feepaymentreports.service.sendfeepaymentreportasync_wsd.SendFeePaymentReportAsync1)resolveExpression("#{SendFeePaymentReportAsync}");
		}
	
	    resolveDataBinding(SENDFEEPAYMENTREPORTASYNC_PROPERTY_BINDINGS, sendFeePaymentReportAsync, "sendFeePaymentReportAsync", false, false);
		return sendFeePaymentReportAsync;
	}

	public com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.Fs_jobstatus1 getFs_jobstatus()  {
		if (fs_jobstatus == null) {
		    fs_jobstatus = (com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.Fs_jobstatus1)resolveExpression("#{Fs_jobstatus}");
		}
	
	    resolveDataBinding(FS_JOBSTATUS_PROPERTY_BINDINGS, fs_jobstatus, "fs_jobstatus", false, false);
		return fs_jobstatus;
	}

	public com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.Getjobrunlog getGetjobrunlog()  {
		if (getjobrunlog == null) {
		    getjobrunlog = (com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.getjobrunlog_wsd.Getjobrunlog)resolveExpression("#{getjobrunlog}");
		}
	
	    resolveDataBinding(GETJOBRUNLOG_PROPERTY_BINDINGS, getjobrunlog, "getjobrunlog", false, false);
		return getjobrunlog;
	}

	public String getJob_name() {
		return job_name;
	}

	public void setJob_name(String job_name) {
		this.job_name = job_name;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getJrl_cursorprovider()  {
		if (jrl_cursorprovider == null) {
		    jrl_cursorprovider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{Jrl_cursorprovider}");
		}
	
	    resolveDataBinding(JRL_CURSORPROVIDER_PROPERTY_BINDINGS, jrl_cursorprovider, "jrl_cursorprovider", false, false);
		return jrl_cursorprovider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.PostPaymentFile1 getPostPaymentFile()  {
		if (postPaymentFile == null) {
		    postPaymentFile = (com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.PostPaymentFile1)resolveExpression("#{PostPaymentFile}");
		}
	
	    resolveDataBinding(POSTPAYMENTFILE_PROPERTY_BINDINGS, postPaymentFile, "postPaymentFile", false, false);
		return postPaymentFile;
	}

	public java.lang.Boolean getShowPostPaymentFileError()  {
		
		return showPostPaymentFileError;
	}

	public void setShowPostPaymentFileError(java.lang.Boolean showPostPaymentFileError)  {
		this.showPostPaymentFileError = showPostPaymentFileError;
	}

}