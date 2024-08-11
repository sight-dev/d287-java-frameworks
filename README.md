<strong>** DO NOT DISTRIBUTE OR PUBLICLY POST SOLUTIONS TO THESE LABS. MAKE ALL FORKS OF THIS REPOSITORY WITH SOLUTION CODE PRIVATE. PLEASE REFER TO THE STUDENT CODE OF CONDUCT AND ETHICAL EXPECTATIONS FOR COLLEGE OF INFORMATION TECHNOLOGY STUDENTS FOR SPECIFICS. ** </strong>

# WESTERN GOVERNORS UNIVERSITY 
## D287 – JAVA FRAMEWORKS
Welcome to Java Frameworks! This is an opportunity for students to implement user interfaces and learn to leverage existing frameworks, assets, and content for object-oriented programming.
FOR SPECIFIC TASK INSTRUCTIONS AND REQUIREMENTS FOR THIS ASSESSMENT, PLEASE REFER TO THE COURSE PAGE.
## BASIC INSTRUCTIONS
For this project, you will use the Integrated Development Environment (IDE) link in the web links section of this assessment to install the IDE, IntelliJ IDEA (Ultimate Edition). All relevant links are on the course page. Please refer to the course of study for specific links. You will sign up for a free student license using your WGU.edu email address. Please see the “IntelliJ Ultimate Edition Instructions” attachment for instructions on how do this. Next you will download the “Inventory Management Application Template Code” provided in the web links section and open it in IntelliJ IDEA (Ultimate Edition). You will upload this project to a private external GitLab repository and backup regularly. As a part of this, you have been provided with a base code (starting point). 

## SUPPLEMENTAL RESOURCES  
1.	How to clone a project to IntelliJ using Git?

