package com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.IvalidateAddReceipt_WSD_PortType.validateAddReceipt.
 */
public class ValidateAddReceipt_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1607861490137089024L;

	/**
	 * Default constructor
	 */
	public ValidateAddReceipt_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.IvalidateAddReceipt_WSD_PortType.class, // port type proxy class
			"validateAddReceipt", // method to invoke
			new String[] { "validateAddReceipt", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.validateAddReceipt.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateAddReceipt_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateAddReceipt_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.validateAddReceiptResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4434569475020665856L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.validateAddReceipt validateAddReceipt  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.validateAddReceipt() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.validateAddReceipt getValidateAddReceipt() {
			return validateAddReceipt;
		}

		public void setValidateAddReceipt(com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.validateAddReceipt validateAddReceipt) {
			this.validateAddReceipt = validateAddReceipt;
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
	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.validateAddReceiptResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validateaddreceipt_wsd.validateAddReceiptResponse)result;
	}
	

		
}