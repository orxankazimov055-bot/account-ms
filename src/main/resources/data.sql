INSERT INTO users (first_name, last_name, email, password, role, created_at) VALUES
                                                                                 ('Admin', 'Adminov', 'admin@bank.az', '$2a$10$biAopMGcqQbjFJn2gKSCr.F7WqWcgnCsiB.hFQbutvopT.8iYw8MS', 'ADMIN', NOW()),
                                                                                 ('Ali', 'Aliyev', 'ali@mail.az', '$2a$10$biAopMGcqQbjFJn2gKSCr.F7WqWcgnCsiB.hFQbutvopT.8iYw8MS', 'USER', NOW()),
                                                                                 ('Leyla', 'Mammadova', 'leyla@mail.az', '$2a$10$biAopMGcqQbjFJn2gKSCr.F7WqWcgnCsiB.hFQbutvopT.8iYw8MS', 'USER', NOW()),
                                                                                 ('Murad', 'Huseynov', 'murad@mail.az', '$2a$10$biAopMGcqQbjFJn2gKSCr.F7WqWcgnCsiB.hFQbutvopT.8iYw8MS', 'USER', NOW()),
                                                                                 ('Nigar', 'Hasanova', 'nigar@mail.az', '$2a$10$biAopMGcqQbjFJn2gKSCr.F7WqWcgnCsiB.hFQbutvopT.8iYw8MS', 'USER', NOW())
    ON CONFLICT (email) DO NOTHING;

INSERT INTO accounts (account_number, currency, balance, status, user_id, created_at)
SELECT v.num, v.cur, v.bal, v.st, u.id, NOW()
FROM (VALUES
          ('AZ1000000000000001', 'AZN', 1500.00, 'ACTIVE',  'ali@mail.az'),
          ('AZ1000000000000002', 'USD',  800.00, 'ACTIVE',  'ali@mail.az'),
          ('AZ1000000000000003', 'AZN', 2500.50, 'ACTIVE',  'leyla@mail.az'),
          ('AZ1000000000000004', 'EUR',  300.00, 'BLOCKED', 'leyla@mail.az'),
          ('AZ1000000000000005', 'AZN',  120.00, 'ACTIVE',  'murad@mail.az'),
          ('AZ1000000000000006', 'USD', 5000.00, 'ACTIVE',  'nigar@mail.az'),
          ('AZ1000000000000007', 'AZN',    0.00, 'CLOSED',  'nigar@mail.az'),
          ('AZ1000000000000008', 'AZN', 9999.99, 'ACTIVE',  'admin@bank.az')
     ) AS v(num, cur, bal, st, email)
         JOIN users u ON u.email = v.email
    ON CONFLICT (account_number) DO NOTHING;