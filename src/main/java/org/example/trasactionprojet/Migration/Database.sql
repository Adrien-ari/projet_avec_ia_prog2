-- =========================================================
-- 1. Create the database
-- =========================================================

CREATE DATABASE transaction_database;


-- =========================================================
-- 2. Connect to the database
-- =========================================================
-- Run this only in psql:
-- \c transaction_database


-- =========================================================
-- 3. Create the enumerations FIRST
-- =========================================================

CREATE TYPE "AccountType" AS ENUM (
    'STANDARD',
    'PREMIUM',
    'GOLD'
);

CREATE TYPE "TransactionType" AS ENUM (
    'IN',
    'OUT'
);


-- =========================================================
-- 4. Create Account table
-- =========================================================

CREATE TABLE "Account" (
                           "id" VARCHAR(255) PRIMARY KEY,
                           "accountType" "AccountType" NOT NULL
);


-- =========================================================
-- 5. Create Transaction table
-- =========================================================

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