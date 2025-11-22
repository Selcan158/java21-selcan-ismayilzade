package az.developia.TranslateAppSelcan.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class WordAddRequest {

	@NotBlank
	private String text;

	@NotNull
	private Long languageId;

	public WordAddRequest() {
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public Long getLanguageId() {
		return languageId;
	}

	public void setLanguageId(Long languageId) {
		this.languageId = languageId;
	}
}
