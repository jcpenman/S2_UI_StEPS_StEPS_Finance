package com.webmethods.caf.receiptbatching;

import com.webmethods.caf.receiptbatching.Payment;

/**
 * Holds a Payment object as a receipt and String as the old amount
 * Represents the Edit Receipt modal box
 * @author John Wynne
 */
public class EditReceipt extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private Payment receipt = new Payment();
	private String oldAmount;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	receipt.reset();
    }

    /**
     * Gets the old amount value
     * @return String - oldAmount
     */
	public String getOldAmount() {
		return oldAmount;
	}

	/**
	 * Sets the old amount
	 * @param String - oldAmount
	 */
	public void setOldAmount(String oldAmount) {
		this.oldAmount = oldAmount;
	}

	/**
	 * Gets the receipt
	 * @return Payment - receipt
	 */
	public Payment getReceipt()  {		
		return receipt;
	}

	/**
	 * sets the receipt 
	 * @param Payment - rec
	 */
	public void setReceipt(Payment rec)  {

		receipt.setAmount(rec.getAmount());
		receipt.setAward_type(rec.getAward_type());
		receipt.setAward_type_value(rec.getAward_type_value());
		receipt.setBatch_date(rec.getBatch_date());
		receipt.setBatch_reference(rec.getBatch_reference());
		receipt.setMethod(rec.getMethod());
		receipt.setMethod_value(rec.getMethod_value());
		receipt.setPayer(rec.getPayer());
		receipt.setPayer_payment_id(rec.getPayer_payment_id());
		receipt.setPayer_ref(rec.getPayer_ref());
		receipt.setPayer_type(rec.getPayer_type());
		receipt.setPayer_value(rec.getPayer_value());
		receipt.setPayment_date(rec.getPayment_date());
		receipt.setReceipt_no(rec.getReceipt_no());
		receipt.setReceipt_type(rec.getReceipt_type());
		receipt.setReceipt_type_value(rec.getReceipt_type_value());		
		
	};
}