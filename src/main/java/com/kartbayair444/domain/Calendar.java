package com.kartbayair444.domain;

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
@Table(name="calendars")
@Getter @Setter @NoArgsConstructor
public class Calendar {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="calendar_id")
	private Integer calendarId;
    
  	@Column(name="available_date")
	private Date availableDate;
    
  	@Column(name="is_available")
	private boolean isAvailable;
    
	




}
