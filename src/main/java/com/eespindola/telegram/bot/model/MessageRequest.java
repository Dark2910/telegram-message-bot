package com.eespindola.telegram.bot.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class MessageRequest {

  @NotBlank(message = "Mensaje vacio")
  private String message;

  public String getMessage() {
	return message;
  }

  public void setMessage(String message) {
	this.message = message;
  }

}
