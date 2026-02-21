package com.soap.soap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.soap.soap.gen.GetCountryRequest;
import com.soap.soap.gen.GetCountryResponse;
import com.soap.soap.repository.CountryRepository;

@Endpoint
public class CountryEndpoint {
	 private static final String NAMESPACE_URI = "http://www.soap.com/soap/gen";

	    private CountryRepository countryRepository;

	    @Autowired
	    public CountryEndpoint(CountryRepository countryRepository) {
	        this.countryRepository = countryRepository;
	    }

	    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getCountryRequest")
	    @ResponsePayload
	    public GetCountryResponse getCountry(@RequestPayload GetCountryRequest request) {
	        GetCountryResponse response = new GetCountryResponse();
	        response.setCountry(countryRepository.findCountry(request.getName()));

	        return response;
	    }
}
