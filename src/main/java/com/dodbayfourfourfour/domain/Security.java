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
@Table(name="securitys")
@Getter @Setter @NoArgsConstructor
public class Security {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="security_id")
	private Integer securityId;
    
  	@Column(name="security_question")
	private String securityQuestion;
    
  	@Column(name="security_answer")
	private String securityAnswer;
    
	




}
