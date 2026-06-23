package com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.IsearchPayments_WSD_PortType.getPayments.
 */
public class GetPayments_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5189165035181143040L;

	/**
	 * Default constructor
	 */
	public GetPayments_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.IsearchPayments_WSD_PortType.class, // port type proxy class
			"getPayments", // method to invoke
			new String[] { "getPayments", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.getPayments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:searchPayments_WSD.wsdl");
		setMapUrls(new String[] { "classpath:searchPayments_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.getPaymentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7002559140776717312L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.getPayments getPayments  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.getPayments() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.getPayments getGetPayments() {
			return getPayments;
		}

		public void setGetPayments(com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.getPayments getPayments) {
			this.getPayments = getPayments;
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
	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.getPaymentsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.searchpayments_wsd.getPaymentsResponse)result;
	}
	

		
}