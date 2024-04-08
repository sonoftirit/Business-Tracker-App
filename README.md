# Business Tracker App

## What will the application do?

The Business Tracker App is designed to simplify inventory and financial management for online marketplace businesses.
Its primary features include:

- **Inventory Management**: Allows for adding and removing products, complete with details like purchase and selling prices, 
facilitating up-to-date stock monitoring.

- **Sales Tracking**: Records sales data, including sale status, price, and payment method (cash or e-transfer), enabling 
detailed transaction tracking.

- **Financial Overview**: Calculates profits by comparing purchase and selling prices, tracks earnings and expenses, 
and provides a current account balance to offer a clear financial status of the business.

- **Payment Method Insights**: Keeps track of how payments are received, aiding in financial reconciliation and customer 
payment preference analysis. 


## Who will use it?

By integrating these functionalities, the app aims to improve operational efficiency and
financial clarity for small to medium-sized business owners in the online marketplace sector. Including me as an 
owner of a small facebook marketplace business.


## Why is this project of interest to you?

I am drawn to this project due to its direct relevance to my interests and its potential to address a personal need. 
Operating a small business on Facebook Marketplace, I've encountered firsthand the challenges of managing inventory and
finances effectively. This Business Tracker App represents a solution tailored to my experience, promising to streamline
these aspects significantly. It combines my passion for technology with my entrepreneurial spirit, offering a practical
tool that enhances my business operations and potentially serves others in similar situations. Furthermore, it presents 
an exciting opportunity for professional growth by applying and expanding my Java programming skills in a real-world context.

## *User Story*

- **Adding a Product to Inventory**:
As a user, I want to be able to add a product to my inventory with details such as product name, purchase price, 
selling price, and initial status (e.g., Available) so I can keep track of all items I plan to sell.

- **Viewing Inventory List (Viewing a List of Items)**:
As a user, I want to be able to view a list of all products in my inventory, including their names, prices, and statuses, 
so I can easily manage and assess my current stock.
- **Recording a Sale and Updating Financials**:
As a user, I want to be able to mark a product as sold, record the selling price, and specify the payment method 
(cash or e-transfer) so that the app can automatically update my profit and account balance based on this sale.
- **Analyzing Financial Summary**:
As a user, I want to be able to view a financial summary of my business, including total earnings, total expenses, 
and current balance, to understand the financial health of my business at any given time.
- **Saving The Application**:
As a user, I want to have the option to save the entire state of my Business Tracker App to a file so that I can resume 
my work later.
- **Loading The Application**:
I want to have the option to load the state of my Business Tracker App from a file so that 
I can continue where I left off.

## Usage Instructions for Grader

- **Adding a Product:** Click the 'Add Product' button and fill in the product details in the dialog box that appears.
- **Recording a Sale:** Click the 'Record Sale' button, enter the product ID, selling price, and select the payment method in the dialog box.
- **Viewing Inventory:** Click the 'View Inventory' button to display a list of all the products.
- **Viewing Financial Summary:** Click the 'View Financial Summary' button to see the total earnings, expenses, and profit.
- **Saving the Application State:** Choose 'Save Data' from the main window to save the current state to a file.
- **Loading the Application State:** Choose 'Load Data' from the main window to load a previously saved state from a file.

## Visual Component

- The application displays a custom logo at the top of the main window. This logo represents the Business Tracker App.

## Saving and Loading Data

- **To save the state of the application to a file:** Click the 'Save Data' button, and choose a destination where you want to save the file.
- **To load the state of the application from a file:** Click the 'Load Data' button, and select the file you want to load.

Please note, closing the application does not automatically save the data. Ensure you save your work before closing the app.

## Phase 4 Task 2
- **Here is a sample of my applications event log, when application is closed, an event log similar to below will be printed to console**
- Mon Apr 08 05:35:37 PDT 2024
  Added product: ps4
- Mon Apr 08 05:35:46 PDT 2024
  Added product: xbox
- Mon Apr 08 05:35:51 PDT 2024
  Sale recorded: xbox, Amount: 150.0, Payment Method: Cash

## Phase 4 Task 3 
UML Diagram is added to root of the project as a png and also to image package.

Reflecting on the UML class diagram for the BusinessTrackerApp project, one of the refactoring opportunities could be used
to improve the design and maintainability of the application; there seems to be a significant amount of responsibility placed on the BusinessTrackerApp class, 
potentially making it a God object. To adhere to the Single Responsibility Principle, the functionality within BusinessTrackerApp could be refactored into separate controller classes, 
each handling a specific aspect of the application, such as product management, sales recording, and financial reporting.


Thank you for using Business Tracker App!

  