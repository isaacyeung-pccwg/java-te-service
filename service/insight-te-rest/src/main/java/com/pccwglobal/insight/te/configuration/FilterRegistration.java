package com.pccwglobal.insight.te.configuration;

import com.pccwglobal.insight.te.service.AuthorizationService;
import com.pccwglobal.insight.te.filter.ActuatorFilter;
import com.pccwglobal.insight.te.filter.RequestFilter;

import javax.servlet.DispatcherType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

//@Component
@Configuration
public class FilterRegistration {
	
	@Bean
	public FilterRegistrationBean<ActuatorFilter> actuatorFilterRegistration() {
		FilterRegistrationBean<ActuatorFilter> registration = new FilterRegistrationBean<>();
		registration.setFilter(new ActuatorFilter());

		registration.setName("Actuator Check Filter");
		registration.setEnabled(true);
		registration.setDispatcherTypes(DispatcherType.REQUEST);
		registration.setOrder(0);
		return registration;
	}
  
	@Bean
	public FilterRegistrationBean<RequestFilter> requestFilterRegistration(AuthorizationService authorizationService) {
		FilterRegistrationBean<RequestFilter> registration = new FilterRegistrationBean<>();
	    registration.setFilter(new RequestFilter(authorizationService));
	
	    registration.setName("Request Check Filter");
	    registration.setEnabled(true);
	    registration.setDispatcherTypes(DispatcherType.REQUEST);
	    registration.setOrder(1);
	    return registration;
	}
}
