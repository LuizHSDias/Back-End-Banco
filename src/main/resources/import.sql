INSERT INTO tb_cliente (nome, email, cpf, telefone, login, senha, nivel_acesso) VALUES ('Mariana Silva', 'mariana.silva@email.com', '23498765432', '(11) 99988-1234', 'mariana', '$2a$10$ZQDZDXqV/LKQTq13NKJ2aeUmrxV787/U1BSEfXS.pGPu0Sd9CgYX6', 'ADMIN');
INSERT INTO tb_cliente (nome, email, cpf, telefone, login, senha, nivel_acesso) VALUES ('Carlos Alberto', 'carlos.alberto@email.com', '32112345678', '(21) 98877-6543', 'carlos', '$2a$10$ZQDZDXqV/LKQTq13NKJ2aeUmrxV787/U1BSEfXS.pGPu0Sd9CgYX6', 'CLIENTE');
INSERT INTO tb_cliente (nome, email, cpf, telefone, login, senha, nivel_acesso) VALUES ('Fernanda Rocha', 'fernanda.rocha@email.com', '45678912300', '(61) 99876-5432', 'fernanda', '$2a$10$ZQDZDXqV/LKQTq13NKJ2aeUmrxV787/U1BSEfXS.pGPu0Sd9CgYX6', 'CLIENTE');
INSERT INTO tb_cliente (nome, email, cpf, telefone, login, senha, nivel_acesso) VALUES ('João Pedro', 'joao.pedro@email.com', '56789023411', '(41) 91234-5678', 'joao', '$2a$10$ZQDZDXqV/LKQTq13NKJ2aeUmrxV787/U1BSEfXS.pGPu0Sd9CgYX6', 'CLIENTE');
INSERT INTO tb_cliente (nome, email, cpf, telefone, login, senha, nivel_acesso) VALUES ('Ana Beatriz', 'ana.beatriz@email.com', '67890134522', '(71) 92345-6789', 'anab', '$2a$10$ZQDZDXqV/LKQTq13NKJ2aeUmrxV787/U1BSEfXS.pGPu0Sd9CgYX6', 'CLIENTE');
INSERT INTO tb_cliente (nome, email, cpf, telefone, login, senha, nivel_acesso) VALUES ('Rafael Lima', 'rafael.lima@email.com', '78901245633', '(81) 93456-7890', 'rafael', '$2a$10$ZQDZDXqV/LKQTq13NKJ2aeUmrxV787/U1BSEfXS.pGPu0Sd9CgYX6', 'CLIENTE');

INSERT INTO tb_conta (numero, saldo, limite_credito, chave_pix, id_cliente) VALUES ('MA-1001', 1500.00, 500.00, 'mariana.silva@email.com', 1);
INSERT INTO tb_conta (numero, saldo, limite_credito, chave_pix, id_cliente) VALUES ('CA-1002', 3200.00, 1000.00, 'carlos.alberto@email.com', 2);
INSERT INTO tb_conta (numero, saldo, limite_credito, chave_pix, id_cliente) VALUES ('FE-1003', 2750.50, 750.00, 'fernanda.rocha@email.com', 3);
INSERT INTO tb_conta (numero, saldo, limite_credito, chave_pix, id_cliente) VALUES ('JO-1004', 500.00, 300.00, 'joao.pedro@email.com', 4);
INSERT INTO tb_conta (numero, saldo, limite_credito, chave_pix, id_cliente) VALUES ('AN-1005', 4200.00, 1500.00, 'ana.beatriz@email.com', 5);
INSERT INTO tb_conta (numero, saldo, limite_credito, chave_pix, id_cliente) VALUES ('RA-1006', 890.75, 400.00, 'rafael.lima@email.com', 6);

-- Lançamentos para a conta 1001 (Mariana)
INSERT INTO tb_lancamento (valor, tipo, operacao, id_conta) VALUES (500.00, 'CREDITO', 'DEPOSITO', 1);
INSERT INTO tb_lancamento (valor, tipo, operacao, id_conta) VALUES (200.00, 'DEBITO', 'SAQUE', 1);

-- Lançamentos para a conta 1002 (Carlos)
INSERT INTO tb_lancamento (valor, tipo, operacao, id_conta) VALUES (1000.00, 'CREDITO', 'TRANSFERENCIA', 2);
INSERT INTO tb_lancamento (valor, tipo, operacao, id_conta) VALUES (250.00, 'DEBITO', 'SAQUE', 2);

-- Lançamentos para a conta 1003 (Fernanda)
INSERT INTO tb_lancamento (valor, tipo, operacao, id_conta) VALUES (300.50, 'CREDITO', 'DEPOSITO', 3);

-- Lançamentos para a conta 1005 (Ana Beatriz)
INSERT INTO tb_lancamento (valor, tipo, operacao, id_conta) VALUES (500.00, 'DEBITO', 'TRANSFERENCIA', 5);
INSERT INTO tb_lancamento (valor, tipo, operacao, id_conta) VALUES (700.00, 'CREDITO', 'DEPOSITO', 5);

-- Acessos da Mariana (conta 1)
INSERT INTO tb_historico(id_conta, data_acesso, ip_acesso) VALUES (1, '2025-07-30', '192.168.0.101');

INSERT INTO tb_historico(id_conta, data_acesso, ip_acesso) VALUES (1, '2025-07-31', '201.45.123.88');

-- Acessos do Carlos (conta 2)
INSERT INTO tb_historico(id_conta, data_acesso, ip_acesso) VALUES (2, '2025-07-31', '172.16.5.20');

-- Acessos da Fernanda (conta 3)
INSERT INTO tb_historico(id_conta, data_acesso, ip_acesso) VALUES (3, '2025-07-31', '2804:14c:87:8b49::1');

-- Acesso da Ana Beatriz (conta 5)
INSERT INTO tb_historico(id_conta, data_acesso, ip_acesso) VALUES (5, '2025-07-31', '10.0.0.5');