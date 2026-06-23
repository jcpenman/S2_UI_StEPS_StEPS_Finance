/**
 * 
 */
package com.webmethods.caf.paymenttransactions;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.webmethods.caf.is.wsclient.steps_ui_finance.paymenttransaction.wsd.query_wsd.PaymentTransactionSearchResult;
import com.webmethods.caf.is.wsclient.steps_ui_finance.paymenttransaction.wsd.query_wsd.invokePaymentTransactionQuery;

/**
 * @author John
 *
 */

public class PaymentTransactionsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private java.lang.Boolean isValid;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.ClientSideError clientSideError = null;
	private com.webmethods.caf.paymenttransactions.PaymentTransactions paymentTransactions = null;
	private com.webmethods.caf.paymenttransactions.SearchCriteria searchCriteria = null;
	private com.webmethods.caf.paymenttransactions.SearchResults searchResults = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.flow.sharedmessaging.createerrortag.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.paymenttransaction.wsd.dropdownvalues_wsd.GetDDInfoPT_WSC getDropDownInfoPT = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.paymenttransaction.wsd.query_wsd.InvokePaymentTransactionQuery_WSC invokePaymentTransactionQuery = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.paymenttransaction.wsd.validatesearchparams_wsd.V_WSC validatePaymentSearchParams = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider paymentTransactionsProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider validationMessagesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider paymentMethodsProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider paymentStatusesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider payeeTypesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] SEARCHRESULTS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{CreateErrorTag.endpointAddress}", "http://192.168.186.57:5555/soap/rpc"},
		{"#{CreateErrorTag.authCredentials.requiresAuth}", "true"},
	};

	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PAYEETYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{payeeTypesProvider.rowVariable}", "payeeType"},
		{"#{payeeTypesProvider.valueBinding}", "#{payeeType.value}"},
		{"#{payeeTypesProvider.labelBinding}", "#{payeeType.label}"},
		{"#{payeeTypesProvider.array}", "#{PaymentTransactionsDefaultviewView.getDropDownInfoPT.result.payeeTypeDD}"},
	};
	private static final String[][] PAYMENTSTATUSESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{paymentStatusesProvider.rowVariable}", "paymentStatus"},
		{"#{paymentStatusesProvider.valueBinding}", "#{paymentStatus.value}"},
		{"#{paymentStatusesProvider.labelBinding}", "#{paymentStatus.label}"},
		{"#{paymentStatusesProvider.array}", "#{PaymentTransactionsDefaultviewView.getDropDownInfoPT.result.payeeStatusDD}"},
	};
	private static final String[][] PAYMENTMETHODSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{paymentMethodsProvider.rowVariable}", "paymentMethod"},
		{"#{paymentMethodsProvider.valueBinding}", "#{paymentMethod.value}"},
		{"#{paymentMethodsProvider.labelBinding}", "#{paymentMethod.label}"},
		{"#{paymentMethodsProvider.array}", "#{PaymentTransactionsDefaultviewView.getDropDownInfoPT.result.paymentMethodDD}"},
	};
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{validationMessagesProvider.rowType}", "java.lang.String"},
		{"#{validationMessagesProvider.rowVariable}", "validationMessage"},
		{"#{validationMessagesProvider.rowIdBinding}", "#{validationMessage}"},
		{"#{validationMessagesProvider.array}", "#{PaymentTransactionsDefaultviewView.invokePaymentTransactionQuery.result.validationMessages}"},
	};
	private static final String[][] SEARCHCRITERIA_PROPERTY_BINDINGS = new String[][] {
		{"#{searchCriteria.maxNoOfResults}", "150"},
	};
	private static final String[][] PAYMENTTRANSACTIONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{paymentTransactionsProvider.rowType}", "com.webmethods.caf.paymenttransactions.PaymentTransaction"},
		{"#{paymentTransactionsProvider.rowVariable}", "paymentTransaction"},
		{"#{paymentTransactionsProvider.rowIdBinding}", "#{paymentTransaction.expireWithPageFlow}"},
		{"#{paymentTransactionsProvider.list}", "#{PaymentTransactionsDefaultviewView.searchResults.paymentTransactions}"},
		{"#{paymentTransactionsProvider.autoRefresh}", "false"},
	};
	private static final String[][] GETDROPDOWNINFOPT_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDownInfoPT.authCredentials.requiresAuth}", "true"},
		{"#{getDropDownInfoPT.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.PaymentTransaction.WSD:dropDownValues_WSD"},
		{"#{getDropDownInfoPT.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDownInfoPT.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] INVOKEPAYMENTTRANSACTIONQUERY_PROPERTY_BINDINGS = new String[][] {
		{"#{invokePaymentTransactionQuery.authCredentials.requiresAuth}", "true"},
		{"#{invokePaymentTransactionQuery.autoRefresh}", "false"},
		{"#{invokePaymentTransactionQuery.socketTimeout}", "300000"},
		{"#{invokePaymentTransactionQuery.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.PaymentTransaction.WSD:query_WSD"},
		{"#{invokePaymentTransactionQuery.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{invokePaymentTransactionQuery.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] VALIDATEPAYMENTSEARCHPARAMS_PROPERTY_BINDINGS = new String[][] {
		{"#{validatePaymentSearchParams.authCredentials.requiresAuth}", "true"},
		{"#{validatePaymentSearchParams.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.PaymentTransaction.WSD:validateSearchParams_WSD"},
		{"#{validatePaymentSearchParams.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{validatePaymentSearchParams.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	@Override
	protected void beforeRenderResponse() {		
		super.beforeRenderResponse();
		this.getGetDropDownInfoPT().refresh();
		if (this.isNotAsyncCall()) {
			this.setIsValid(true);
			this.setIsClientSideMessageRequested(false);
		}				
	}

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.resetBeans();
		    this.getInvokePaymentTransactionQuery().getResult().setTransactionCount("0");
		    
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}
		
	/**
	 * getPaymentTransactions() - Gets payment transactions
	 * 
	 * @return paymentTransactions - PaymentTransactions object
	 */
	public com.webmethods.caf.paymenttransactions.PaymentTransactions getPaymentTransactions()  {
		if (paymentTransactions == null) {
		    paymentTransactions = (com.webmethods.caf.paymenttransactions.PaymentTransactions)resolveExpression("#{PaymentTransactions}");
		}
		return paymentTransactions;
	}

	/**
	 * getIsValid() - Get is valid flag
	 * 
	 * @return isValid - Boolean
	 */
	public java.lang.Boolean getIsValid()  {
		
		return isValid;
	}

	/**
	 * setIsValid() - set the is valid flag
	 * 
	 * @param isValid - Boolean
	 */
	public void setIsValid(java.lang.Boolean isValid)  {
		this.isValid = isValid;
	}

	/**
	 * getIsClientSideMessageRequested() - gets is client side message requested flag
	 * 
	 * @return isClientSideMessageRequested - Boolean
	 */
	public java.lang.Boolean getIsClientSideMessageRequested()  {
		
		return isClientSideMessageRequested;
	}

	/**
	 * setIsClientSideMessageRequested() - sets the is client side message requested flag
	 * 
	 * @param isClientSideMessageRequested - Boolean
	 */
	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	/**
	 * getClientSideError() - gets client side error
	 * 
	 * @return clientSideError - ClientSideError object
	 */
	public com.webmethods.caf.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
		    clientSideError = (com.webmethods.caf.ClientSideError)resolveExpression("#{ClientSideError}");
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	/**
	 * getSearchCriteria() - gets search criteria
	 * 
	 * @return searchCriteria - SearchCriteria object
	 */
	public com.webmethods.caf.paymenttransactions.SearchCriteria getSearchCriteria()  {
		if (searchCriteria == null) {
		    searchCriteria = (com.webmethods.caf.paymenttransactions.SearchCriteria)resolveExpression("#{SearchCriteria}");
		}
	
	    resolveDataBinding(SEARCHCRITERIA_PROPERTY_BINDINGS, searchCriteria, "searchCriteria", false, false);
		return searchCriteria;
	}

	/**
	 * getSearchResults() - gets search results
	 * 
	 * @return searchResults - SearchResults object
	 */
	public com.webmethods.caf.paymenttransactions.SearchResults getSearchResults()  {
		if (searchResults == null) {
		    searchResults = (com.webmethods.caf.paymenttransactions.SearchResults)resolveExpression("#{SearchResults}");
		}
	
	    resolveDataBinding(SEARCHRESULTS_PROPERTY_BINDINGS, searchResults, "searchResults", false, false);
		return searchResults;
	}

	/**
	 * getCreateErrorTag() - gets the create error tag WSC 
	 * 
	 * @return createErrorTag - createErrorTag_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_common.flow.sharedmessaging.createerrortag.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.flow.sharedmessaging.createerrortag.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	/**
	 * getGetDropDownInfoPT() - gets drop down info WSC
	 * 
	 * @return getDropDownInfoPT - GetDDInfoPT_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_finance.paymenttransaction.wsd.dropdownvalues_wsd.GetDDInfoPT_WSC getGetDropDownInfoPT()  {
		if (getDropDownInfoPT == null) {
		    getDropDownInfoPT = (com.webmethods.caf.is.wsclient.steps_ui_finance.paymenttransaction.wsd.dropdownvalues_wsd.GetDDInfoPT_WSC)resolveExpression("#{GetDropDownInfoPT}");
		}
	
	    resolveDataBinding(GETDROPDOWNINFOPT_PROPERTY_BINDINGS, getDropDownInfoPT, "getDropDownInfoPT", false, false);
		return getDropDownInfoPT;
	}

	/**
	 * getInvokePaymentTransactionQuery() - gets the invoke query payment transaction query WSC
	 * 
	 * @return invokePaymentTransactionQuery - InvokePaymentTransactionQuery_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_finance.paymenttransaction.wsd.query_wsd.InvokePaymentTransactionQuery_WSC getInvokePaymentTransactionQuery()  {
		if (invokePaymentTransactionQuery == null) {
		    invokePaymentTransactionQuery = (com.webmethods.caf.is.wsclient.steps_ui_finance.paymenttransaction.wsd.query_wsd.InvokePaymentTransactionQuery_WSC)resolveExpression("#{InvokePaymentTransactionQuery}");
		}
	
	    resolveDataBinding(INVOKEPAYMENTTRANSACTIONQUERY_PROPERTY_BINDINGS, invokePaymentTransactionQuery, "invokePaymentTransactionQuery", false, false);
		return invokePaymentTransactionQuery;
	}

	/**
	 * getValidatePaymentSearchParams() - get validate payment search parameters WSC
	 * 
	 * @return validatePaymentSearchParams - V_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_finance.paymenttransaction.wsd.validatesearchparams_wsd.V_WSC getValidatePaymentSearchParams()  {
		if (validatePaymentSearchParams == null) {
		    validatePaymentSearchParams = (com.webmethods.caf.is.wsclient.steps_ui_finance.paymenttransaction.wsd.validatesearchparams_wsd.V_WSC)resolveExpression("#{ValidatePaymentSearchParams}");
		}
	
	    resolveDataBinding(VALIDATEPAYMENTSEARCHPARAMS_PROPERTY_BINDINGS, validatePaymentSearchParams, "validatePaymentSearchParams", false, false);
		return validatePaymentSearchParams;
	}

	/**
	 * Getter method for the control with id='paymentTransactionForm:paymentTransactionsTable'
	 * 
	 * @return paymentTransactionTable - AsyncTable object
	 */
	public com.webmethods.caf.faces.component.table.html.AsyncTable getPaymentTransactionsTable()  {
		return (com.webmethods.caf.faces.component.table.html.AsyncTable)findComponentInRoot("paymentTransactionForm:paymentTransactionsTable");
	}

	/**
	 * getPaymentTransactionsProvider() - get payment transactions provider
	 * 
	 * @return paymentTransactionsProvider - SelectableListTableContentProvider
	 */
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getPaymentTransactionsProvider()  {
		if (paymentTransactionsProvider == null) {
		    paymentTransactionsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{PaymentTransactionsProvider}");
		}
	
	    resolveDataBinding(PAYMENTTRANSACTIONSPROVIDER_PROPERTY_BINDINGS, paymentTransactionsProvider, "paymentTransactionsProvider", false, false);
		return paymentTransactionsProvider;
	}

	/**
	 * getValidationMessagesProvider() - get validation messages provider
	 * 
	 * @return validationMessagesProvider - SelectableListTableContentProvider
	 */
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getValidationMessagesProvider()  {
		if (validationMessagesProvider == null) {
		    validationMessagesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ValidationMessagesProvider}");
		}
	
	    resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}

	/**
	 * getPaymentMethodsProvider() - get payment method provider
	 * 
	 * @return paymentMethodsProvider - BoundPropertiesSelectItemGroupProvider
	 */
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getPaymentMethodsProvider()  {
		if (paymentMethodsProvider == null) {
		    paymentMethodsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{PaymentMethodsProvider}");
		}
	
	    resolveDataBinding(PAYMENTMETHODSPROVIDER_PROPERTY_BINDINGS, paymentMethodsProvider, "paymentMethodsProvider", false, false);
		return paymentMethodsProvider;
	}

	/**
	 * getPaymentStatusesProvider() - get payment statuses provider
	 * 
	 * @return paymentStatusesProvider - BoundPropertiesSelectItemGroupProvider
	 */
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getPaymentStatusesProvider()  {
		if (paymentStatusesProvider == null) {
		    paymentStatusesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{PaymentStatusesProvider}");
		}
	
	    resolveDataBinding(PAYMENTSTATUSESPROVIDER_PROPERTY_BINDINGS, paymentStatusesProvider, "paymentStatusesProvider", false, false);
		return paymentStatusesProvider;
	}

	/**
	 * getPayeeTypesProvider() - get payee types provider
	 * 
	 * @return payeeTypesProvider - BoundPropertiesSelectItemGroupProvider
	 */
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getPayeeTypesProvider()  {
		if (payeeTypesProvider == null) {
		    payeeTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{PayeeTypesProvider}");
		}
	
	    resolveDataBinding(PAYEETYPESPROVIDER_PROPERTY_BINDINGS, payeeTypesProvider, "payeeTypesProvider", false, false);
		return payeeTypesProvider;
	}

	/**
	 * createClientSideError() - create client side error
	 * 
	 * @return null - String
	 */
	public String createClientSideError() {		
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
	    this.setIsClientSideMessageRequested(true);
	    
		return null;
	}

	/**
	 * clear() - clear search criteria
	 * 
	 * @return null - String 
	 */
	public String clear() {
		this.getSearchCriteria().release();
		return null;
	}

	/**
	 * search() - search for payments that match search criteria
	 * 
	 * @return null - String
	 */
	public String search() {
		
		invokePaymentTransactionQuery ptq = this.getInvokePaymentTransactionQuery().getParameters().getInvokePaymentTransactionQuery(); 
	    SearchCriteria sc = this.getSearchCriteria();
	    
	    this.updateSearchCriteria(ptq, sc);	    
    	this.getInvokePaymentTransactionQuery().refresh();    	
    	this.setIsValid(this.getInvokePaymentTransactionQuery().getResult().isIsValid());

    	this.getPaymentTransactionsTable().resetRowCaches();
    	
    	if (this.getInvokePaymentTransactionQuery().getResult().getError_boolean().equals("false")){
		    this.updateSearchResults();		    		
    	}	
    	
    	//this.setIsValid(this.getInvokePaymentTransactionQuery().getResult().isIsValid());
    	
		// Forces search to reset the table to the first ten results of the search
    	this.getPaymentTransactionsTable().setRows(10);
    	this.getPaymentTransactionsTable().setFirst(0);
    	this.getPaymentTransactionsTable().setRowIndex(0);	        	    	
    	
		return null;
	}	

	/**
	 * updateSearchResults() - updates search results 
	 */
	private void updateSearchResults() {
	
		this.getSearchResults().release();		
	    PaymentTransactionSearchResult [] ptsr = this.getInvokePaymentTransactionQuery().getResult().getPaymentTransactionSearchResults();
	    
	    for(PaymentTransactionSearchResult searchResult : ptsr) {
	    	if (searchResult != null) {
		    	PaymentTransaction pt = new PaymentTransaction();
		    	pt.setAmount(searchResult.getAmount());
		    	pt.setBatchReference(searchResult.getBatchReference());
		    	pt.setDateReturned(searchResult.getDateReturned());
		    	pt.setMethod(searchResult.getMethod());
		    	pt.setPaidDate(searchResult.getPaidDate());
		    	pt.setPayeeName(searchResult.getPayeeName());
		    	pt.setPayeePaymentId(searchResult.getPayeePaymentId());
		    	pt.setPayeeReference(searchResult.getPayeeReference());
		    	pt.setPayeeType(searchResult.getPayeeType());
		    	pt.setProcessDate(searchResult.getProcessDate());
		    	pt.setStatus(searchResult.getStatus());
		    	this.getSearchResults().getPaymentTransactions().add(pt);
	    	}
	    }	    
	    	    
	    this.getPaymentTransactionsProvider().refresh(); 
	}

	/**
	 * updateSearchCriteria() - accepts beans and updates search criteria
	 * 
	 * @param ptq - invokePaymentTransactionQuery bean
	 * @param sc - SearchCriteria.java bean
	 */
	private void updateSearchCriteria( invokePaymentTransactionQuery ptq, SearchCriteria sc) {
		ptq.setAmount(sc.getPayment().getAmount());
	    ptq.setBatchReference(sc.getBatch().getBatchReference());
	    ptq.setMethod(sc.getPayment().getMethod());	  
	    ptq.setPayeeName(sc.getPayee().getPayeeName());
	    ptq.setPayeePaymentId(sc.getPayment().getPayeePaymentId());
	    ptq.setPayeeReference(sc.getPayee().getPayeeReference());
	    ptq.setPayeeType(sc.getPayee().getPayeeType());
	    ptq.setStatus(sc.getPayment().getStatus());
	    ptq.setPaidDate(convertDate(sc.getPayment().getPaidDate()));
	    ptq.setProcessedDate(convertDate(sc.getBatch().getProcessedDate()));
	    ptq.setReturnedDate(convertDate(sc.getPayment().getReturnedDate()));	 
	    ptq.setMaxNoOfRecords(this.getSearchCriteria().getMaxNoOfResults());
	    
	}

	/**
	 * convertDate() - converts a date object to a string
	 * 
	 * @param Date - date
	 * @return stringDate - String
	 */
	private String convertDate(Date date) {
		
		String stringDate =  "";
		
		if (date != null) {
			SimpleDateFormat formatDate = new SimpleDateFormat("dd/MM/yyyy"); 		
			stringDate = formatDate.format(date);			
		}
				
		return stringDate;		
	}

	/**
	 * createMessage() - creates a message
	 * 
	 * @param title - String
	 * @param style - String
	 * @param message - String
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().setTitle(title);
	    this.getCreateErrorTag().getParameters().setStyle(style);
	    this.getCreateErrorTag().getParameters().setMessage(message);
	    this.getCreateErrorTag().refresh();
	}

	/**
	 * resetBeans() - resets all beans
	 */
	private void resetBeans() {
		this.getSearchCriteria().release();
		this.getSearchResults().release();
		this.getPaymentTransactionsProvider().refresh();
	}
	
	/**
	 * isNotAsyncCall() - returns isAsync Boolean flag 
	 * 
	 * @return isAsync - Boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();	   
	}	

		
}