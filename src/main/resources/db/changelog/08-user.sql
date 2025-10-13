INSERT INTO public.role (id, name)
VALUES (DEFAULT, 'USER');

INSERT INTO public.role (id, name)
VALUES (DEFAULT, 'ADMIN');

INSERT INTO public."user" (id, username, password, role_id, email, status)
VALUES (DEFAULT, 'user', 'password', 1, 'user@user.io', 'A');

