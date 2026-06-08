Feature: Validate labcorp career job posting 
Scenario: Validate job details and apply page
Given user launches labcorp website
And user click on careers link
And user searches for QA Test Automation Developer
And user opens the job posting
Then verify job title
And verify job location
And verify job id
And verify description text
And verify requirement text
And verify additional text
When user clicks apply now
Then verify job details on apply page
When user clicks return to job search
Then user should be navigates back to job search page
