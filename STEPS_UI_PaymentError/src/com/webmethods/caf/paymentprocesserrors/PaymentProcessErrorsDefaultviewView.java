/**
 * 
 */
package com.webmethods.caf.paymentprocesserrors;

import com.webmethods.caf.is.wsclient.steps_ui_finance.paymentprocesserrors.wsd.getppe_wsd.PaymentProcessError;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */
public class PaymentProcessErrorsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private java.lang.String selectedPayErrId;
	private java.lang.Boolean showErrorTable;
	private java.lang.Boolean isClientSideErrorRequested;
	private com.webmethods.caf.shared.ClientSideError clientSideErrorPPE = null;
	private com.webmethods.caf.paymentprocesserrors.PaymentProcessErrors paymentProcessErrors = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTagPPE_WSC createErrorTagPPE = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.paymentprocesserrors.wsd.getppe_wsd.GetPaymentProcessErrors_WSC getPaymentProcessErrors = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.RemovePaymentErrorPPE_WSC removePaymentErrorPPE = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider paymentProcessErrorsProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLIENTSIDEERRORPPE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PAYMENTPROCESSERRORSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{paymentProcessErrorsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_finance.paymentprocesserrors.wsd.getppe_wsd.PaymentProcessError"},
		{"#{paymentProcessErrorsProvider.rowVariable}", "paymentProcessError"},
		{"#{paymentProcessErrorsProvider.rowIdBinding}", "#{paymentProcessError.PAY_ERR_ID}"},
		{"#{paymentProcessErrorsProvider.array}", "#{PaymentProcessErrorsDefaultviewView.getPaymentProcessErrors.result.paymentProcessErrors}"},
	};
	private static final String[][] CREATEERRORTAGPPE_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTagPPE.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTagPPE.autoRefresh}", "false"},
		{"#{createErrorTagPPE.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTagPPE.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTagPPE.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETPAYMENTPROCESSERRORS_PROPERTY_BINDINGS = new String[][] {
		{"#{getPaymentProcessErrors.authCredentials.requiresAuth}", "true"},
		{"#{getPaymentProcessErrors.autoRefresh}", "false"},
		{"#{getPaymentProcessErrors.useCache}", "false"},
		{"#{getPaymentProcessErrors.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getPaymentProcessErrors.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getPaymentProcessErrors.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.PaymentProcessErrors.WSD:getPPE_WSD"},
	};
	private static final String[][] REMOVEPAYMENTERRORPPE_PROPERTY_BINDINGS = new String[][] {
		{"#{removePaymentErrorPPE.authCredentials.requiresAuth}", "true"},
		{"#{removePaymentErrorPPE.autoRefresh}", "false"},
		{"#{removePaymentErrorPPE.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.Shared.WSD:removePaymentError_WSD"},
		{"#{removePaymentErrorPPE.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{removePaymentErrorPPE.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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
	 * getPaymentProcessErrors() - get payment process errors
	 * 
	 * @return paymentProcessErrors - PaymentProcessErrors
	 */
	public com.webmethods.caf.paymentprocesserrors.PaymentProcessErrors getPaymentProcessErrors()  {
		if (paymentProcessErrors == null) {
		    paymentProcessErrors = (com.webmethods.caf.paymentprocesserrors.PaymentProcessErrors)resolveExpression("#{PaymentProcessErrors}");
		}
		return paymentProcessErrors;
	}

	/**
	 * getClientSideErrorPPE() - get client side error
	 * 
	 * @return clientSideErrorPPE - ClientSideError
	 */
	public com.webmethods.caf.shared.ClientSideError getClientSideErrorPPE()  {
		if (clientSideErrorPPE == null) {
		    clientSideErrorPPE = (com.webmethods.caf.shared.ClientSideError)resolveExpression("#{ClientSideErrorPPE}");
		}
	
	    resolveDataBinding(CLIENTSIDEERRORPPE_PROPERTY_BINDINGS, clientSideErrorPPE, "clientSideErrorPPE", false, false);
		return clientSideErrorPPE;
	}

	/**
	 * getIsClientSideErrorRequested() - get is client side error requested flag
	 * 
	 * @return isClientSideErrorRequested - Boolean
	 */
	public java.lang.Boolean getIsClientSideErrorRequested()  {
		
		return isClientSideErrorRequested;
	}

	/**
	 * setIsClientSideErrorRequested() - set is client side error requested flag
	 * 
	 * @param isClientSideErrorRequested - Boolean
	 */
	public void setIsClientSideErrorRequested(java.lang.Boolean isClientSideErrorRequested)  {
		this.isClientSideErrorRequested = isClientSideErrorRequested;
	}

	/**
	 * getShowErrorTable() - get show error table flag
	 * 
	 * @return showErrorTable - Boolean
	 */
	public java.lang.Boolean getShowErrorTable()  {
		
		return showErrorTable;
	}

	/**
	 * setShowErrorTable() - set show error table flag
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
	 * setSelectedPayErrId() - set selected pay err id
	 * 
	 * @param selectedPayErrId - String
	 */
	public void setSelectedPayErrId(java.lang.String selectedPayErrId)  {
		this.selectedPayErrId = selectedPayErrId;
	}

	/**
	 * getCreateErrorTagPPE() - get create error tag WS
	 * 
	 * @return createErrorTagPPE - CreateErrorTagPPE_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTagPPE_WSC getCreateErrorTagPPE()  {
		if (createErrorTagPPE == null) {
		    createErrorTagPPE = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTagPPE_WSC)resolveExpression("#{CreateErrorTagPPE}");
		}
	
	    resolveDataBinding(CREATEERRORTAGPPE_PROPERTY_BINDINGS, createErrorTagPPE, "createErrorTagPPE", false, false);
		return createErrorTagPPE;
	}

	/**
	 * getGetPaymentProcessErrors() - get payment process errors WS
	 * 
	 * @return getPaymentProcessErrors - GetPaymentProcessErrors_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_finance.paymentprocesserrors.wsd.getppe_wsd.GetPaymentProcessErrors_WSC getGetPaymentProcessErrors()  {
		if (getPaymentProcessErrors == null) {
		    getPaymentProcessErrors = (com.webmethods.caf.is.wsclient.steps_ui_finance.paymentprocesserrors.wsd.getppe_wsd.GetPaymentProcessErrors_WSC)resolveExpression("#{GetPaymentProcessErrors}");
		}
	
	    resolveDataBinding(GETPAYMENTPROCESSERRORS_PROPERTY_BINDINGS, getPaymentProcessErrors, "getPaymentProcessErrors", false, false);
		return getPaymentProcessErrors;
	}

	/**
	 * getRemovePaymentErrorPPE() - get remove payment error WS
	 * 
	 * @return removePaymentErrorPPE - RemovePaymentErrorPPE_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.RemovePaymentErrorPPE_WSC getRemovePaymentErrorPPE()  {
		if (removePaymentErrorPPE == null) {
		    removePaymentErrorPPE = (com.webmethods.caf.is.wsclient.steps_ui_finance.shared.wsd.removepaymenterror_wsd.RemovePaymentErrorPPE_WSC)resolveExpression("#{RemovePaymentErrorPPE}");
		}
	
	    resolveDataBinding(REMOVEPAYMENTERRORPPE_PROPERTY_BINDINGS, removePaymentErrorPPE, "removePaymentErrorPPE", false, false);
		return removePaymentErrorPPE;
	}

	/**
	 * getPaymentProcessErrorsProvider() - get payment process errors provider
	 * 
	 * @return paymentProcessErrorsProvider - SelectableListTableContentProvider
	 */
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getPaymentProcessErrorsProvider()  {
		if (paymentProcessErrorsProvider == null) {
		    paymentProcessErrorsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{PaymentProcessErrorsProvider}");
		}
	
	    resolveDataBinding(PAYMENTPROCESSERRORSPROVIDER_PROPERTY_BINDINGS, paymentProcessErrorsProvider, "paymentProcessErrorsProvider", false, false);
		return paymentProcessErrorsProvider;
	}

	/**
	 * createClientSideError() - create client side error
	 * 
	 * @return null - String
	 */
	public String createClientSideError() {
	    this.createMessage(this.getClientSideErrorPPE().getTitle(), this.getClientSideErrorPPE().getStyle(), this.getClientSideErrorPPE().getMessage());
	    this.setIsClientSideErrorRequested(true);
	
	    
		return null;
	}

	/**
	 * requestRemovePaymentProcessError() - request remove payment process error
	 * 
	 * @return null - String
	 */
	public String requestRemovePaymentProcessError() {
		this.setSelectedPayErrId(this.getPaymentErrorId());

		return null;
	}

	/**
	 * removePaymentProcessError() - remove payment process error
	 * 
	 * @return null - String
	 */
	public String removePaymentProcessError() {
		this.getRemovePaymentErrorPPE().getParameters().getRemovePaymentError().setPayment_error_id_in(this.getSelectedPayErrId());
	    this.getRemovePaymentErrorPPE().refresh();
	    this.getGetPaymentProcessErrors().refresh();
	    this.setSelectedPayErrId(null);
		return null;
	}

	/**
	 * refreshProcessErrors() - refreshes process errors
	 * 
	 * @return null - String
	 */
	public String refreshProcessErrors() {
		this.getGetPaymentProcessErrors().refresh();
		this.getPaymentProcessErrorsProvider().refresh();
		this.checkShowErrorTable();
		return null;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();

		if (this.isNotAsyncCall()) {
			this.getGetPaymentProcessErrors().refresh();
			this.getPaymentProcessErrorsProvider().refresh();			
		} 
		this.checkShowErrorTable();
	}

	/**
	 * checkShowErrorTable() - check show error table
	 */
	private void checkShowErrorTable() {
		
		PaymentProcessError[] ppe = this.getGetPaymentProcessErrors().getResult().getPaymentProcessErrors();		
		log("PPE Length=----"+ppe[0]);
		if (ppe.length > 0 && ppe[0]!=null && (ppe[0].getPAY_ERR_ID() != null)) {
			this.setShowErrorTable(true);
		} else {
			this.setShowErrorTable(false);
		}			
	}

	/**
	 * getPaymentErrorId() - gets payment error id
	 * 
	 * @return paymentErrorId - String
	 */
	private String getPaymentErrorId() {
		return PortalServlet.getCurrentRequest().getParameter("paymentProcessErrorId");
	}

	/**
	 * This method invokes the CreateErrorTag service with the passed parameters
	 * @param title
	 * @param style
	 * @param message
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTagPPE().getParameters().getCreateErrorTag().setTitle(title);
	    this.getCreateErrorTagPPE().getParameters().getCreateErrorTag().setStyle(style);
	    this.getCreateErrorTagPPE().getParameters().getCreateErrorTag().setMessage(message);
	    this.getCreateErrorTagPPE().refresh();
	}
	 
	/**
	* This utility method returns if the current request is an asynchronous request
	* @return boolean
	*/	
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}
 
}