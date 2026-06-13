package com.example.spring_web_db.bean;

import jakarta.persistence.*;

@Entity
@Table(name="flight") // TO AUTOGENERATE THE TABLE
public class FlightBean {
	@Id
	@GeneratedValue
	@Column(name = "flightid")
	private int flightId;
	@Column
	private String flightName;
	@Column
	private int seatingCapacity;
	@Column
	private int reservationCapacity;
	public int getFlightId() {
		return flightId;
	}
	public void setFlightId(int flightId) {
		this.flightId = flightId;
	}
	public String getFlightName() {
		return flightName;
	}
	public void setFlightName(String flightName) {
		this.flightName = flightName;
	}
	public int getSeatingCapacity() {
		return seatingCapacity;
	}
	public void setSeatingCapacity(int seatingCapacity) {
		this.seatingCapacity = seatingCapacity;
	}
	public int getReservationCapacity() {
		return reservationCapacity;
	}
	public void setReservationCapacity(int reservationCapacity) {
		this.reservationCapacity = reservationCapacity;
	}
	@Override
	public String toString() {
		return "FlightBean [flightId=" + flightId + ", flightName=" + flightName + ", seatingCapacity="
				+ seatingCapacity + ", reservationCapacity=" + reservationCapacity + "]";
	}
	
	
}
