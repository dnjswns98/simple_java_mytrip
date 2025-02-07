package com.ssafy.trip.model.dto;

import java.time.LocalDate;

public class FestivalDto {
	/** 축제 식별 번호 */
	private int num;
	/** 축제명 */
	private String name;
	/** 개최장소 */
	private String destination;
	/** 축제 시작 일자 */
	private LocalDate startDate; 
	/** 축제 종료 일자 */
	private LocalDate endDate;
	/** 축제 내용 */
	private String content;
	/** 주관 기관명 */
	private String hostOrgan;
	/** 주최 기관명 */
	private String manageOrgan;
	/** 후원 기관명 */
	private String donateOrgan;
	/** 전화번호 */
	private String tel;
	/** 홈페이지 주소 */
	private String webpage;
	/** 관련 정보 */
	private String info;
	/** 소재지도로명 주소 */
	private String streetAddress;
	/** 소재지 지번 주소 */
	private String lotString;
	/** 위도 */
	private double lot;
	/** 경도 */
	private double lng;
	public void setNum(int num) {
		this.num = num;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public void setHostOrgan(String hostOrgan) {
		this.hostOrgan = hostOrgan;
	}
	public void setManageOrgan(String manageOrgan) {
		this.manageOrgan = manageOrgan;
	}
	public void setDonateOrgan(String donateOrgan) {
		this.donateOrgan = donateOrgan;
	}
	public void setTel(String tel) {
		this.tel = tel;
	}
	public void setWebpage(String webpage) {
		this.webpage = webpage;
	}
	public void setInfo(String info) {
		this.info = info;
	}
	public void setStreetAddress(String streetAddress) {
		this.streetAddress = streetAddress;
	}
	public void setLotString(String lotString) {
		this.lotString = lotString;
	}
	public void setLot(double lot) {
		this.lot = lot;
	}
	public void setLng(double lng) {
		this.lng = lng;
	}
	
	public int getNum() {
		return num;
	}
	public String getName() {
		return name;
	}
	public String getDestination() {
		return destination;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public String getContent() {
		return content;
	}
	public String getHostOrgan() {
		return hostOrgan;
	}
	public String getManageOrgan() {
		return manageOrgan;
	}
	public String getDonateOrgan() {
		return donateOrgan;
	}
	public String getTel() {
		return tel;
	}
	public String getWebpage() {
		return webpage;
	}
	public String getInfo() {
		return info;
	}
	public String getStreetAddress() {
		return streetAddress;
	}
	public String getLotString() {
		return lotString;
	}
	public double getLot() {
		return lot;
	}
	public double getLng() {
		return lng;
	}
	@Override
	public String toString() {
		return "FestivalDao [num=" + num + ", name=" + name + ", destination=" + destination + ", startDate="
				+ startDate + ", endDate=" + endDate + ", content=" + content + ", hostOrgan=" + hostOrgan
				+ ", manageOrgan=" + manageOrgan + ", donateOrgan=" + donateOrgan + ", tel=" + tel + ", webpage="
				+ webpage + ", info=" + info + ", streetAddress=" + streetAddress + ", lotString=" + lotString
				+ ", lot=" + lot + ", lng=" + lng + "]";
	}
	
}
