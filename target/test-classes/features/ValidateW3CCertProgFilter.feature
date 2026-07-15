@checkFilter
Feature: Validate Filter by Price functionality

Scenario Outline: Verify filtering and sorting

Given The user is on the home page
When the user navigates to the Certificate Program page
And the user views the Certification Course Catalog
And the user selects the sortBy option: "<Sorting Option>"
And the user enters the price range from "<From>" to "<To>"
Then only products within the price range "<From>" and "<To>" are displayed
And the products are sorted according to "<Sorting Option>"

Examples:
| From | To  | Sorting Option      |
| 50   | 150 | Price, high to low  |
| 200  | 400 | Alphabetically, A-Z |


Scenario Outline: Verify no product message is correctly displayed

Given The user is on the home page
When the user navigates to the Certificate Program page
And the user views the Certification Course Catalog
And the user selects the sortBy option: "<Sorting Option>"
And the user enters the price range from "<From>" to "<To>"
Then no product is listed for the price outside the valid range
And the user can see the corresponding message for no products

Examples:
| From | To  | Sorting Option      |
| 500  | 600 | Alphabetically, A-Z |
