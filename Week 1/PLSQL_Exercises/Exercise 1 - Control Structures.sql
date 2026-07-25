-- ============================================================
-- Exercise 1: Control Structures
-- ============================================================

-- First, create the necessary tables for the exercises.

CREATE TABLE Customers (
    CustomerID     NUMBER PRIMARY KEY,
    Name           VARCHAR2(100),
    DOB            DATE,
    Balance        NUMBER(15, 2),
    IsVIP          CHAR(5) DEFAULT 'FALSE'
);

CREATE TABLE Loans (
    LoanID         NUMBER PRIMARY KEY,
    CustomerID     NUMBER REFERENCES Customers(CustomerID),
    LoanAmount     NUMBER(15, 2),
    InterestRate   NUMBER(5, 2),
    StartDate      DATE,
    EndDate        DATE
);

-- Insert sample data
INSERT INTO Customers VALUES (1, 'Alice Johnson', TO_DATE('1960-03-15', 'YYYY-MM-DD'), 15000.00, 'FALSE');
INSERT INTO Customers VALUES (2, 'Bob Smith',     TO_DATE('1985-07-22', 'YYYY-MM-DD'), 8000.00,  'FALSE');
INSERT INTO Customers VALUES (3, 'Carol Davis',   TO_DATE('1955-11-10', 'YYYY-MM-DD'), 12000.00, 'FALSE');
INSERT INTO Customers VALUES (4, 'David Wilson',  TO_DATE('1990-01-05', 'YYYY-MM-DD'), 3000.00,  'FALSE');
INSERT INTO Customers VALUES (5, 'Eva Martinez',  TO_DATE('1950-06-28', 'YYYY-MM-DD'), 25000.00, 'FALSE');

INSERT INTO Loans VALUES (1, 1, 50000, 7.5, TO_DATE('2024-01-01', 'YYYY-MM-DD'), TO_DATE('2026-07-20', 'YYYY-MM-DD'));
INSERT INTO Loans VALUES (2, 2, 30000, 8.0, TO_DATE('2023-06-15', 'YYYY-MM-DD'), TO_DATE('2026-07-15', 'YYYY-MM-DD'));
INSERT INTO Loans VALUES (3, 3, 20000, 6.5, TO_DATE('2025-01-01', 'YYYY-MM-DD'), TO_DATE('2026-08-01', 'YYYY-MM-DD'));
INSERT INTO Loans VALUES (4, 4, 15000, 9.0, TO_DATE('2024-09-01', 'YYYY-MM-DD'), TO_DATE('2027-09-01', 'YYYY-MM-DD'));
INSERT INTO Loans VALUES (5, 5, 40000, 7.0, TO_DATE('2025-03-01', 'YYYY-MM-DD'), TO_DATE('2026-07-25', 'YYYY-MM-DD'));

COMMIT;

-- ============================================================
-- Scenario 1: Apply 1% discount on loan interest rates for 
--             customers above 60 years old.
-- ============================================================

DECLARE
    v_age NUMBER;
BEGIN
    FOR rec IN (SELECT c.CustomerID, c.Name, c.DOB, l.LoanID, l.InterestRate
                FROM Customers c
                JOIN Loans l ON c.CustomerID = l.CustomerID)
    LOOP
        -- Calculate age
        v_age := TRUNC(MONTHS_BETWEEN(SYSDATE, rec.DOB) / 12);

        IF v_age > 60 THEN
            -- Apply 1% discount to the interest rate
            UPDATE Loans
            SET InterestRate = InterestRate - 1
            WHERE LoanID = rec.LoanID;

            DBMS_OUTPUT.PUT_LINE('Discount applied for ' || rec.Name ||
                                 ' (Age: ' || v_age || '). New Interest Rate: ' ||
                                 (rec.InterestRate - 1) || '%');
        END IF;
    END LOOP;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Senior citizen discount processing complete.');
END;
/

-- ============================================================
-- Scenario 2: Set IsVIP to 'TRUE' for customers with balance 
--             over $10,000.
-- ============================================================

DECLARE
BEGIN
    FOR rec IN (SELECT CustomerID, Name, Balance FROM Customers)
    LOOP
        IF rec.Balance > 10000 THEN
            UPDATE Customers
            SET IsVIP = 'TRUE'
            WHERE CustomerID = rec.CustomerID;

            DBMS_OUTPUT.PUT_LINE(rec.Name || ' promoted to VIP status. Balance: $' ||
                                 rec.Balance);
        END IF;
    END LOOP;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('VIP status update complete.');
END;
/

-- ============================================================
-- Scenario 3: Send reminders for loans due within next 30 days.
-- ============================================================

DECLARE
    v_due_date DATE;
BEGIN
    FOR rec IN (SELECT l.LoanID, l.EndDate, c.Name, c.CustomerID
                FROM Loans l
                JOIN Customers c ON l.CustomerID = c.CustomerID
                WHERE l.EndDate BETWEEN SYSDATE AND SYSDATE + 30)
    LOOP
        DBMS_OUTPUT.PUT_LINE('REMINDER: Dear ' || rec.Name ||
                             ' (Customer ID: ' || rec.CustomerID || '), ' ||
                             'your loan (Loan ID: ' || rec.LoanID ||
                             ') is due on ' || TO_CHAR(rec.EndDate, 'DD-MON-YYYY') ||
                             '. Please ensure timely payment.');
    END LOOP;

    DBMS_OUTPUT.PUT_LINE('Loan reminder processing complete.');
END;
/
