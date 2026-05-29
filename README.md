# Debt Settlement Optimizer

## Description
This project minimizes the number of transactions required to settle debts between a group of people.

Instead of processing every transaction separately, the program calculates the net balance of each person and directly settles the remaining amounts between payers and receivers.


## Logic
1. Calculate the net balance of every person.
2. People with negative balance need to pay money.
3. People with positive balance need to receive money.
4. Use two Priority Queues:
   - One for payers
   - One for receivers
5. Match the highest payer with the highest receiver until all balances become zero.


## Data Structures Used
* HashMap
* PriorityQueue (Max Heap)


## Time Complexity
O(T + N log N)

where:  
T = Number of transactions.  
N = Number of people


## Sample Input
Tom Jerry 1000  
Jerry Spike 1000  
Spike Tom 500


## Sample Output
Tom Spike 500