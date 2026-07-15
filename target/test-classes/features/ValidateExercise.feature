@checkexercise
Feature:Solve Java tutorial exercise
Scenario Outline: Submit an answer for a topic with the exercise
	Given The user is on the home page
	When the user navigates to the "<tutorial>" page
	And the user navigates to the "<topic>" topic
	And the user attempts the exercise
	And the user submits the answer
	Then the result page is displayed
	
	Examples:
	|tutorial|topic|
	|JAVA|Java HOME|
	|JAVA|Java Type Casting|
