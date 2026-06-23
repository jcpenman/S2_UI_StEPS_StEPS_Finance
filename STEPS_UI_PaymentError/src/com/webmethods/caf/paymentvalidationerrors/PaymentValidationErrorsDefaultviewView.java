/**
 * 
 */
package com.webmethods.caf.paymentvalidationerrors;

import com.webmethods.caf.portlet.IPortletURL;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class PaymentValidationErrorsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private java.lang.Boolean showErrorTable;
	private java.lang.String selectedPayErrId;
	private java.lang.Boolean isClientSideErrorRequested;
	private com.webmethods.caf.shared.ClientSideError clientSideErrorPVE = null;
	private com.webmethods.caf.paymentvalidationerrors.PaymentValidationErrors paymentValidationErrors = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTagPVE_WSC createErrorTagPVE = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.GetPmtValidationErrors_WSC getPaymentValidationErrors = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.RemovePaymentErrorPVE_WSC removePaymentErrorPVE = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider paymentValidationErrorsProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLIENTSIDEERRORPVE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PAYMENTVALIDATIONERRORSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{paymentValidationErrorsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.PaymentValidationError"},
		{"#{paymentValidationErrorsProvider.rowVariable}", "paymentValidationError"},
		{"#{paymentValidationErrorsProvider.rowIdBinding}", "#{paymentValidationError.PAY_ERR_ID}"},
		{"#{paymentValidationErrorsProvider.array}", "#{PaymentValidationErrorsDefaultviewView.getPaymentValidationErrors.result.paymentValidationErrors}"},
	};
	private static final String[][] GETPAYMENTVALIDATIONERRORS_PROPERTY_BINDINGS = new String[][] {
		{"#{getPaymentValidationErrors.authCredentials.requiresAuth}", "true"},
		{"#{getPaymentValidationErrors.autoRefresh}", "false"},
		{"#{getPaymentValidationErrors.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.PaymentValidationErrors.WSD:getPVE_WSD"},
		{"#{getPaymentValidationErrors.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getPaymentValidationErrors.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] CREATEERRORTAGPVE_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTagPVE.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTagPVE.autoRefresh}", "false"},
		{"#{createErrorTagPVE.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTagPVE.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTagPVE.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] REMOVEPAYMENTERRORPVE_PROPERTY_BINDINGS = new String[][] {
		{"#{removePaymentErrorPVE.authCredentials.requiresAuth}", "true"},
		{"#{removePaymentErrorPVE.autoRefresh}", "false"},
		{"#{removePaymentErrorPVE.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.Shared.WSD:removePaymentError_WSD"},
		{"#{removePaymentErrorPVE.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{removePaymentErrorPVE.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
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
 
	/**
	 * getPaymentValidationErrors() - gets payment validation errors
	 * 
	 * @return paymentValidationErrors - PaymentValidationErrors
	 */
	public com.webmethods.caf.paymentvalidationerrors.PaymentValidationErrors getPaymentValidationErrors()  {
		if (paymentValidationErrors == null) {
		    paymentValidationErrors = (com.webmethods.caf.paymentvalidationerrors.PaymentValidationErrors)resolveExpression("#{PaymentValidationErrors}");
		}
		return paymentValidationErrors;
	}

	/**
	 * getClientSideErrorPVE() - gets client side error
	 * 
	 * @return clientSideErrorPVE - ClientSideError
	 */
	public com.webmethods.caf.shared.ClientSideError getClientSideErrorPVE()  {
		if (clientSideErrorPVE == null) {
		    clientSideErrorPVE = (com.webmethods.caf.shared.ClientSideError)resolveExpression("#{ClientSideErrorPVE}");
		}
	
	    resolveDataBinding(CLIENTSIDEERRORPVE_PROPERTY_BINDINGS, clientSideErrorPVE, "clientSideErrorPVE", false, false);
		return clientSideErrorPVE;
	}

	/**
	 * getIsClientSideErrorRequested() - gets is client side error requested Boolean
	 * 
	 * @return isClientSideErrorRequested - Boolean
	 */
	public java.lang.Boolean getIsClientSideErrorRequested()  {
		
		return isClientSideErrorRequested;
	}

	/**
	 * setIsClientSideErrorRequested() - sets is client side error requested Boolean
	 * 
	 * @param isClientSideErrorRequested - Boolean
	 */
	public void setIsClientSideErrorRequested(java.lang.Boolean isClientSideErrorRequested)  {
		this.isClientSideErrorRequested = isClientSideErrorRequested;
	}

	/**
	 * getShowErrorTable() - get show error table Boolean
	 * 
	 * @return showErrorTable - Boolean
	 */
	public java.lang.Boolean getShowErrorTable()  {
		
		return showErrorTable;
	}

	/**
	 * setShowErrorTable() - set show error table 
	 * 
	 * @param showErrorTable - Boolean
	 */
	public void setShowErrorTable(java.lang.Boolean showErrorTable)  {
		this.showErrorTable = showErrorTable;
	}

	/**
	 * getSelectedPayErrId() - get selected pay err id
	 * 
	 * @return selectedPayErrId - String
	 */
	public java.lang.String getSelectedPayErrId()  {
		
		return selectedPayErrId;
	}

	/**
	 * setSelectedPayErrId() - set selected pat err id
	 * 
	 * @param selectedPayErrId - String
	 */
	public void setSelectedPayErrId(java.lang.String selectedPayErrId)  {
		this.selectedPayErrId = selectedPayErrId;
	}

	/**
	 * getCreateErrorTagPVE() - get create error tag
	 * 
	 * @return createErrorTagPVE - CreateErrorTagPVE_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTagPVE_WSC getCreateErrorTagPVE()  {
		if (createErrorTagPVE == null) {
		    createErrorTagPVE = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTagPVE_WSC)resolveExpression("#{CreateErrorTagPVE}");
		}
	
	    resolveDataBinding(CREATEERRORTAGPVE_PROPERTY_BINDINGS, createErrorTagPVE, "createErrorTagPVE", false, false);
		return createErrorTagPVE;
	}

	/**
	 * getGetPaymentValidationErrors() - get payment validation errors WS
	 * 
	 * @return getPaymentValidationErrors - GetPmtValidationErrors_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.GetPmtValidationErrors_WSC getGetPaymentValidationErrors()  {
		if (getPaymentValidationErrors == null) {
		    getPaymentValidationErrors = (com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.GetPmtValidationErrors_WSC)resolveExpression("#{GetPaymentValidationErrors}");
		}
	
	    resolveDataBinding(GETPAYMENTVALIDATIONERRORS_PROPERTY_BINDINGS, getPaymentValidationErrors, "getPaymentValidationErrors", false, false);
		return getPaymentValidationErrors;
	}

	/**
	 * getRemovePaymentErrorPVE() - get remove payment error WS
	 * 
	 * @return removePaymentErrorPVE - RemovePaymentErrorPVE_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.RemovePaymentErrorPVE_WSC getRemovePaymentErrorPVE()  {
		if (removePaymentErrorPVE == null) {
		    removePaymentErrorPVE = (com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.RemovePaymentErrorPVE_WSC)resolveExpression("#{RemovePaymentErrorPVE}");
		}
	
	    resolveDataBinding(REMOVEPAYMENTERRORPVE_PROPERTY_BINDINGS, removePaymentErrorPVE, "removePaymentErrorPVE", false, false);
		return removePaymentErrorPVE;
	}

	/**
	 * getPaymentValidationErrorsProvider() - get payment validation errors provider
	 * 
	 * @return paymentValidationErrorsProvider - SelectableListTableContentProvider
	 */
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getPaymentValidationErrorsProvider()  {
		if (paymentValidationErrorsProvider == null) {
		    paymentValidationErrorsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{PaymentValidationErrorsProvider}");
		}
	
	    resolveDataBinding(PAYMENTVALIDATIONERRORSPROVIDER_PROPERTY_BINDINGS, paymentValidationErrorsProvider, "paymentValidationErrorsProvider", false, false);
		return paymentValidationErrorsProvider;
	}

	/**
	 * createClientSideError() - create client side error
	 * 
	 * @return null - String
	 */
	public String createClientSideError() {
	    this.createMessage(this.getClientSideErrorPVE().getTitle(), this.getClientSideErrorPVE().getStyle(), this.getClientSideErrorPVE().getMessage());
	    this.setIsClientSideErrorRequested(true);
	    
		return null;
	}

	/**
	 * fixPaymentValidationError() - fix payment validation error
	 * 
	 * @return null - String
	 */
	public String fixPaymentValidationError() {
		String payValidationErrorId = this.getPaymentErrorId();
		String finishURL = createFinishURL(payValidationErrorId);	   
		
		try {
	    	
	    	IPortletURL fixValidationErrorURL = createRenderUrl();
			fixValidationErrorURL.clearState();
			fixValidationErrorURL.clearParameters();
			fixValidationErrorURL.setBaseURL("steps.pages.application.studentrecord.navigation");
			
			IPortletURL employeeActivityPortlet = fixValidationErrorURL.addPortletURL("steps.pages.application.studentrecord.navigation.employeeactivity");
			employeeActivityPortlet.setParameter("taskConfirmed", "false");
			employeeActivityPortlet.setParameter("renderPortlet", "true");
			employeeActivityPortlet.setParameter("finishURL", finishURL);
			employeeActivityPortlet.setParameter("cancelURL", "steps.pages.application.maintenance.maintainpaymenterrors.validation");
			
			IPortletURL studentTaskPortlet = fixValidationErrorURL.addPortletURL("steps.pages.application.studentrecord.navigation.studenttaskview");
			studentTaskPortlet.setParameter("renderPortlet", "false");
			
			IPortletURL recordLockPortlet = fixValidationErrorURL.addPortletURL("steps.pages.application.studentrecord.navigation.recordlock");
			recordLockPortlet.setParameter("executeLock", "false");
			recordLockPortlet.setParameter("showUpdateButton", "false");
			recordLockPortlet.setParameter("referenceIDType", "STUDENT");
			recordLockPortlet.setParameter("referenceID", this.getStudRefNo());
			
			IPortletURL studNavPortlet = fixValidationErrorURL.addPortletURL("steps.pages.application.studentrecord.navigation.studentnavigation");
			studNavPortlet.setParameter("stud_ref_no", this.getStudRefNo());
			// Set source of request for Student naviagtion bar
			PortalServlet.getCurrentRequest().getSession().setAttribute("source", "PAYMENTVALIDATION");
			
			// Redirect
	    	this.getFacesContext().getExternalContext().redirect(fixValidationErrorURL.toString());
	    	
	    } catch (Exception e) {
	    	log(e);
	    }
	    
		return null;
	}

	/**
	 * removeError() - remove payment error
	 * 
	 * @return null - String 
	 */
	public String removeError() {
	    this.getRemovePaymentErrorPVE().getParameters().getRemovePaymentError().setPayment_error_id_in(this.getPaymentErrorId());
	    this.getRemovePaymentErrorPVE().refresh();
	    this.getRemovePaymentErrorPVE().getParameters().getRemovePaymentError().setPayment_error_id_in("");
	    this.getGetPaymentValidationErrors().refresh();
		return null;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		if (this.isNotAsyncCall()) {
			this.checkForProcessedError();			
			this.getGetPaymentValidationErrors().refresh();
		}
		this.checkShowErrorTable();
	}

	/**
	 * getPaymentErrorId() - get payment error id
	 * 
	 * @return paymentErrorId - String
	 */
	private String getPaymentErrorId() {
		return PortalServlet.getCurrentRequest().getParameter("paymentValidationErrorId");
	}

	/**
	 * getStudRefNo() - get student reference number
	 * 
	 * @return stud_ref_no - String
	 */
	private String getStudRefNo() {
		return PortalServlet.getCurrentRequest().getParameter("stud_ref_no");
	}

	/**
	 * checkShowErrorTable() - check show error table
	 */
	private void checkShowErrorTable() {
		com.webmethods.caf.is.wsclient.steps_ui_finance.paymentvalidationerrors.wsd.getpve_wsd.PaymentValidationError[] pve = this.getGetPaymentValidationErrors().getResult().getPaymentValidationErrors();
		if(pve.length == 1 && (pve[0].getPAY_ERR_ID() == null || pve[0].getPAY_ERR_ID().equals(""))) {
			this.setShowErrorTable(false);
		} else {
			this.setShowErrorTable(true);
		}
	}

	/**
	 * checkForProcessedError() - check for processed error
	 */
	private void checkForProcessedError() {
		try {
			String processedError = this.getPaymentValidationErrors().getProcessedError();
			if(processedError != null && (!processedError.equalsIgnoreCase(""))) {
				this.getRemovePaymentErrorPVE().getParameters().getRemovePaymentError().setPayment_error_id_in(processedError);
				this.getRemovePaymentErrorPVE().refresh();
				this.getPaymentValidationErrors().setProcessedError("");
			}
		} catch (Exception e) {
			log(e);
		}
	}

	/**
	 * createFinishURL() - create finish URL
	 * 
	 * @param payValidationErrorId - String
	 * @return employeeActivityFinishURL -String
	 */
	private String createFinishURL(String payValidationErrorId) {
		String employeeActivityFinishURL =  null;
		try {
			IPortletURL finishURL = createRenderUrl();
			finishURL.clearState();
			finishURL.clearParameters();
			finishURL.setBaseURL("steps.pages.application.maintenance.maintainpaymenterrors.validation");			
			IPortletURL thisPortlet = finishURL.addPortletURL("steps.pages.application.maintenance.maintainpaymenterrors.validation.portlet");
			thisPortlet.setParameter("processedError", payValidationErrorId);
			employeeActivityFinishURL = finishURL.toString();
		} catch (Exception e) {
			log(e);
		}
		return employeeActivityFinishURL;
	}

	/**
	 * This method invokes the CreateErrorTag service with the passed parameters
	 * @param title
	 * @param style
	 * @param message
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTagPVE().getParameters().getCreateErrorTag().setTitle(title);
	    this.getCreateErrorTagPVE().getParameters().getCreateErrorTag().setStyle(style);
	    this.getCreateErrorTagPVE().getParameters().getCreateErrorTag().setMessage(message);
	    this.getCreateErrorTagPVE().refresh();
	}	
	
  /**
   * This utility method returns if the current request is an asynchronous request
   * @return boolean
   */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}
}