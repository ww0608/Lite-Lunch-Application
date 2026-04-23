# **Lite Lunch Lounge - Order Management System**

# **Project Overview**

This is a Java-based console application designed for the Lite Lunch Lounge. The system manages customer orders and automatically applies incentive logic to provide free drinks (soft drinks and coffee) when specific meal combinations are purchased.

The project demonstrates the use of conditional logic, loops, and input validation to handle real-world business rules.

# **Features**

- Menu-Driven Interface: Users can select multiple items within a single transaction.

- Automated Incentive Logic:

    - Main + Starter: Free Soft Drink.

    - Main + Dessert: Free Coffee.

    - Combo (All 3): Both Soft Drink and Coffee for free.

- Dynamic Total Calculation: Automatically calculates the best price based on the combinations ordered.

- Receipt Generation: Prints a clear summary of items and the final balance.

# **Technical Constraints**

This project was built following specific architectural rules:

- No Arrays/ArrayLists: Data is managed using primitive types and logical flows.

- No GUI: Focused entirely on robust backend console logic.

- Loop-based Persistence: The menu continues until the user confirms the order (N/n).
