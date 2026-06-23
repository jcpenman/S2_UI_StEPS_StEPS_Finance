package com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.IgetStudName_WSD_PortType.getStudName.
 */
public class GetStudName_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4371259517959249920L;

	/**
	 * Default constructor
	 */
	public GetStudName_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.IgetStudName_WSD_PortType.class, // port type proxy class
			"getStudName", // method to invoke
			new String[] { "getStudName", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.getStudName.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudName_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudName_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.getStudNameResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5017948772998984704L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.getStudName getStudName  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.getStudName() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.getStudName getGetStudName() {
			return getStudName;
		}

		public void setGetStudName(com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.getStudName getStudName) {
			this.getStudName = getStudName;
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
	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.getStudNameResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getstudname_wsd.getStudNameResponse)result;
	}
	

		
}