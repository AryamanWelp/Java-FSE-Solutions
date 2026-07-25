-- ============================================================
-- Exercise 3: Stored Procedures
-- ============================================================

-- Prerequisite tables (if not created from Exercise 1)
-- Uncomment and run if needed:

/*
CREATE TABLE Customers (
    CustomerID     NUMBER PRIMARY KEY,
    Name           VARCHAR2(100),
    DOB            DATE,
    Balance        NUMBER(15, 2),
    IsVIP          CHAR(5) DEFAULT 'FALSE'
);
*/

CREATE TABLE Accounts (
    AccountID      NUMBER PRIMARY KEY,
    CustomerID     NUMBER REFERENCES Customers(CustomerID),
    AccountType    VARCHAR2(20),   -- 'Savings', 'Current'
    Balance        NUMBER(15, 2)
);

CREATE TABLE Employees (
    EmployeeID     NUMBER PRIMARY KEY,
    Name           VARCHAR2(100),
    Department     VARCHAR2(50),
    Salary         NUMBER(15, 2)
);

-- Insert sample data
INSERT INTO Accounts VALUES (101, 1, 'Savings', 5000.00);
INSERT INTO Accounts VALUES (102, 2, 'Savings', 12000.00);
INSERT INTO Accounts VALUES (103, 3, 'Savings', 8000.00);
INSERT INTO Accounts VALUES (104, 4, 'Current', 3000.00);
INSERT INTO Accounts VALUES (105, 5, 'Savings', 20000.00);

INSERT INTO Employees VALUES (1001, 'John Doe',     'IT',      60000.00);
INSERT INTO Employees VALUES (1002, 'Jane Roe',     'IT',      55000.00);
INSERT INTO Employees VALUES (1003, 'Mike Brown',   'HR',      50000.00);
INSERT INTO Employees VALUES (1004, 'Sarah Connor', 'Finance', 65000.00);
INSERT INTO Employees VALUES (1005, 'Tom Hardy',    'HR',      48000.00);

COMMIT;

-- ============================================================
-- Scenario 1: ProcessMonthlyInterest
-- Calculates and updates the balance of all savings accounts
-- by applying an interest rate of 1% to the current balance.
-- ============================================================

CREATE OR REPLACE PROCEDURE ProcessMonthlyInterest AS
    v_interest NUMBER;
BEGIN
    FOR rec IN (SELECT AccountID, Balance
                FROM Accounts
                WHERE AccountType = 'Savings')
    LOOP
        v_interest := rec.Balance * 0.01;  -- 1% interest

        UPDATE Accounts
        SET Balance = Balance + v_interest
        WHERE AccountID = rec.AccountID;

        DBMS_OUTPUT.PUT_LINE('Account ' || rec.AccountID ||
                             ': Interest $' || ROUND(v_interest, 2) ||
                             ' applied. New Balance: $' || ROUND(rec.Balance + v_interest, 2));
    END LOOP;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Monthly interest processing complete.');
END;
/

-- Test: EXEC ProcessMonthlyInterest;

-- ============================================================
-- Scenario 2: UpdateEmployeeBonus
-- Updates the salary of employees in a given department by
-- adding a bonus percentage passed as a parameter.
-- ============================================================

CREATE OR REPLACE PROCEDURE UpdateEmployeeBonus (
    p_department   IN VARCHAR2,
    p_bonus_pct    IN NUMBER     -- e.g., 10 for 10%
) AS
    v_bonus NUMBER;
BEGIN
    FOR rec IN (SELECT EmployeeID, Name, Salary
                FROM Employees
                WHERE Department = p_department)
    LOOP
        v_bonus := rec.Salary * (p_bonus_pct / 100);

        UPDATE Employees
        SET Salary = Salary + v_bonus
        WHERE EmployeeID = rec.EmployeeID;

        DBMS_OUTPUT.PUT_LINE(rec.Name || ' (Dept: ' || p_department ||
                             '): Bonus $' || ROUND(v_bonus, 2) ||
                             ' added. New Salary: $' || ROUND(rec.Salary + v_bonus, 2));
    END LOOP;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Bonus update for department ' || p_department || ' complete.');
END;
/

-- Test: EXEC UpdateEmployeeBonus('IT', 10);

-- ============================================================
-- Scenario 3: TransferFunds
-- Transfers a specified amount from one account to another,
-- checking that the source account has sufficient balance.
-- ============================================================

CREATE OR REPLACE PROCEDURE TransferFunds (
    p_source_account   IN NUMBER,
    p_target_account   IN NUMBER,
    p_amount           IN NUMBER
) AS
    v_source_balance NUMBER;
BEGIN
    -- Validate transfer amount
    IF p_amount <= 0 THEN
        DBMS_OUTPUT.PUT_LINE('ERROR: Transfer amount must be positive.');
        RETURN;
    END IF;

    -- Check source account balance
    SELECT Balance INTO v_source_balance
    FROM Accounts
    WHERE AccountID = p_source_account;

    IF v_source_balance < p_amount THEN
        DBMS_OUTPUT.PUT_LINE('ERROR: Insufficient balance in account ' ||
                             p_source_account || '. Available: $' || v_source_balance ||
                             ', Requested: $' || p_amount);
        RETURN;
    END IF;

    -- Debit source account
    UPDATE Accounts
    SET Balance = Balance - p_amount
    WHERE AccountID = p_source_account;

    -- Credit target account
    UPDATE Accounts
    SET Balance = Balance + p_amount
    WHERE AccountID = p_target_account;

    COMMIT;

    DBMS_OUTPUT.PUT_LINE('SUCCESS: $' || p_amount || ' transferred from Account ' ||
                         p_source_account || ' to Account ' || p_target_account || '.');

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        DBMS_OUTPUT.PUT_LINE('ERROR: One or both account IDs are invalid.');
        ROLLBACK;
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('ERROR: ' || SQLERRM);
        ROLLBACK;
END;
/

-- Test: EXEC TransferFunds(101, 102, 1000);
-- Test insufficient balance: EXEC TransferFunds(104, 105, 50000);
