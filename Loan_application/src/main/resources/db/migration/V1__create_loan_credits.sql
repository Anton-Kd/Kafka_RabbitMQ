CREATE TABLE CREDITS (
    id BIGINT PRIMARY KEY,
    loan_amount DECIMAL(10, 2) NOT NULL,
    loan_term BIGINT NOT NULL,
    user_income DECIMAL(10, 2) NOT NULL,
    credit_loan DECIMAL(10, 2) NOT NULL,
    rating BIGINT,
    status VARCHAR(20) DEFAULT 'IN_PROCESSING'
);

insert into public.credits
  values (1,50000,12,30000,10000,23),
         (2,100000,12,3000,13000,33)




