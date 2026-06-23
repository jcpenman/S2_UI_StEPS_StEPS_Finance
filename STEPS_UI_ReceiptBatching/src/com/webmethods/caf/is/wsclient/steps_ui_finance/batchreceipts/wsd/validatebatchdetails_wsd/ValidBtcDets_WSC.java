package com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.IvalidateBatchDetails_WSD_PortType.validateBatchDetails.
 */
public class ValidBtcDets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4327721315805894656L;

	/**
	 * Default constructor
	 */
	public ValidBtcDets_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.IvalidateBatchDetails_WSD_PortType.class, // port type proxy class
			"validateBatchDetails", // method to invoke
			new String[] { "validateBatchDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.validateBatchDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateBatchDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateBatchDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.validateBatchDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7413009991213385728L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.validateBatchDetails validateBatchDetails  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.validateBatchDetails() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.validateBatchDetails getValidateBatchDetails() {
			return validateBatchDetails;
		}

		public void setValidateBatchDetails(com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.validateBatchDetails validateBatchDetails) {
			this.validateBatchDetails = validateBatchDetails;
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
	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.validateBatchDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.validatebatchdetails_wsd.validateBatchDetailsResponse)result;
	}
	

		
}