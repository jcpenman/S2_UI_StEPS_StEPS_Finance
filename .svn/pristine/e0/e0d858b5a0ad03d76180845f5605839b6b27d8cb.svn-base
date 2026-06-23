package com.webmethods.caf.paymenttransactions;

public class Payment extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String payeePaymentId;
	private java.lang.String amount;
	private java.lang.String method;
 	private java.util.Date paidDate;
 	private java.util.Date returnedDate;	
	private java.lang.String status;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setAmount("");
    	this.setMethod("");
    	this.setPaidDate(null);
    	this.setPayeePaymentId("");
    	this.setReturnedDate(null);
    	this.setStatus("");
    }

	public java.lang.String getPayeePaymentId()  {
		
		return payeePaymentId;
	}

	public void setPayeePaymentId(java.lang.String payeePaymentId)  {
		this.payeePaymentId = payeePaymentId;
	}

	public java.lang.String getAmount()  {
		
		return amount;
	}

	public void setAmount(java.lang.String amount)  {
		this.amount = amount;
	}

	public java.lang.String getMethod()  {
		
		return method;
	}

	public void setMethod(java.lang.String method)  {
		this.method = method;
	}

	public java.util.Date getPaidDate()  {
		
		return paidDate;
	}

	public void setPaidDate(java.util.Date paidDate)  {
		this.paidDate = paidDate;
	}

	public java.util.Date getReturnedDate()  {
		
		return returnedDate;
	}

	public void setReturnedDate(java.util.Date returnedDate)  {
		this.returnedDate = returnedDate;
	}

	public java.lang.String getStatus()  {
		
		return status;
	}

	public void setStatus(java.lang.String status)  {
		this.status = status;
	};
}