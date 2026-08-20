-- ACCOUNTS
INSERT INTO "Account" ("id", "accountType")
VALUES
    ('ACC001', 'STANDARD'),
    ('ACC002', 'PREMIUM'),
    ('ACC003', 'GOLD'),
    ('ACC004', 'STANDARD');


-- TRANSACTIONS
INSERT INTO "Transaction"
("id", "createdAt", "transactionType", "amount", "reason", "accountId")
VALUES
    ('TRX001', '2026-08-20 09:00:00+03', 'IN', 150000.00, 'Salary deposit', 'ACC001'),
    ('TRX002', '2026-08-20 10:30:00+03', 'OUT', 25000.00, 'Grocery purchase', 'ACC002'),
    ('TRX003', '2026-08-20 12:15:00+03', 'IN', 50000.00, 'Bank transfer', 'ACC003'),
    ('TRX004', '2026-08-20 14:00:00+03', 'OUT', 10000.00, 'Online payment', 'ACC001');