> Ensure that you have Git installed on your system and that IntelliJ is installed using [Toolbox](https://www.jetbrains.com/toolbox-app/). Make sure that you are using version 2022.3.2. Once this has been confirmed, click the clone button and use the 'IntelliJ IDEA (HTTPS)' button. This will open IntelliJ with a prompt to clone the proejct. Save it in a safe location for the directory and press clone. IntelliJ will prompt you for your credentials. Enter in your WGU Credentials and the project will be cloned onto your local machine.  

2. How to create a branch and start Development?

- GitLab method
> Press the '+' button located near your branch name. In the dropdown list, press the 'New branch' button. This will allow you to create a name for your branch. Once the branch has been named, you can select 'Create Branch' to push the branch to your repository.

- IntelliJ method
> In IntelliJ, Go to the 'Git' button on the top toolbar. Select the new branch option and create a name for the branch. Make sure checkout branch is selected and press create. You can now add a commit message and push the new branch to the local repo.

## SUPPORT
If you need additional support, please navigate to the course page and reach out to your course instructor.
## FUTURE USE
Take this opportunity to create or add to a simple resume portfolio to highlight and showcase your work for future use in career search, experience, and education!

## NOTES
Scenario: You are working for a company that licenses and customizes a software application to keep track of inventory in stores. Your job as a software developer is to customize this application to meet a specific customer’s needs.

For my project, I have decided on a fictional company based on a Taiwanese business my mom would like to start someday. This business sells sweet snow ice or shaved ice, which is a flavored ice-based dessert from Taiwan that is shaved into razor-thin “ribbons,” making it look like fluffy snow. There are several snow ice flavors such as delicious strawberry, sweet boba milk tea, or plain vanilla. They arrange a variety of snow ice into signature sets that they can sell with extras that can include a drink or snack alongside it. These are popular throughout Asia (China, Taiwan, The Philippines, etc...). I dedicate this project to my mom because I like the idea of her plan to build her business.

## All changes made from Parts C-J:

Each note should include the prompt, file name, line number, and change.

C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.

Files changed/created:
1. mainscreen.html
   1. lines 14-110: added CSS styling for the mainscreen page
   2. line 112: changed shop name to "Angela's Snow Ice Shop" (originally was file line 14)
   3. line 117: added a header image to the mainscreen page
   4. line 118: changed H1 header to "Angela's Ice Snow Shop" (originally was file line 19)
   5. line 122: changed H2 header for "Parts" to "Snow Ice Flavors" (originally was line 21)
   6. line 154: changed H2 header for "Products" to "Signature Sets" (originally was line 53)
   7. lines 191-193: added a footer to the mainscreen page with the business name & copyright date

D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.

Files changed/created:
1. mainscreen.html
   1. line 120: added a Button linked to the About Us page, just below the page title
2. MainScreenController.java
   1. lines 57-60: added controller @GetMapping to enable access to About page.
3. (NEW) about.html
   1. lines 1 - 128: added new about.html page with HTML layout and styling copied from mainscreen's styling.

E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.

Files changed/created:
1. BootStrapData.java
   1. lines 27-33 - added a new repo for in-house parts
   2. lines 43-128 - added 5 new parts to the repository including 2 in-house and 3 outsourced parts
   3. lines 131-151: added 5 new products to product repository

F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:

•  The “Buy Now” button must be next to the buttons that update and delete products.

•  The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.

•  Display a message that indicates the success or failure of a purchase.

Files changed/created:
1. mainscreen.html
    1. Line 186: added a line to create the Buy Now button next to the Product Add/Delete code
2. (NEW) BuyProductController.java
   1. lines 1-44: new Controller for "Buy Product" button on mainscreen.html:
   This controller creates a buyProduct method to check whether the buyer's selection is currently in stock. if in stock, will return a page that the purchase is successful (buysuccess.html) If out of stock, returns a page that displays a failed purchase (buyfailure.html)
3. (NEW) buysuccess.html
   1. lines 1-12: Added a new HTML file code which displays "Your purchase is successful" and a thank-you message in response to a successful purchase of the product.
4. (NEW) buyfailure.html
   1. lines 1-12: Added a new HTML file code which displays "Your purchase failed" and a message explaining why (product may be out of stock) in response to a failed purchase of the product.

G.  Modify the parts to track maximum and minimum inventory by doing the following:

•  Add additional fields to the part entity for maximum and minimum inventory.

•  Modify the sample inventory to include the maximum and minimum fields.

•  Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.

•  Rename the file the persistent storage is saved to.

•  Modify the code to enforce that the inventory is between or at the minimum and maximum value.

Files changed/created:
1. Part.java
   1. lines 30-34: added 2 new variables (minInv, maxInv) using @Min annotation for minInv and maxInv
   2. lines 44-50 and 52-59: added a default minimum inventory and max inventory values (0,100) to both default contructors for Part
   3. lines 101-113: added 4 new getter and setter methods to get and set both minInv and maxInv
   4. lines 137-143: added validateLimits() method for Part class 
   This new method ensures that no inventory value can fall below or rise above the set min/max values.
2. InhousePart.java
   1. lines 18-19: added values for min & max inventory to make sure a default value is set
3. OutsourcedPart.java
   1. lines 18-19: added values for min & max inventory to make sure a default value is set
4. mainscreen.html
   1. lines 139-140: added table headers for Minimum Inventory and Maximum Inventory to display these in the table
   2. Lines 149-150: added table rows (td) for min inv and max inv
5. BootStrapData.java
   1. lines 52-53, 66-67, 90-91, 107-108, 124-125: added the set MinInv and MaxInv values for each inhouse and outsourced part
6. InhousePartForm.html
   1. lines 26-30: added 2 fields for entering the minimum & maximum inventory thresholds to this form
7. OutsourcedPartForm.html
   1. lines 28-32: added 2 entry fields to this web form to let the user be able to enter min & max inventory limits
8. application.properties
   1. line 6: changed the location of the persistent database file to "snow-ice-products-db"
9. PartServiceImpl.java
   1. line 59: added code to call the validateLimits method as part of the save method
10. InhousePartServiceImpl.java
    1. line 54: added code to call the validateLimits method as part of the save method
11. OutsourcedPartServiceImpl.java
    1. line 52: added code to call the validateLimits method as part of the save method

H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:

•  Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.

•  Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.

•  Display error messages when adding and updating parts if the inventory is greater than the maximum.  

Files changed/created:
1. (NEW) ValidMinimum.java
   1. lines 1-23: added custom error message for minimum inventory when updating parts which are used in products. "Part count falls below set minimum"
2. (NEW) MinimumValidator.java
   1. lines 1-31: added code that validates that the inventory level of a Part is greater than its minimum inventory level.
3. Part.java
   1. lines 4, 20: added an import of ValidMinimum and the annotation of ValidMinimum
   2. lines 3, 21: added an import of ValidMaximum and the annotation of ValidMaximum
4. EnufPartsValidator.java
   1. lines 28-46: Edited to add validation logic to the isValid method to check for minimum inventory:
   added new logic to check for min value of remaining Parts when decrementing Product inventory for any purchase
   Added new error messages using ConstraintValidatorContext to provide custom error messages within isValid method "Insufficient inventory for part: (Name of Part)"
5. (NEW) ValidMaximum.java
   1. lines 1-25: added to display error messages when adding and updating parts if the inventory is greater than the maximum.
6. (NEW) MaximumValidator.java
   1. lines 1-30: added code that validates that the inventory level of a Part is less than its maximum inventory level.
7. InhousePartForm.html
   1. lines 32-36: added to display error messages within the POST section of this HTML form
8. OutsourcedPartForm.html
   1. lines 33-37: added to display error messages within the POST section of this HTML form
9. BootStrapData.java
    1. lines 45, 83, 150: added an if statement to prevent part and product duplication
    Not until this part, I realized that the parts and products were duplicating after starting the app. So I added this to stop that from happening again.

I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package. 

Files changed/created:
1. PartTest.java
    1. lines 160-195: added code to create 4 unit test for the getter and setter methods for Minimum & Maximum inventory within the Part class

J.  Remove the class files for any unused validators in order to clean your code.

Files changed/created/deleted:
1. (DELETED) DeletePartValidator.java
2. (DELETED) ValidDeletePart.java