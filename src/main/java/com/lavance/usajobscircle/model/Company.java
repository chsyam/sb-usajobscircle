package com.lavance.usajobscircle.model;

import java.time.LocalDateTime;
import java.util.UUID;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "companies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Company {
	@Id
	@Column(name = "id", nullable = false, updatable = false, length = 36)
	private String id;

	@Column(name = "name", nullable = false, length = 200)
	private String name;

	@Column(name = "description", columnDefinition = "TEXT")
	private String description;

	@Column(name = "website_url", length = 500)
	private String websiteUrl;

	@Column(name = "logo_url", length = 500)
	private String logoUrl;

	@Column(name = "industry", length = 100)
	private String industry;

	@Column(name = "company_size", length = 30)
	private String companySize;

	@Column(name = "company_type", length = 30)
	private String companyType;

	@Column(name = "headquarters_location", length = 300)
	private String headquartersLocation;

	@Column(name = "headquarters_city", length = 100)
	private String headquartersCity;

	@Column(name = "headquarters_state", length = 100)
	private String headquartersState;

	@Column(name = "headquarters_country", length = 100)
	@Builder.Default
	private String headquartersCountry = "United States";

	@Column(name = "headquarters_zip", length = 20)
	private String headquartersZip;

	@Column(name = "linkedin_url", length = 300)
	private String linkedinUrl;

	@Column(name = "twitter_url", length = 300)
	private String twitterUrl;

	@Column(name = "instagram_url", length = 300)
	private String instagramUrl;

	@Column(name = "facebook_url", length = 300)
	private String facebookUrl;

	@Column(name = "is_verified", nullable = false)
	@Builder.Default
	private Boolean isVerified = false;

	@Column(name = "verification_date")
	private LocalDateTime verificationDate;

	@Column(name = "status", nullable = false, length = 20)
	private String status;

	@Column(name = "total_jobs_posted", nullable = false)
	@Builder.Default
	private Integer totalJobsPosted = 0;

	@Column(name = "founded_year")
	private Integer foundedYear;

	@CreationTimestamp
	@Column(name = "created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;

	@UpdateTimestamp
	@Column(name = "updated_at", nullable = false)
	private LocalDateTime updatedAt;

	@PrePersist
	public void prePersist() {
		if (this.id == null || this.id.isBlank()) {
			this.id = UUID.randomUUID().toString();
		}
	}
}