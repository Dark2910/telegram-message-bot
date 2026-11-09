package com.eespindola.telegram.bot.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "telegram")
public class TelegramConfig {

  private String token;
  private String chatId;
  private String basePath;
  
  public String getToken() {
	return token;
  }
  
  public void setToken(String token) {
	this.token = token;
  }
  
  public String getChatId() {
	return chatId;
  }
  
  public void setChatId(String chatId) {
	this.chatId = chatId;
  }
  
  public String getBasePath() {
	return basePath;
  }
  
  public void setBasePath(String basePath) {
	this.basePath = basePath;
  }

}
