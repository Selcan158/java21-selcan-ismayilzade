package az.developia.TranslateAppSelcan.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TranslationRequest {

	@NotNull
	private Long wordId;

	@NotNull
	private Long targetLanguageId;

	@NotBlank
	private String translatedText;

	public TranslationRequest() {
	}

	public Long getWordId() {
		return wordId;
	}

	public void setWordId(Long wordId) {
		this.wordId = wordId;
	}

	public Long getTargetLanguageId() {
		return targetLanguageId;
	}

	public void setTargetLanguageId(Long targetLanguageId) {
		this.targetLanguageId = targetLanguageId;
	}

	public String getTranslatedText() {
		return translatedText;
	}

	public void setTranslatedText(String translatedText) {
		this.translatedText = translatedText;
	}
}
