package com.amazon;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SellerOnboardingController {

	@PostMapping("onboarding")
	@ResponseBody
	public String doOnboarding(@ModelAttribute OnboardingRequest request) {
		System.out.println("Request Received for Seller Onboarding");
		System.out.println("Selller Name: "+request.getSellerName());
		System.out.println("Seller Mobile: "+request.getSellerMobile());
		System.out.println("Seller Email: "+request.getSellerEmail());
		System.out.println("Seller Type: "+request.getSellerType());
		return" we have received the onboarding request.! Our team will get in touch with you for next steps";
	}
}
