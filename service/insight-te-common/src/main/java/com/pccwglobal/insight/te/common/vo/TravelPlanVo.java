package com.pccwglobal.insight.te.common.vo;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@JsonAutoDetect
public class TravelPlanVo {

  @JsonInclude(Include.NON_NULL)
  private String from;

  private String to;

  private String dest;

  private String destText;

  private String city;

  private String cityName;

  private Float flightHour;

  private String reason;
  private String contact;

  private Float hotelAndTax = 0.0F;

  private Float airFare = 0.0F;

  private Float entertainment = 0.0F;

  private Float otherTravelFare = 0.0F;

  private Float dailyRegularExpense = 0.0F;

  private Float otherExpense = 0.0F;

  private Float totalCost;

  private Float recreationalExpense = 0.0F;

  private JoinEventVo event;

  private List<String> dateRange = new ArrayList<String>();

  private BigDecimal hotelStar;

  public String getFrom() {
    return from;
  }

  public void setFrom(String from) {
    this.from = from;
  }

  public String getTo() {
    return to;
  }

  public void setTo(String to) {
    this.to = to;
  }

  public String getDest() {
    return dest;
  }

  public void setDest(String dest) {
    this.dest = dest;
  }

  public String getDestText() {
    return destText;
  }

  public void setDestText(String destText) {
    this.destText = destText;
  }

  public String getCity() {
    return city;
  }

  public void setCity(String city) {
    this.city = city;
  }

  public Float getFlightHour() {
    return flightHour;
  }

  public void setFlightHour(Float flightHour) {
    this.flightHour = flightHour;
  }

  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  public String getContact() {
    return contact;
  }

  public void setContact(String contact) {
    this.contact = contact;
  }

  public Float getHotelAndTax() {
    return hotelAndTax;
  }

  public void setHotelAndTax(Float hotelAndTax) {
    this.hotelAndTax = hotelAndTax;
  }

  public Float getAirFare() {
    return airFare;
  }

  public void setAirFare(Float airFare) {
    this.airFare = airFare;
  }

  public Float getEntertainment() {
    return entertainment;
  }

  public void setEntertainment(Float entertainment) {
    this.entertainment = entertainment;
  }

  public Float getOtherTravelFare() {
    return otherTravelFare;
  }

  public void setOtherTravelFare(Float otherTravelFare) {
    this.otherTravelFare = otherTravelFare;
  }

  public Float getDailyRegularExpense() {
    return dailyRegularExpense;
  }

  public void setDailyRegularExpense(Float dailyRegularExpense) {
    this.dailyRegularExpense = dailyRegularExpense;
  }

  public Float getOtherExpense() {
    return otherExpense;
  }

  public void setOtherExpense(Float otherExpense) {
    this.otherExpense = otherExpense;
  }

  public Float getTotalCost() {
    return totalCost;
  }

  public void setTotalCost(Float totalCost) {
    this.totalCost = totalCost;
  }

  public Float getRecreationalExpense() {
    return recreationalExpense;
  }

  public void setRecreationalExpense(Float recreationalExpense) {
    this.recreationalExpense = recreationalExpense;
  }

  public JoinEventVo getEvent() {
    return event;
  }

  @Override
  public String toString() {
    return "TravelPlanVo{" +
        "from='" + from + '\'' +
        ", to='" + to + '\'' +
        ", dest='" + dest + '\'' +
        ", destText='" + destText + '\'' +
        ", city='" + city + '\'' +
        ", cityName='" + cityName + '\'' +
        ", flightHour=" + flightHour +
        ", reason='" + reason + '\'' +
        ", contact='" + contact + '\'' +
        ", hotelAndTax=" + hotelAndTax +
        ", airFare=" + airFare +
        ", entertainment=" + entertainment +
        ", otherTravelFare=" + otherTravelFare +
        ", dailyRegularExpense=" + dailyRegularExpense +
        ", otherExpense=" + otherExpense +
        ", totalCost=" + totalCost +
        ", recreationalExpense=" + recreationalExpense +
        ", event=" + event +
        ", dateRange=" + dateRange +
        ", hotelStar=" + hotelStar +
        '}';
  }

  public void setEvent(JoinEventVo event) {
    this.event = event;
  }

  public List<String> getDateRange() {
    return dateRange;
  }

  public void setDateRange(List<String> dateRange) {
    this.dateRange = dateRange;
  }

  public String getCityName() {
    return cityName;
  }

  public void setCityName(String cityName) {
    this.cityName = cityName;
  }

  public BigDecimal getHotelStar() {
    return hotelStar;
  }

  public void setHotelStar(BigDecimal hotelStar) {
    this.hotelStar = hotelStar;
  }
}
