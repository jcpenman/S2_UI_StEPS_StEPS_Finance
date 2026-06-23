package com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.IjobStatus_WSD_PortType.FS_jobStatus.
 */
@ManagedBean(name = "Fs_jobstatus")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Fs_jobstatus1 extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 9176939838346826752L;

	/**
	 * Default constructor
	 */
	public Fs_jobstatus1() {
		super(com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.IjobStatus_WSD_PortType.class, // port type proxy class
			"FS_jobStatus", // method to invoke
			new String[] { "fs_jobstatus", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.FS_jobStatus.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:jobStatus_WSD.wsdl");
		setMapUrls(new String[] { "classpath:jobStatus_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.FS_jobStatusResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7797085614826266624L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.FS_jobStatus fs_jobstatus  = new  com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.FS_jobStatus() ;

		public com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.FS_jobStatus getFs_jobstatus() {
			return fs_jobstatus;
		}

		public void setFs_jobstatus(com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.FS_jobStatus fs_jobstatus) {
			this.fs_jobstatus = fs_jobstatus;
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
	public com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.FS_jobStatusResponse getResult() {
		return (com.webmethods.caf.is.wsclient.saas_utilities.jobrunlog.service.jobstatus_wsd.FS_jobStatusResponse)result;
	}
	

		
}