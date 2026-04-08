package com.lavance.usajobscircle.model;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "employers")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employer {
	@Id
	@Column(name = "id", nullable = false, updatable = false, length = 36)
	private String id;

	@Column(name = "user_id", nullable = false, length = 36)
	private String userId;

	@Column(name = "company_id", nullable = false, length = 36)
	private String companyId;

	@Column(name = "first_name", nullable = false, length = 100)
	private String firstName;

	@Column(name = "last_name", nullable = false, length = 100)
	private String lastName;

	@Column(name = "designation", length = 150)
	private String designation;

	@Column(name = "profile_picture_url", length = 500)
	private String profilePictureUrl;

	@Column(name = "bio", columnDefinition = "TEXT")
	private String bio;

	@Column(name = "linkedin_profile_url", length = 300)
	private String linkedinProfileUrl;

	@Column(name = "phone", length = 20)
	private String phone;

	@Column(name = "work_email", length = 200)
	private String workEmail;

	@Column(name = "work_phone", length = 20)
	private String workPhone;

	@Column(name = "employee_id", length = 100)
	private String employeeId;

	@Column(name = "timezone", length = 60)
	private String timezone;

	@Enumerated(EnumType.STRING)
	@Column(name = "hiring_authority_level", length = 30)
	private HiringAuthorityLevel hiringAuthorityLevel;

	@Column(name = "is_verified", nullable = false)
	@Builder.Default
	private Boolean isVerified = false;

	@Column(name = "verification_date")
	private LocalDateTime verificationDate;

	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false, length = 20)
	@Builder.Default
	private EmployerStatus status = EmployerStatus.ACTIVE;

	@Column(name = "total_jobs_posted", nullable = false)
	@Builder.Default
	private Integer totalJobsPosted = 0;

	@Column(name = "notification_preferences", columnDefinition = "JSON")
	private String notificationPreferences;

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

	public enum HiringAuthorityLevel {
		RECRUITER, HIRING_MANAGER, HR_ADMIN, EXECUTIVE
	}

	public enum EmployerStatus {
		ACTIVE, INACTIVE, SUSPENDED, ONHOLD
	}
}
