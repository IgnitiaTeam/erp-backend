package com.super_admin_erp.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "analysis_po")
public class AnalysisPo {
	
	@Id
	@Column(name = "analysis_id",length = 6)
	private String analysisId;

	@ManyToOne
	@JoinColumn(name = "po_number",referencedColumnName = "po_number")
    private PurchaseOrder poNumber;
	
	@Column(name = "analysis_status",length = 10)
	private String AnalysisStatus;
	
	@Column(name = "gen_status",length = 10)
	private String genStatus;
	
	@Column(name="allow_changes",length = 3)
	private String allowChanges;
	
	
	@OneToMany(mappedBy = "analysisPO", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AnalysisPoProduct> products;

    @OneToMany(mappedBy = "analysisPO", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AnalysisPoAmc> amcs;
    
    @OneToMany(mappedBy = "analysisPO", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AnalysisJobWork> jobWorks;
}
