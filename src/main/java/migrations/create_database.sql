
CREATE DATABASE transaction_database;
CREATE TYPE "AccountType" AS ENUM (
    'STANDARD',
    'PREMIUM',
    'GOLD'
);
CREATE TYPE "TransactionType" AS ENUM (
    'IN',
    'OUT'
);


CREATE TABLE "Account" (
                           "id" VARCHAR(255) PRIMARY KEY,
                           "accountType" "AccountType" NOT NULL
);

CREATE TABLE "Transaction" (
                               "id" VARCHAR(255) PRIMARY KEY,
                               "createdAt" TIMESTAMP WITH TIME ZONE NOT NULL,
                               "transactionType" "TransactionType" NOT NULL,
                               "amount" NUMERIC NOT NULL,
                               "reason" VARCHAR(255),
                               "accountId" VARCHAR(255) NOT NULL,

                               CONSTRAINT "fk_transaction_account"
                                   FOREIGN KEY ("accountId")
                                       REFERENCES "Account" ("id")
);