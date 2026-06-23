package com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.IgetPostLockedFlag_WSC_PortType.checkLockFile.
 */
public class CheckLockFile_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2193044147107212288L;

	/**
	 * Default constructor
	 */
	public CheckLockFile_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.IgetPostLockedFlag_WSC_PortType.class, // port type proxy class
			"checkLockFile", // method to invoke
			new String[] { "checkLockFile", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.checkLockFile.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getPostLockedFlag_WSC.wsdl");
		setMapUrls(new String[] { "classpath:getPostLockedFlag_WSC.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.checkLockFileResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4417802407773529088L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.checkLockFile checkLockFile  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.checkLockFile() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.checkLockFile getCheckLockFile() {
			return checkLockFile;
		}

		public void setCheckLockFile(com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.checkLockFile checkLockFile) {
			this.checkLockFile = checkLockFile;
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
	public com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.checkLockFileResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.batchreceipts.wsd.getpostlockedflag_wsc.checkLockFileResponse)result;
	}
	

		
}