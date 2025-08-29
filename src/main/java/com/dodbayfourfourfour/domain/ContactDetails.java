package com.dodbayfourfourfour.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;



@Entity
@Table(name="contact_detailss")
@Getter @Setter @NoArgsConstructor
public class ContactDetails {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="contact_details_id")
	private Integer contactDetailsId;
    
  	@Column(name="phone_number")
	private String phoneNumber;
    
	




}
