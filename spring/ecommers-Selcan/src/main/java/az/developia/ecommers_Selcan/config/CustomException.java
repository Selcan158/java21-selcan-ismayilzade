package az.developia.ecommers_Selcan.config;

import lombok.Getter;

@Getter
public class CustomException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private String internalMessage;

	private Integer status;
   

	public CustomException(String message, String internalMessage, String type, Integer status) {

		super(message);
		this.internalMessage = internalMessage;
		 
		this.status = status;

	}
 

}
