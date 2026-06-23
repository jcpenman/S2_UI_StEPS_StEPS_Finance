package com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.IpostPaymentFile_WSD_PortType.postPaymentFile.
 */
@ManagedBean(name = "PostPaymentFile")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class PostPaymentFile1 extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4126059749766537216L;

	/**
	 * Default constructor
	 */
	public PostPaymentFile1() {
		super(com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.IpostPaymentFile_WSD_PortType.class, // port type proxy class
			"postPaymentFile", // method to invoke
			new String[] { "postPaymentFile", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.postPaymentFile.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:postPaymentFile_WSD.wsdl");
		setMapUrls(new String[] { "classpath:postPaymentFile_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.postPaymentFileResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 314503252745754624L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.postPaymentFile postPaymentFile  = new  com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.postPaymentFile() ;

		public com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.postPaymentFile getPostPaymentFile() {
			return postPaymentFile;
		}

		public void setPostPaymentFile(com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.postPaymentFile postPaymentFile) {
			this.postPaymentFile = postPaymentFile;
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
	public com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.postPaymentFileResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_finance.pmtfiles.wsd.postpaymentfile_wsd.postPaymentFileResponse)result;
	}
	

		
}