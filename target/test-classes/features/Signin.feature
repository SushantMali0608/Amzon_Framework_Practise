Feature: Signin feature with multiple user
Background:
Given User is on login page

#Scenario Outline: click and sign in feature
#Then Click on signin and account list btn
#Then user enter the "<Number>"
#Then User click on continue btn
#Then user enters "<password>"
#Then user click on signin btn 
#
#Examples:
#|Number|password|
#|7249103089|sdfghj|
#|7249103089|asdfg|

@conditionsofuse
Scenario: conditions of use link
Then Click on signin and account list btn
Then click on conditions of use link
When User gets the title of the page
Then Page title should be "Conditions of Use - Amazon Customer Service"

@Privacynotice
Scenario: Privacy notice link feature
Then Click on signin and account list btn
Then click on privacy notice link
When User gets the title of the page
Then Page title should be "Amazon.in Privacy Notice - Amazon Customer Service"

@freebusiness
Scenario: create a free business account feature
Then Click on signin and account list btn
Then click on create a free business account
When User gets the title of the page
Then Page title should be "Amazon Business"








