package com.test1;

public class FileIntegServiceAccountOwner {
	private Integer accountOwnerId;
	private String templateOwner;
	private boolean activeAccount;
	private Integer typeId;
	private String typeName;
	private String templateStat;
	private Integer templateOrgCode;
	private Integer authorizerCount;
	private String accountCountryCode;
	private Integer accountRegionCode;
	private String accountDefinition;
	private String status;
	private String remarks;

	public FileIntegServiceAccountOwner() {

	}

	public FileIntegServiceAccountOwner(Integer accountOwnerId, String templateOwner, boolean activeAccount,
			Integer typeId, String typeName, String templateStat, Integer templateOrgCode, Integer authorizerCount,
			String accountCountryCode, Integer accountRegionCode, String accountDefinition, String status,
			String remarks) {
		super();
		this.accountOwnerId = accountOwnerId;
		this.templateOwner = templateOwner;
		this.activeAccount = activeAccount;
		this.typeId = typeId;
		this.typeName = typeName;
		this.templateStat = templateStat;
		this.templateOrgCode = templateOrgCode;
		this.authorizerCount = authorizerCount;
		this.accountCountryCode = accountCountryCode;
		this.accountRegionCode = accountRegionCode;
		this.accountDefinition = accountDefinition;
		this.status = status;
		this.remarks = remarks;
	}

	public Integer getAccountOwnerId() {
		return accountOwnerId;
	}

	public void setAccountOwnerId(Integer accountOwnerId) {
		this.accountOwnerId = accountOwnerId;
	}

	public String getTemplateOwner() {
		return templateOwner;
	}

	public void setTemplateOwner(String templateOwner) {
		this.templateOwner = templateOwner;
	}

	public boolean isActiveAccount() {
		return activeAccount;
	}

	public void setActiveAccount(boolean activeAccount) {
		this.activeAccount = activeAccount;
	}

	public Integer getTypeId() {
		return typeId;
	}

	public void setTypeId(Integer typeId) {
		this.typeId = typeId;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public String getTemplateStat() {
		return templateStat;
	}

	public void setTemplateStat(String templateStat) {
		this.templateStat = templateStat;
	}

	public Integer getTemplateOrgCode() {
		return templateOrgCode;
	}

	public void setTemplateOrgCode(Integer templateOrgCode) {
		this.templateOrgCode = templateOrgCode;
	}

	public Integer getAuthorizerCount() {
		return authorizerCount;
	}

	public void setAuthorizerCount(Integer authorizerCount) {
		this.authorizerCount = authorizerCount;
	}

	public String getAccountCountryCode() {
		return accountCountryCode;
	}

	public void setAccountCountryCode(String accountCountryCode) {
		this.accountCountryCode = accountCountryCode;
	}

	public Integer getAccountRegionCode() {
		return accountRegionCode;
	}

	public void setAccountRegionCode(Integer accountRegionCode) {
		this.accountRegionCode = accountRegionCode;
	}

	public String getAccountDefinition() {
		return accountDefinition;
	}

	public void setAccountDefinition(String accountDefinition) {
		this.accountDefinition = accountDefinition;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
