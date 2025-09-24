INSERT INTO patient (name, gender, birth_date, email, blood_group)
VALUES
    ('Mohamed Khalid', 'MALE', '2000-11-26', 'mohamed@gmail.com', 'O_POSITIVE'),
    ('Bhanu Priya HL', 'FEMALE', '2000-02-01', 'bhanu@gmail.com', 'O_POSITIVE'),
    ('Bariki Ambika', 'FEMALE', '2000-05-09', 'ambika@gmail.com', 'A_POSITIVE'),
    ('Nawaz Khan', 'MALE', '2000-05-22', 'nawaz@gmail.com', 'A_POSITIVE'),
    ('Kavya Siddesh', 'FEMALE', '1999-11-03', 'kavya@gmail.com', 'O_POSITIVE'),
    ('Test Patient', 'MALE', '1999-11-03', 'test@gmail.com', 'O_POSITIVE');

INSERT INTO doctor (name, specialization, email)
VALUES
    ('Dr. Rakesh Mehta', 'Cardiology', 'rakesh.mehta@gmail.com'),
    ('Dr. Sneha Kapoor', 'Dermatology', 'sneha.kapoor@gmail.com'),
    ('Dr. Mohamed Khalid', 'Orthopedics', 'mohamed.khalid@gmail.com');

INSERT INTO appointment (appointment_time, reason, doctor_id, patient_id)
VALUES
    ('2025-07-01 10:30:00', 'General Checkup', 1, 2),
    ('2025-07-02 11:00:00', 'Skin Rash', 2, 2),
    ('2025-07-03 09:45:00', 'Knee Pain', 3, 3),
    ('2025-07-04 14:00:00', 'Follow-up Visit', 1, 1),
    ('2025-07-05 16:15:00', 'Consultation', 1, 4),
    ('2025-07-06 08:30:00', 'Allergy Treatment', 2, 5);