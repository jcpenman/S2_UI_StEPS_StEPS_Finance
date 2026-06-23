package com.webmethods.caf.paymenttransactions;

public class Batch extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String batchReference;
	private java.util.Date processedDate;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setBatchReference("");
    	this.setProcessedDate(null);
    }

	public java.lang.String getBatchReference()  {
		
		return batchReference;
	}

	public void setBatchReference(java.lang.String batchReference)  {
		this.batchReference = batchReference;
	}

	public java.util.Date getProcessedDate()  {
		
		return processedDate;
	}

	public void setProcessedDate(java.util.Date processedDate)  {
		this.processedDate = processedDate;
	};
}