package com.test1;

public class FileIntegServiceAccount {
	private Integer apiKey;
	private Integer accountName;
	private String description;
	private String clientId;
	private String clientSecret;
	private String authType;
	private boolean scope;
	private String rotationRequired;
	private String updatedAt;
	private String lastUsedAt;
	private String expiryDate;
	private String createdBy;
	private String cratedAt;
	private String metadata;

	public FileIntegServiceAccount() {

	}

	public FileIntegServiceAccount(Integer apiKey, Integer accountName, String description, String clientId,
			String clientSecret, String authType, boolean scope, String rotationRequired, String updatedAt,
			String lastUsedAt, String expiryDate, String createdBy, String cratedAt, String metadata) {
		super();
		this.apiKey = apiKey;
		this.accountName = accountName;
		this.description = description;
		this.clientId = clientId;
		this.clientSecret = clientSecret;
		this.authType = authType;
		this.scope = scope;
		this.rotationRequired = rotationRequired;
		this.updatedAt = updatedAt;
		this.lastUsedAt = lastUsedAt;
		this.expiryDate = expiryDate;
		this.createdBy = createdBy;
		this.cratedAt = cratedAt;
		this.metadata = metadata;
	}

	public Integer getApiKey() {
		return apiKey;
	}

	public void setApiKey(Integer apiKey) {
		this.apiKey = apiKey;
	}

	public Integer getAccountName() {
		return accountName;
	}

	public void setAccountName(Integer accountName) {
		this.accountName = accountName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getClientSecret() {
		return clientSecret;
	}

	public void setClientSecret(String clientSecret) {
		this.clientSecret = clientSecret;
	}

	public String getAuthType() {
		return authType;
	}

	public void setAuthType(String authType) {
		this.authType = authType;
	}

	public boolean isScope() {
		return scope;
	}

	public void setScope(boolean scope) {
		this.scope = scope;
	}

	public String getRotationRequired() {
		return rotationRequired;
	}

	public void setRotationRequired(String rotationRequired) {
		this.rotationRequired = rotationRequired;
	}

	public String getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(String updatedAt) {
		this.updatedAt = updatedAt;
	}

	public String getLastUsedAt() {
		return lastUsedAt;
	}

	public void setLastUsedAt(String lastUsedAt) {
		this.lastUsedAt = lastUsedAt;
	}

	public String getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCratedAt() {
		return cratedAt;
	}

	public void setCratedAt(String cratedAt) {
		this.cratedAt = cratedAt;
	}

	public String getMetadata() {
		return metadata;
	}

	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}

}
