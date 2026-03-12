@tag
Feature: Purchase order from E-Commnere Website

	Background:
	I landed on E-Commerce page.
	
	@tag2
	Scenario Outline:
	Positive test of submitting the order
	
		Given Logged into E-Commerce Website with username <userName> and password <password>
		When I add the product <productName> from Cart
		And .
		Then "THANKYOU FOR YOUR ORDER." message is displayed in confimation page.
		
		Examples:
		| userName						| password | productName |
		| ashutoshkashyap1509@gmail.com | Ashu#123 | ZARA COAT 3 |