package com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.Iquery_WSD_PortType.invokeReceiptTransactionQuery.
 */
public class InvokeReceiptTransactionQuery_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6626118023180665856L;

	/**
	 * Default constructor
	 */
	public InvokeReceiptTransactionQuery_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.Iquery_WSD_PortType.class, // port type proxy class
			"invokeReceiptTransactionQuery", // method to invoke
			new String[] { "invokeReceiptTransactionQuery", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.invokeReceiptTransactionQuery.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:query_WSD.wsdl");
		setMapUrls(new String[] { "classpath:query_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.invokeReceiptTransactionQueryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2444132416632421376L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.invokeReceiptTransactionQuery invokeReceiptTransactionQuery  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.invokeReceiptTransactionQuery() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.invokeReceiptTransactionQuery getInvokeReceiptTransactionQuery() {
			return invokeReceiptTransactionQuery;
		}

		public void setInvokeReceiptTransactionQuery(com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.invokeReceiptTransactionQuery invokeReceiptTransactionQuery) {
			this.invokeReceiptTransactionQuery = invokeReceiptTransactionQuery;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.invokeReceiptTransactionQueryResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.receipttransaction.wsd.query_wsd.invokeReceiptTransactionQueryResponse)result;
	}
	

		
}