/**
 * 
 */
package com.webmethods.caf.receipttransactions;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.ReceiptTransactionSearchResult;
import com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.invokeReceiptTransactionQuery;
import com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.invokeReceiptTransactionQueryResponse;

/**
 * @author John
 *
 */
public class ReceiptTransactionsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.receipttransactions.ReceiptTransactions receiptTransactions = null;
	private com.webmethods.caf.receipttransactions.ReceiptSearchCriteria receiptSearchCriteria = null;
	private com.webmethods.caf.receipttransactions.ReceiptSearchResults receiptSearchResults = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.InvokeReceiptTransactionQuery_WSC invokeReceiptTransactionQuery = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.flow.sharedmessaging.createerrortag.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.dropdownvalues_wsd.GetDDInfoRT_WSC getDropDownInfoRT = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider receiptsPayeeTypesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider receiptStatusesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider receiptMethodsProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider receiptTypesProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider resultsProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider validationMessagesProvider2 = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] RECEIPTSEARCHRESULTS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{CreateErrorTag.endpointAddress}", "http://192.168.186.57:5555/soap/rpc"},
		{"#{CreateErrorTag.authCredentials.requiresAuth}", "true"},
	};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] RECEIPTTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{receiptTypesProvider.rowVariable}", "receiptType"},
		{"#{receiptTypesProvider.valueBinding}", "#{receiptType.value}"},
		{"#{receiptTypesProvider.labelBinding}", "#{receiptType.label}"},
		{"#{receiptTypesProvider.array}", "#{ReceiptTransactionsDefaultviewView.getDropDownInfoRT.result.paymentReturnTypeDD}"},
	};
	private static final String[][] RECEIPTMETHODSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{receiptMethodsProvider.rowVariable}", "receiptMethod"},
		{"#{receiptMethodsProvider.valueBinding}", "#{receiptMethod.value}"},
		{"#{receiptMethodsProvider.labelBinding}", "#{receiptMethod.label}"},
		{"#{receiptMethodsProvider.array}", "#{ReceiptTransactionsDefaultviewView.getDropDownInfoRT.result.paymentMethodDD}"},
	};
	private static final String[][] RECEIPTSTATUSESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{receiptStatusesProvider.rowVariable}", "receiptStatuse"},
		{"#{receiptStatusesProvider.valueBinding}", "#{receiptStatuse.value}"},
		{"#{receiptStatusesProvider.labelBinding}", "#{receiptStatuse.label}"},
		{"#{receiptStatusesProvider.array}", "#{ReceiptTransactionsDefaultviewView.getDropDownInfoRT.result.payeeStatusDD}"},
	};
	private static final String[][] RECEIPTSPAYEETYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{receiptsPayeeTypesProvider.rowVariable}", "payeeType"},
		{"#{receiptsPayeeTypesProvider.valueBinding}", "#{payeeType.value}"},
		{"#{receiptsPayeeTypesProvider.labelBinding}", "#{payeeType.label}"},
		{"#{receiptsPayeeTypesProvider.array}", "#{ReceiptTransactionsDefaultviewView.getDropDownInfoRT.result.payeeTypeDD}"},
	};
	private static final String[][] VALIDATIONMESSAGESPROVIDER2_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider2.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider2.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider2.rowIdBinding}", "#{validationMessage}"},
		{"#{ValidationMessagesProvider2.array}", "#{ReceiptTransactionsDefaultviewView.invokeReceiptTransactionQuery.result.validationMessages}"},
	};
	private static final String[][] RESULTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ResultsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.ReceiptTransactionSearchResult"},
		{"#{ResultsProvider.rowVariable}", "result"},
		{"#{ResultsProvider.rowIdBinding}", "#{result.receiptId}"},
		{"#{ResultsProvider.array}", "#{ReceiptTransactionsDefaultviewView.invokeReceiptTransactionQuery.result.results}"},
	};
	private static final String[][] RECEIPTSEARCHCRITERIA_PROPERTY_BINDINGS = new String[][] {
		{"#{receiptSearchCriteria.maximumNoOfRecords}", "150"},
	};
	private static final String[][] GETDROPDOWNINFORT_PROPERTY_BINDINGS = new String[][] {
		{"#{getDropDownInfoRT.authCredentials.requiresAuth}", "true"},
		{"#{getDropDownInfoRT.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.ReceiptTransaction.WSD:dropDownValues_WSD"},
		{"#{getDropDownInfoRT.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDropDownInfoRT.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] INVOKERECEIPTTRANSACTIONQUERY_PROPERTY_BINDINGS = new String[][] {
		{"#{invokeReceiptTransactionQuery.authCredentials.requiresAuth}", "true"},
		{"#{invokeReceiptTransactionQuery.socketTimeout}", "300000"},
		{"#{invokeReceiptTransactionQuery.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Finance.ReceiptTransaction.WSD:query_WSD"},
		{"#{invokeReceiptTransactionQuery.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{invokeReceiptTransactionQuery.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	@Override
	protected void beforeRenderResponse() {		
		super.beforeRenderResponse();
		if (this.isNotAsyncCall()){
			this.getGetDropDownInfoRT().refresh();
			this.setIsValid(true);
		}
	}

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.resetBeans();
		    this.getInvokeReceiptTransactionQuery().getResult().setTransactionCount("0");
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	/**
	 * getReceiptTransactions() - get receipt transactions
	 * 
	 * @return receiptTransactions - ReceiptTransactions
	 */
	public com.webmethods.caf.receipttransactions.ReceiptTransactions getReceiptTransactions()  {
		if (receiptTransactions == null) {
		    receiptTransactions = (com.webmethods.caf.receipttransactions.ReceiptTransactions)resolveExpression("#{ReceiptTransactions}");
		}
		return receiptTransactions;
	}

	/**
	 * getIsValid() - get is valid flag
	 * 
	 * @return isValid - Boolean
	 */
	public java.lang.Boolean getIsValid()  {		
		return isValid;
	}

	/**
	 * setIsValid() - set is valid flag
	 * 
	 * @param isValid - Boolean
	 */
	public void setIsValid(java.lang.Boolean isValid)  {
		this.isValid = isValid;
	}

	/**
	 * getIsClientSideMessageRequested() - get is client side message requested flag
	 * 
	 * @return isClientSideMessageRequested - Boolean
	 */
	public java.lang.Boolean getIsClientSideMessageRequested()  {
		
		return isClientSideMessageRequested;
	}

	/**
	 * setIsClientSideMessageRequested() - set is client side message requested flag
	 * 
	 * @param isClientSideMessageRequested - Boolean
	 */
	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	/**
	 * getClientSideError() - get client side error
	 * 
	 * @return clientSideError - ClientSideError
	 */
	public com.webmethods.caf.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
		    clientSideError = (com.webmethods.caf.ClientSideError)resolveExpression("#{ClientSideError}");
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	/**
	 * getReceiptSearchCriteria() - get receipt search criteria object
	 * 
	 * @return receiptSearchCriteria - ReceiptSearchCriteria
	 */
	public com.webmethods.caf.receipttransactions.ReceiptSearchCriteria getReceiptSearchCriteria()  {
		if (receiptSearchCriteria == null) {
		    receiptSearchCriteria = (com.webmethods.caf.receipttransactions.ReceiptSearchCriteria)resolveExpression("#{ReceiptSearchCriteria}");
		}
	
	    resolveDataBinding(RECEIPTSEARCHCRITERIA_PROPERTY_BINDINGS, receiptSearchCriteria, "receiptSearchCriteria", false, false);
		return receiptSearchCriteria;
	}

	/**
	 * getReceiptSearchResults() - get receipt search results object
	 * 
	 * @return receiptSearchResults - ReceiptSearchResults
	 */
	public com.webmethods.caf.receipttransactions.ReceiptSearchResults getReceiptSearchResults()  {
		if (receiptSearchResults == null) {
		    receiptSearchResults = (com.webmethods.caf.receipttransactions.ReceiptSearchResults)resolveExpression("#{ReceiptSearchResults}");
		}
	
	    resolveDataBinding(RECEIPTSEARCHRESULTS_PROPERTY_BINDINGS, receiptSearchResults, "receiptSearchResults", false, false);
		return receiptSearchResults;
	}

	/**
	 * getCreateErrorTag() - get create error tag 
	 * 
	 * @return createErrorTag - CreateErrorTag_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_common.flow.sharedmessaging.createerrortag.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.flow.sharedmessaging.createerrortag.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	/**
	 * getGetDropDownInfoRT() - get drop down info 
	 * 
	 * @return getDropDownInfoRT - GetDDInfoRT_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.dropdownvalues_wsd.GetDDInfoRT_WSC getGetDropDownInfoRT()  {
		if (getDropDownInfoRT == null) {
		    getDropDownInfoRT = (com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.dropdownvalues_wsd.GetDDInfoRT_WSC)resolveExpression("#{GetDropDownInfoRT}");
		}
	
	    resolveDataBinding(GETDROPDOWNINFORT_PROPERTY_BINDINGS, getDropDownInfoRT, "getDropDownInfoRT", false, false);
		return getDropDownInfoRT;
	}

	/**
	 * getInvokeReceiptTransactionQuery() - get invoke receipt transaction query WS
	 * 
	 * @return invokeReceiptTransactionQuery - InvokeReceiptTransactionQuery_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.InvokeReceiptTransactionQuery_WSC getInvokeReceiptTransactionQuery()  {
		if (invokeReceiptTransactionQuery == null) {
		    invokeReceiptTransactionQuery = (com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.InvokeReceiptTransactionQuery_WSC)resolveExpression("#{InvokeReceiptTransactionQuery}");
		}
	
	    resolveDataBinding(INVOKERECEIPTTRANSACTIONQUERY_PROPERTY_BINDINGS, invokeReceiptTransactionQuery, "invokeReceiptTransactionQuery", false, false);
		return invokeReceiptTransactionQuery;
	}

	/**
	 * getReceiptsPayeeTypesProvider() - gets the receipts payee types provider
	 * 
	 * @return receiptsPayeeTypesProvider - BoundPropertiesSelectItemGroupProvider
	 */
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReceiptsPayeeTypesProvider()  {
		if (receiptsPayeeTypesProvider == null) {
		    receiptsPayeeTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ReceiptsPayeeTypesProvider}");
		}
	
	    resolveDataBinding(RECEIPTSPAYEETYPESPROVIDER_PROPERTY_BINDINGS, receiptsPayeeTypesProvider, "receiptsPayeeTypesProvider", false, false);
		return receiptsPayeeTypesProvider;
	}

	/**
	 * getReceiptStatusesProvider() - get receipt statuses provider 
	 * 
	 * @return receiptStatusesProvider - BoundPropertiesSelectItemGroupProvider
	 */
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReceiptStatusesProvider()  {
		if (receiptStatusesProvider == null) {
		    receiptStatusesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ReceiptStatusesProvider}");
		}
	
	    resolveDataBinding(RECEIPTSTATUSESPROVIDER_PROPERTY_BINDINGS, receiptStatusesProvider, "receiptStatusesProvider", false, false);
		return receiptStatusesProvider;
	}

	/**
	 * getReceiptMethodsProvider() - get receipt methods provider 
	 * 
	 * @return receiptMethodsProvider - BoundPropertiesSelectItemGroupProvider
	 */
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReceiptMethodsProvider()  {
		if (receiptMethodsProvider == null) {
		    receiptMethodsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ReceiptMethodsProvider}");
		}
	
	    resolveDataBinding(RECEIPTMETHODSPROVIDER_PROPERTY_BINDINGS, receiptMethodsProvider, "receiptMethodsProvider", false, false);
		return receiptMethodsProvider;
	}

	/**
	 * getReceiptTypesProvider() - get receipt types provider
	 * 
	 * @return receiptTypesProvider - BoundPropertiesSelectItemGroupProvider
	 */
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReceiptTypesProvider()  {
		if (receiptTypesProvider == null) {
		    receiptTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ReceiptTypesProvider}");
		}
	
	    resolveDataBinding(RECEIPTTYPESPROVIDER_PROPERTY_BINDINGS, receiptTypesProvider, "receiptTypesProvider", false, false);
		return receiptTypesProvider;
	}

	/**
	 * getValidationMessagesProvider2() - get validation message provider2
	 * 
	 * @return validationMessagesProvider2 - SelectableListTableContentProvider
	 */
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getValidationMessagesProvider2()  {
		if (validationMessagesProvider2 == null) {
		    validationMessagesProvider2 = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ValidationMessagesProvider2}");
		}
	
	    resolveDataBinding(VALIDATIONMESSAGESPROVIDER2_PROPERTY_BINDINGS, validationMessagesProvider2, "validationMessagesProvider2", false, false);
		return validationMessagesProvider2;
	}

	/**
	 * getResultsProvider() - get results provider
	 * 
	 * @return resultsProvider - SelectableListTableContentProvider
	 */
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getResultsProvider()  {
		if (resultsProvider == null) {
		    resultsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ResultsProvider}");
		}
	
	    resolveDataBinding(RESULTSPROVIDER_PROPERTY_BINDINGS, resultsProvider, "resultsProvider", false, false);
		return resultsProvider;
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
	 * clear() - clears the search criteria
	 * 
	 * @return null - String
	 */
	public String clear() {
	    this.getReceiptSearchCriteria().release();
		return null;
	}

	/**
	 * search() - searches for receipt transactions 
	 * 
	 * @return null - String
	 */
	public String search() {

		invokeReceiptTransactionQuery rtq = this.getInvokeReceiptTransactionQuery().getParameters().getInvokeReceiptTransactionQuery(); 
	    ReceiptSearchCriteria sc = this.getReceiptSearchCriteria();
	    
	    this.updateSearchCriteria(rtq, sc);	    	
	    
	    this.getInvokeReceiptTransactionQuery().refresh();
	    		
		invokeReceiptTransactionQueryResponse receiptQueryResponse = this.getInvokeReceiptTransactionQuery().getResult();
			
	    this.updateSearchResults(receiptQueryResponse);
	    
    	this.setIsValid(receiptQueryResponse.isIsValid());
    	
    	
		// Forces search to reset the table to the first ten results of the search
    	this.getReceiptTransactionsTable().setRows(10);
    	this.getReceiptTransactionsTable().setFirst(0);
    	this.getReceiptTransactionsTable().setRowIndex(0);		
	    			
		return null;
	}
	
	/**
	 * updateSearchResults() - update search results
	 * 
	 * @param Rqr - invokeReceiptTransactionQueryResponse
	 */
	private void updateSearchResults(invokeReceiptTransactionQueryResponse Rqr) {
		this.getReceiptSearchResults().release();
		
	    ReceiptTransactionSearchResult [] rtsr = Rqr.getResults();  
	    
	    for(ReceiptTransactionSearchResult searchResult : rtsr) {
	    
	    	ReceiptTransaction rt = new ReceiptTransaction();
	    	if (searchResult != null){
	    		
	    	rt.setAmount(searchResult.getAmount());
	    	rt.setBatchDate(searchResult.getBatchDate());
	    	rt.setBatchReference(searchResult.getReceiptBatchReference());
	    	rt.setDateReceived(searchResult.getReceivedDate());
	    	rt.setLastUpdatedBy(searchResult.getLastUpdatedBy());
	    	rt.setLastUpdatedOn(searchResult.getLastUpdatedOn());
	    	rt.setMethod(searchResult.getMethod());
	    	rt.setPayeeName(searchResult.getPayeeName());
	    	rt.setPayeeReference(searchResult.getPayeeReference());
	    	rt.setPayeeType(searchResult.getPayeeType());
	    	rt.setReceiptId(searchResult.getReceiptId());
	    	rt.setReceiptType(searchResult.getReceiptType());
	    	rt.setStatus(searchResult.getStatus());
	    	this.getReceiptSearchResults().getReceiptTransactions().add(rt);
	    	}
	    }
	    
	    this.getResultsProvider().refresh();	  		   
	    
	}

	/**
	 * updateSearchCriteria() - update search criteria
	 * 
	 * @param rtq - invokeReceiptTransactionQuery
	 * @param sc - ReceiptSearchCriteria
	 */
	private void updateSearchCriteria( com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.invokeReceiptTransactionQuery rtq, com.webmethods.caf.receipttransactions.ReceiptSearchCriteria sc) {

		rtq.setAmount(sc.getReceipt().getAmount());
		rtq.setBatchDate(convertDate(sc.getReceiptBatch().getBatchDate()));
		rtq.setBatchReference(sc.getReceiptBatch().getBatchReference());
		rtq.setDateReceived(convertDate(sc.getReceipt().getDateReceived()));
		rtq.setMethod(sc.getReceipt().getMethod());
		rtq.setPayeeId(sc.getReceiptPayee().getPayeeId());
		rtq.setPayeeName(sc.getReceiptPayee().getPayeeName());
		rtq.setPayeeType(sc.getReceiptPayee().getPayeeType());	
		rtq.setReceiptId(sc.getReceipt().getReceiptId());
		rtq.setStatus(sc.getReceipt().getStatus());
		rtq.setType(sc.getReceipt().getType());	
		rtq.setMaxNoOfRecords(sc.getMaximumNoOfRecords());
		
	}

	/**
	 * convertDate() - convert a date object to a string date
	 * 
	 * @param date - Date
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
	 * resetBeans() - reset all beans
	 */
	private void resetBeans() {
		this.getReceiptSearchCriteria().release();
		this.getReceiptSearchResults().release();
		this.getResultsProvider().refresh();		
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
	 * Getter method for the control with id='defaultForm:ReceiptTransactionsTable'
	 */
	public com.webmethods.caf.faces.component.table.html.AsyncTable getReceiptTransactionsTable()  {
		return (com.webmethods.caf.faces.component.table.html.AsyncTable)findComponentInRoot("defaultForm:ReceiptTransactionsTable");
	}
	
	/**
	 * isNotAsyncCall() - returns isAsync flag 
	 * 
	 * @return isAsync - Boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();	   
	}
	
}