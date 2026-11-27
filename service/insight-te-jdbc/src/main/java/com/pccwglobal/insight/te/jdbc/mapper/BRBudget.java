package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class BRBudget implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.SalesProjectID")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String salesProjectID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectNum")
    @Size(min = 0, max = 32 , message = "length must be between {min} and {max}")
    private String projectNum;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectName")
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String projectName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.Description")
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String description;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.Justification")
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String justification;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ImpactDesc")
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String impactDesc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectTargetRFS")
    private Date projectTargetRFS;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.RequestedCapEx")
    private BigDecimal requestedCapEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ApprovedCapEx")
    private BigDecimal approvedCapEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.SpentCapEx")
    private BigDecimal spentCapEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.AllocatedCapEx")
    private BigDecimal allocatedCapEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.RequestedOpEx")
    private BigDecimal requestedOpEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ApprovedOpEx")
    private BigDecimal approvedOpEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.SpentOpEx")
    private BigDecimal spentOpEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.AllocatedOpEx")
    private BigDecimal allocatedOpEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.CurrentStep")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer currentStep;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.BRStatus")
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String BRStatus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectManager")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String projectManager;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectInitiator")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String projectInitiator;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectSponsor")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String projectSponsor;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.CreateUser")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String createUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.CreateDate")
    private Date createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.LastUpdUser")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String lastUpdUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.LastUpdDate")
    private Date lastUpdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.OriginalBRNo")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer originalBRNo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.OTNo")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer OTNo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ContinueFlag")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer continueFlag;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.MasterBR")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer masterBR;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.UrgentFlag")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer urgentFlag;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.isEGGenerated")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer isEGGenerated;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.EGGeneratedUser")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String EGGeneratedUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.EGGeneratedDate")
    private Date EGGeneratedDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.PriorityJustification")
    @Size(min = 0, max = 65535 , message = "length must be between {min} and {max}")
    private String priorityJustification;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.SalesProjectID")
    public String getSalesProjectID() {
        return salesProjectID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withSalesProjectID(String salesProjectID) {
        this.setSalesProjectID(salesProjectID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.SalesProjectID")
    public void setSalesProjectID(String salesProjectID) {
        this.salesProjectID = salesProjectID == null ? null : salesProjectID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectNum")
    public String getProjectNum() {
        return projectNum;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withProjectNum(String projectNum) {
        this.setProjectNum(projectNum);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectNum")
    public void setProjectNum(String projectNum) {
        this.projectNum = projectNum == null ? null : projectNum.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectName")
    public String getProjectName() {
        return projectName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withProjectName(String projectName) {
        this.setProjectName(projectName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectName")
    public void setProjectName(String projectName) {
        this.projectName = projectName == null ? null : projectName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.Description")
    public String getDescription() {
        return description;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withDescription(String description) {
        this.setDescription(description);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.Description")
    public void setDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.Justification")
    public String getJustification() {
        return justification;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withJustification(String justification) {
        this.setJustification(justification);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.Justification")
    public void setJustification(String justification) {
        this.justification = justification == null ? null : justification.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ImpactDesc")
    public String getImpactDesc() {
        return impactDesc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withImpactDesc(String impactDesc) {
        this.setImpactDesc(impactDesc);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ImpactDesc")
    public void setImpactDesc(String impactDesc) {
        this.impactDesc = impactDesc == null ? null : impactDesc.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectTargetRFS")
    public Date getProjectTargetRFS() {
        return projectTargetRFS;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withProjectTargetRFS(Date projectTargetRFS) {
        this.setProjectTargetRFS(projectTargetRFS);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectTargetRFS")
    public void setProjectTargetRFS(Date projectTargetRFS) {
        this.projectTargetRFS = projectTargetRFS;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.RequestedCapEx")
    public BigDecimal getRequestedCapEx() {
        return requestedCapEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withRequestedCapEx(BigDecimal requestedCapEx) {
        this.setRequestedCapEx(requestedCapEx);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.RequestedCapEx")
    public void setRequestedCapEx(BigDecimal requestedCapEx) {
        this.requestedCapEx = requestedCapEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ApprovedCapEx")
    public BigDecimal getApprovedCapEx() {
        return approvedCapEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withApprovedCapEx(BigDecimal approvedCapEx) {
        this.setApprovedCapEx(approvedCapEx);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ApprovedCapEx")
    public void setApprovedCapEx(BigDecimal approvedCapEx) {
        this.approvedCapEx = approvedCapEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.SpentCapEx")
    public BigDecimal getSpentCapEx() {
        return spentCapEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withSpentCapEx(BigDecimal spentCapEx) {
        this.setSpentCapEx(spentCapEx);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.SpentCapEx")
    public void setSpentCapEx(BigDecimal spentCapEx) {
        this.spentCapEx = spentCapEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.AllocatedCapEx")
    public BigDecimal getAllocatedCapEx() {
        return allocatedCapEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withAllocatedCapEx(BigDecimal allocatedCapEx) {
        this.setAllocatedCapEx(allocatedCapEx);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.AllocatedCapEx")
    public void setAllocatedCapEx(BigDecimal allocatedCapEx) {
        this.allocatedCapEx = allocatedCapEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.RequestedOpEx")
    public BigDecimal getRequestedOpEx() {
        return requestedOpEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withRequestedOpEx(BigDecimal requestedOpEx) {
        this.setRequestedOpEx(requestedOpEx);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.RequestedOpEx")
    public void setRequestedOpEx(BigDecimal requestedOpEx) {
        this.requestedOpEx = requestedOpEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ApprovedOpEx")
    public BigDecimal getApprovedOpEx() {
        return approvedOpEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withApprovedOpEx(BigDecimal approvedOpEx) {
        this.setApprovedOpEx(approvedOpEx);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ApprovedOpEx")
    public void setApprovedOpEx(BigDecimal approvedOpEx) {
        this.approvedOpEx = approvedOpEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.SpentOpEx")
    public BigDecimal getSpentOpEx() {
        return spentOpEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withSpentOpEx(BigDecimal spentOpEx) {
        this.setSpentOpEx(spentOpEx);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.SpentOpEx")
    public void setSpentOpEx(BigDecimal spentOpEx) {
        this.spentOpEx = spentOpEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.AllocatedOpEx")
    public BigDecimal getAllocatedOpEx() {
        return allocatedOpEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withAllocatedOpEx(BigDecimal allocatedOpEx) {
        this.setAllocatedOpEx(allocatedOpEx);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.AllocatedOpEx")
    public void setAllocatedOpEx(BigDecimal allocatedOpEx) {
        this.allocatedOpEx = allocatedOpEx;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.CurrentStep")
    public Integer getCurrentStep() {
        return currentStep;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withCurrentStep(Integer currentStep) {
        this.setCurrentStep(currentStep);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.CurrentStep")
    public void setCurrentStep(Integer currentStep) {
        this.currentStep = currentStep;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.BRStatus")
    public String getBRStatus() {
        return BRStatus;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withBRStatus(String BRStatus) {
        this.setBRStatus(BRStatus);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.BRStatus")
    public void setBRStatus(String BRStatus) {
        this.BRStatus = BRStatus == null ? null : BRStatus.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectManager")
    public String getProjectManager() {
        return projectManager;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withProjectManager(String projectManager) {
        this.setProjectManager(projectManager);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectManager")
    public void setProjectManager(String projectManager) {
        this.projectManager = projectManager == null ? null : projectManager.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectInitiator")
    public String getProjectInitiator() {
        return projectInitiator;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withProjectInitiator(String projectInitiator) {
        this.setProjectInitiator(projectInitiator);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectInitiator")
    public void setProjectInitiator(String projectInitiator) {
        this.projectInitiator = projectInitiator == null ? null : projectInitiator.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectSponsor")
    public String getProjectSponsor() {
        return projectSponsor;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withProjectSponsor(String projectSponsor) {
        this.setProjectSponsor(projectSponsor);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectSponsor")
    public void setProjectSponsor(String projectSponsor) {
        this.projectSponsor = projectSponsor == null ? null : projectSponsor.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.CreateUser")
    public String getCreateUser() {
        return createUser;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withCreateUser(String createUser) {
        this.setCreateUser(createUser);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.CreateUser")
    public void setCreateUser(String createUser) {
        this.createUser = createUser == null ? null : createUser.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.CreateDate")
    public Date getCreateDate() {
        return createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withCreateDate(Date createDate) {
        this.setCreateDate(createDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.CreateDate")
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.LastUpdUser")
    public String getLastUpdUser() {
        return lastUpdUser;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withLastUpdUser(String lastUpdUser) {
        this.setLastUpdUser(lastUpdUser);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.LastUpdUser")
    public void setLastUpdUser(String lastUpdUser) {
        this.lastUpdUser = lastUpdUser == null ? null : lastUpdUser.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.LastUpdDate")
    public Date getLastUpdDate() {
        return lastUpdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withLastUpdDate(Date lastUpdDate) {
        this.setLastUpdDate(lastUpdDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.LastUpdDate")
    public void setLastUpdDate(Date lastUpdDate) {
        this.lastUpdDate = lastUpdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.OriginalBRNo")
    public Integer getOriginalBRNo() {
        return originalBRNo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withOriginalBRNo(Integer originalBRNo) {
        this.setOriginalBRNo(originalBRNo);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.OriginalBRNo")
    public void setOriginalBRNo(Integer originalBRNo) {
        this.originalBRNo = originalBRNo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.OTNo")
    public Integer getOTNo() {
        return OTNo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withOTNo(Integer OTNo) {
        this.setOTNo(OTNo);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.OTNo")
    public void setOTNo(Integer OTNo) {
        this.OTNo = OTNo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ContinueFlag")
    public Integer getContinueFlag() {
        return continueFlag;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withContinueFlag(Integer continueFlag) {
        this.setContinueFlag(continueFlag);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ContinueFlag")
    public void setContinueFlag(Integer continueFlag) {
        this.continueFlag = continueFlag;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.MasterBR")
    public Integer getMasterBR() {
        return masterBR;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withMasterBR(Integer masterBR) {
        this.setMasterBR(masterBR);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.MasterBR")
    public void setMasterBR(Integer masterBR) {
        this.masterBR = masterBR;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.UrgentFlag")
    public Integer getUrgentFlag() {
        return urgentFlag;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withUrgentFlag(Integer urgentFlag) {
        this.setUrgentFlag(urgentFlag);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.UrgentFlag")
    public void setUrgentFlag(Integer urgentFlag) {
        this.urgentFlag = urgentFlag;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.isEGGenerated")
    public Integer getIsEGGenerated() {
        return isEGGenerated;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withIsEGGenerated(Integer isEGGenerated) {
        this.setIsEGGenerated(isEGGenerated);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.isEGGenerated")
    public void setIsEGGenerated(Integer isEGGenerated) {
        this.isEGGenerated = isEGGenerated;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.EGGeneratedUser")
    public String getEGGeneratedUser() {
        return EGGeneratedUser;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withEGGeneratedUser(String EGGeneratedUser) {
        this.setEGGeneratedUser(EGGeneratedUser);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.EGGeneratedUser")
    public void setEGGeneratedUser(String EGGeneratedUser) {
        this.EGGeneratedUser = EGGeneratedUser == null ? null : EGGeneratedUser.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.EGGeneratedDate")
    public Date getEGGeneratedDate() {
        return EGGeneratedDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withEGGeneratedDate(Date EGGeneratedDate) {
        this.setEGGeneratedDate(EGGeneratedDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.EGGeneratedDate")
    public void setEGGeneratedDate(Date EGGeneratedDate) {
        this.EGGeneratedDate = EGGeneratedDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.PriorityJustification")
    public String getPriorityJustification() {
        return priorityJustification;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public BRBudget withPriorityJustification(String priorityJustification) {
        this.setPriorityJustification(priorityJustification);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.PriorityJustification")
    public void setPriorityJustification(String priorityJustification) {
        this.priorityJustification = priorityJustification == null ? null : priorityJustification.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        BRBudget other = (BRBudget) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getSalesProjectID() == null ? other.getSalesProjectID() == null : this.getSalesProjectID().equals(other.getSalesProjectID()))
            && (this.getProjectNum() == null ? other.getProjectNum() == null : this.getProjectNum().equals(other.getProjectNum()))
            && (this.getProjectName() == null ? other.getProjectName() == null : this.getProjectName().equals(other.getProjectName()))
            && (this.getDescription() == null ? other.getDescription() == null : this.getDescription().equals(other.getDescription()))
            && (this.getJustification() == null ? other.getJustification() == null : this.getJustification().equals(other.getJustification()))
            && (this.getImpactDesc() == null ? other.getImpactDesc() == null : this.getImpactDesc().equals(other.getImpactDesc()))
            && (this.getProjectTargetRFS() == null ? other.getProjectTargetRFS() == null : this.getProjectTargetRFS().equals(other.getProjectTargetRFS()))
            && (this.getRequestedCapEx() == null ? other.getRequestedCapEx() == null : this.getRequestedCapEx().equals(other.getRequestedCapEx()))
            && (this.getApprovedCapEx() == null ? other.getApprovedCapEx() == null : this.getApprovedCapEx().equals(other.getApprovedCapEx()))
            && (this.getSpentCapEx() == null ? other.getSpentCapEx() == null : this.getSpentCapEx().equals(other.getSpentCapEx()))
            && (this.getAllocatedCapEx() == null ? other.getAllocatedCapEx() == null : this.getAllocatedCapEx().equals(other.getAllocatedCapEx()))
            && (this.getRequestedOpEx() == null ? other.getRequestedOpEx() == null : this.getRequestedOpEx().equals(other.getRequestedOpEx()))
            && (this.getApprovedOpEx() == null ? other.getApprovedOpEx() == null : this.getApprovedOpEx().equals(other.getApprovedOpEx()))
            && (this.getSpentOpEx() == null ? other.getSpentOpEx() == null : this.getSpentOpEx().equals(other.getSpentOpEx()))
            && (this.getAllocatedOpEx() == null ? other.getAllocatedOpEx() == null : this.getAllocatedOpEx().equals(other.getAllocatedOpEx()))
            && (this.getCurrentStep() == null ? other.getCurrentStep() == null : this.getCurrentStep().equals(other.getCurrentStep()))
            && (this.getBRStatus() == null ? other.getBRStatus() == null : this.getBRStatus().equals(other.getBRStatus()))
            && (this.getProjectManager() == null ? other.getProjectManager() == null : this.getProjectManager().equals(other.getProjectManager()))
            && (this.getProjectInitiator() == null ? other.getProjectInitiator() == null : this.getProjectInitiator().equals(other.getProjectInitiator()))
            && (this.getProjectSponsor() == null ? other.getProjectSponsor() == null : this.getProjectSponsor().equals(other.getProjectSponsor()))
            && (this.getCreateUser() == null ? other.getCreateUser() == null : this.getCreateUser().equals(other.getCreateUser()))
            && (this.getCreateDate() == null ? other.getCreateDate() == null : this.getCreateDate().equals(other.getCreateDate()))
            && (this.getLastUpdUser() == null ? other.getLastUpdUser() == null : this.getLastUpdUser().equals(other.getLastUpdUser()))
            && (this.getLastUpdDate() == null ? other.getLastUpdDate() == null : this.getLastUpdDate().equals(other.getLastUpdDate()))
            && (this.getOriginalBRNo() == null ? other.getOriginalBRNo() == null : this.getOriginalBRNo().equals(other.getOriginalBRNo()))
            && (this.getOTNo() == null ? other.getOTNo() == null : this.getOTNo().equals(other.getOTNo()))
            && (this.getContinueFlag() == null ? other.getContinueFlag() == null : this.getContinueFlag().equals(other.getContinueFlag()))
            && (this.getMasterBR() == null ? other.getMasterBR() == null : this.getMasterBR().equals(other.getMasterBR()))
            && (this.getUrgentFlag() == null ? other.getUrgentFlag() == null : this.getUrgentFlag().equals(other.getUrgentFlag()))
            && (this.getIsEGGenerated() == null ? other.getIsEGGenerated() == null : this.getIsEGGenerated().equals(other.getIsEGGenerated()))
            && (this.getEGGeneratedUser() == null ? other.getEGGeneratedUser() == null : this.getEGGeneratedUser().equals(other.getEGGeneratedUser()))
            && (this.getEGGeneratedDate() == null ? other.getEGGeneratedDate() == null : this.getEGGeneratedDate().equals(other.getEGGeneratedDate()))
            && (this.getPriorityJustification() == null ? other.getPriorityJustification() == null : this.getPriorityJustification().equals(other.getPriorityJustification()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getSalesProjectID() == null) ? 0 : getSalesProjectID().hashCode());
        result = prime * result + ((getProjectNum() == null) ? 0 : getProjectNum().hashCode());
        result = prime * result + ((getProjectName() == null) ? 0 : getProjectName().hashCode());
        result = prime * result + ((getDescription() == null) ? 0 : getDescription().hashCode());
        result = prime * result + ((getJustification() == null) ? 0 : getJustification().hashCode());
        result = prime * result + ((getImpactDesc() == null) ? 0 : getImpactDesc().hashCode());
        result = prime * result + ((getProjectTargetRFS() == null) ? 0 : getProjectTargetRFS().hashCode());
        result = prime * result + ((getRequestedCapEx() == null) ? 0 : getRequestedCapEx().hashCode());
        result = prime * result + ((getApprovedCapEx() == null) ? 0 : getApprovedCapEx().hashCode());
        result = prime * result + ((getSpentCapEx() == null) ? 0 : getSpentCapEx().hashCode());
        result = prime * result + ((getAllocatedCapEx() == null) ? 0 : getAllocatedCapEx().hashCode());
        result = prime * result + ((getRequestedOpEx() == null) ? 0 : getRequestedOpEx().hashCode());
        result = prime * result + ((getApprovedOpEx() == null) ? 0 : getApprovedOpEx().hashCode());
        result = prime * result + ((getSpentOpEx() == null) ? 0 : getSpentOpEx().hashCode());
        result = prime * result + ((getAllocatedOpEx() == null) ? 0 : getAllocatedOpEx().hashCode());
        result = prime * result + ((getCurrentStep() == null) ? 0 : getCurrentStep().hashCode());
        result = prime * result + ((getBRStatus() == null) ? 0 : getBRStatus().hashCode());
        result = prime * result + ((getProjectManager() == null) ? 0 : getProjectManager().hashCode());
        result = prime * result + ((getProjectInitiator() == null) ? 0 : getProjectInitiator().hashCode());
        result = prime * result + ((getProjectSponsor() == null) ? 0 : getProjectSponsor().hashCode());
        result = prime * result + ((getCreateUser() == null) ? 0 : getCreateUser().hashCode());
        result = prime * result + ((getCreateDate() == null) ? 0 : getCreateDate().hashCode());
        result = prime * result + ((getLastUpdUser() == null) ? 0 : getLastUpdUser().hashCode());
        result = prime * result + ((getLastUpdDate() == null) ? 0 : getLastUpdDate().hashCode());
        result = prime * result + ((getOriginalBRNo() == null) ? 0 : getOriginalBRNo().hashCode());
        result = prime * result + ((getOTNo() == null) ? 0 : getOTNo().hashCode());
        result = prime * result + ((getContinueFlag() == null) ? 0 : getContinueFlag().hashCode());
        result = prime * result + ((getMasterBR() == null) ? 0 : getMasterBR().hashCode());
        result = prime * result + ((getUrgentFlag() == null) ? 0 : getUrgentFlag().hashCode());
        result = prime * result + ((getIsEGGenerated() == null) ? 0 : getIsEGGenerated().hashCode());
        result = prime * result + ((getEGGeneratedUser() == null) ? 0 : getEGGeneratedUser().hashCode());
        result = prime * result + ((getEGGeneratedDate() == null) ? 0 : getEGGeneratedDate().hashCode());
        result = prime * result + ((getPriorityJustification() == null) ? 0 : getPriorityJustification().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", salesProjectID=").append(salesProjectID);
        sb.append(", projectNum=").append(projectNum);
        sb.append(", projectName=").append(projectName);
        sb.append(", description=").append(description);
        sb.append(", justification=").append(justification);
        sb.append(", impactDesc=").append(impactDesc);
        sb.append(", projectTargetRFS=").append(projectTargetRFS);
        sb.append(", requestedCapEx=").append(requestedCapEx);
        sb.append(", approvedCapEx=").append(approvedCapEx);
        sb.append(", spentCapEx=").append(spentCapEx);
        sb.append(", allocatedCapEx=").append(allocatedCapEx);
        sb.append(", requestedOpEx=").append(requestedOpEx);
        sb.append(", approvedOpEx=").append(approvedOpEx);
        sb.append(", spentOpEx=").append(spentOpEx);
        sb.append(", allocatedOpEx=").append(allocatedOpEx);
        sb.append(", currentStep=").append(currentStep);
        sb.append(", BRStatus=").append(BRStatus);
        sb.append(", projectManager=").append(projectManager);
        sb.append(", projectInitiator=").append(projectInitiator);
        sb.append(", projectSponsor=").append(projectSponsor);
        sb.append(", createUser=").append(createUser);
        sb.append(", createDate=").append(createDate);
        sb.append(", lastUpdUser=").append(lastUpdUser);
        sb.append(", lastUpdDate=").append(lastUpdDate);
        sb.append(", originalBRNo=").append(originalBRNo);
        sb.append(", OTNo=").append(OTNo);
        sb.append(", continueFlag=").append(continueFlag);
        sb.append(", masterBR=").append(masterBR);
        sb.append(", urgentFlag=").append(urgentFlag);
        sb.append(", isEGGenerated=").append(isEGGenerated);
        sb.append(", EGGeneratedUser=").append(EGGeneratedUser);
        sb.append(", EGGeneratedDate=").append(EGGeneratedDate);
        sb.append(", priorityJustification=").append(priorityJustification);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}