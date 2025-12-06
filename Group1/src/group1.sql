CREATE DATABASE IF NOT EXISTS contact_management;
USE contact_management;

CREATE TABLE IF NOT EXISTS users (
                                     user_id INT AUTO_INCREMENT PRIMARY KEY,
                                     username VARCHAR(50) UNIQUE NOT NULL,
                                     password_hash VARCHAR(255) NOT NULL,
                                     name VARCHAR(100) NOT NULL,
                                     surname VARCHAR(100) NOT NULL,
                                     role VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS contacts (
                                        contact_id INT AUTO_INCREMENT PRIMARY KEY,
                                        first_name VARCHAR(100) NOT NULL,
                                        middle_name VARCHAR(100),
                                        last_name VARCHAR(100) NOT NULL,
                                        nickname VARCHAR(100),
                                        phone_primary VARCHAR(20) NOT NULL,
                                        phone_secondary VARCHAR(20),
                                        email VARCHAR(150) NOT NULL UNIQUE,
                                        linkedin_url VARCHAR(255),
                                        birth_date DATE NOT NULL
);

TRUNCATE TABLE contacts;




INSERT INTO contacts (first_name, middle_name, last_name, nickname, phone_primary, phone_secondary, email, linkedin_url, birth_date) VALUES
                                                                                                                                         ('Nalan', NULL, 'Naz', 'Nalan', '5555678905', '5555551111', 'nalan.naz@example.com', 'NULL', '1992-04-27'),
                                                                                                                                         ('Dündar', NULL, 'Dil', 'Dündar', '5555678904', NULL, 'dundar.dil@example.com', 'linkedin.com/in/dundar', '1992-06-09'),
                                                                                                                                         ('Gökhan', 'Gökalp', 'Günsür', 'Gökhan', '55558901237', NULL, 'gokhan.gunsur@example.com', 'linkedin.com/in/gokhan', '1990-08-11'),
                                                                                                                                         ('Pelin', NULL, 'Güzel', 'Pelin', '5554567892', NULL, 'pelin.guzel@example.com', 'linkedin.com/in/pelin', '1992-02-28'),
                                                                                                                                         ('Furkan', 'Kaan', 'Erten', 'Furkan', '5557890124', NULL, 'furkan.erten@example.com', 'linkedin.com/in/furkan', '1996-07-19'),
                                                                                                                                         ('Veysel', 'Vedat', 'Kemaneci', 'Veysel', '5559012347', NULL, 'veysel.kemaneci@example.com', 'linkedin.com/in/veysel', '1988-07-12'),
                                                                                                                                         ('Ebubekir', NULL, 'Kırmızı', 'Ebubekir', '5559012345', NULL, 'ebubekir.kirmizi@example.com', 'linkedin.com/in/ebubekir', '1986-01-09'),
                                                                                                                                         ('Sinem', NULL, 'Yalçın', 'Sinem', '5553456789', NULL, 'sinem.yalcin@example.com', 'linkedin.com/in/sinem', '1991-03-15'),
                                                                                                                                         ('Barış', NULL, 'Çelik', 'Barış', '5552345678', NULL, 'baris.celik@example.com', 'linkedin.com/in/baris', '1993-11-22'),
                                                                                                                                         ('Aslı', NULL, 'Demir', 'Aslı', '5551234567', NULL, 'asli.demir@example.com', 'linkedin.com/in/asli', '1994-05-10'),
                                                                                                                                         ('Can', NULL, 'Kaya', 'Can', '5556789012', NULL, 'can.kaya@example.com', 'linkedin.com/in/can', '1990-12-01'),
                                                                                                                                         ('Ece', NULL, 'Arslan', 'Ece', '5557890123', NULL, 'ece.arslan@example.com', 'linkedin.com/in/ece', '1993-07-21'),
                                                                                                                                         ('Mert', NULL, 'Yılmaz', 'Mert', '5558901234', NULL, 'mert.yilmaz@example.com', 'linkedin.com/in/mert', '1992-09-15'),
                                                                                                                                         ('Zeynep', NULL, 'Öztürk', 'Zeynep', '5559012345', NULL, 'zeynep.ozturk@example.com', 'linkedin.com/in/zeynep', '1991-10-30'),
                                                                                                                                         ('Ahmet', NULL, 'Şahin', 'Ahmet', '5550123456', NULL, 'ahmet.sahin@example.com', 'linkedin.com/in/ahmet', '1990-01-01'),
                                                                                                                                         ('Elif', NULL, 'Korkmaz', 'Elif', '5551234567', NULL, 'elif.korkmaz@example.com', 'linkedin.com/in/elif', '1992-04-15'),
                                                                                                                                         ('Burak', NULL, 'Aydın', 'Burak', '5552345678', NULL, 'burak.aydin@example.com', 'linkedin.com/in/burak', '1993-06-20'),
                                                                                                                                         ('Merve', NULL, 'Polat', 'Merve', '5553456789', NULL, 'merve.polat@example.com', 'linkedin.com/in/merve', '1994-08-25'),
                                                                                                                                         ('Emre', NULL, 'Çetin', 'Emre', '5554567890', NULL, 'emre.cetin@example.com', 'linkedin.com/in/emre', '1991-09-10'),
                                                                                                                                         ('Seda', NULL, 'Güneş', 'Seda', '5555678901', NULL, 'seda.gunes@example.com', 'linkedin.com/in/seda', '1992-03-05'),
                                                                                                                                         ('Tuna', NULL, 'Yıldız', 'Tuna', '5556789012', NULL, 'tuna.yildiz@example.com', 'linkedin.com/in/tuna', '1993-12-12'),
                                                                                                                                         ('Aylin', NULL, 'Kara', 'Aylin', '5557890123', NULL, 'aylin.kara@example.com', 'linkedin.com/in/aylin', '1994-01-20'),
                                                                                                                                         ('Cem', NULL, 'Bozkurt', 'Cem', '5558901234', NULL, 'cem.bozkurt@example.com', 'linkedin.com/in/cem', '1992-11-11'),
                                                                                                                                         ('Derya', NULL, 'Çakır', 'Derya', '5559012345', NULL, 'derya.cakir@example.com', 'linkedin.com/in/derya', '1993-03-03'),
                                                                                                                                         ('Hakan', NULL, 'Kılıç', 'Hakan', '5550123456', NULL, 'hakan.kilic@example.com', 'linkedin.com/in/hakan', '1990-07-07'),
                                                                                                                                         ('Leyla', NULL, 'Özdemir', 'Leyla', '5551234567', NULL, 'leyla.ozdemir@example.com', 'linkedin.com/in/leyla', '1991-05-15'),
                                                                                                                                         ('Onur', NULL, 'Arı', 'Onur', '5552345678', NULL, 'onur.ari@example.com', 'linkedin.com/in/onur', '1992-08-22'),
                                                                                                                                         ('Pınar', NULL, 'Yılmaz', 'Pınar', '5553456789', NULL, 'pinar.yilmaz@example.com', 'linkedin.com/in/pinar', '1993-10-10'),
                                                                                                                                         ('Suat', NULL, 'Kurt', 'Suat', '5554567890', NULL, 'suat.kurt@example.com', 'linkedin.com/in/suat', '1994-12-01'),
                                                                                                                                         ('Yasemin', NULL, 'Demirtaş', 'Yasemin', '5555678901', NULL, 'yasemin.demirtas@example.com', 'linkedin.com/in/yasemin', '1992-06-15'),
                                                                                                                                         ('Zeki', NULL, 'Acar', 'Zeki', '5556789012', NULL, 'zeki.acar@example.com', 'linkedin.com/in/zeki', '1993-09-09'),
                                                                                                                                         ('Selin', NULL, 'Taş', 'Selin', '5557890123', NULL, 'selin.tas@example.com', 'linkedin.com/in/selin', '1994-04-04'),
                                                                                                                                         ('Kaan', NULL, 'Yücel', 'Kaan', '5558901234', NULL, 'kaaan.yucel@example.com', 'linkedin.com/in/kaan', '1992-10-10'),
                                                                                                                                         ('Ebru', NULL, 'Şimşek', 'Ebru', '5559012345', NULL, 'ebru.simsek@example.com', 'linkedin.com/in/ebru', '1993-11-11'),
                                                                                                                                         ('Murat', NULL, 'Gül', 'Murat', '5550123456', NULL, 'murat.gul@example.com', 'linkedin.com/in/murat', '1990-05-05'),
                                                                                                                                         ('Nazlı', NULL, 'Kaya', 'Nazlı', '5551234567', NULL, 'nazli.kaya@example.com', 'linkedin.com/in/nazli', '1991-02-02'),
                                                                                                                                         ('Ozan', NULL, 'Demir', 'Ozan', '5552345678', NULL, 'ozan.demir@example.com', 'linkedin.com/in/ozan', '1992-07-07'),
                                                                                                                                         ('Sibel', NULL, 'Ateş', 'Sibel', '5553456789', NULL, 'sibel.ates@example.com', 'linkedin.com/in/sibel', '1993-08-08'),
                                                                                                                                         ('Tolga', NULL, 'Yaman', 'Tolga', '5554567890', NULL, 'tolga.yaman@example.com', 'linkedin.com/in/tolga', '1994-09-09'),
                                                                                                                                         ('Umut', NULL, 'Kara', 'Umut', '5555678901', NULL, 'umut.kara@example.com', 'linkedin.com/in/umut', '1992-12-12'),
                                                                                                                                         ('Vildan', NULL, 'Çelik', 'Vildan', '5556789012', NULL, 'vildan.celik@example.com', 'linkedin.com/in/vildan', '1993-03-03'),
                                                                                                                                         ('Yigit', NULL, 'Polat', 'Yigit', '5557890123', NULL, 'yigit.polat@example.com', 'linkedin.com/in/yigit', '1994-05-05'),
                                                                                                                                         ('Zehra', NULL, 'Gül', 'Zehra', '5558901234', NULL, 'zehra.gul@example.com', 'linkedin.com/in/zehra', '1992-11-11'),
                                                                                                                                         ('Ali', NULL, 'Kurt', 'Ali', '5559012345', NULL, 'ali.kurt@example.com', 'linkedin.com/in/ali', '1993-07-07'),
                                                                                                                                         ('Buse', NULL, 'Aydın', 'Buse', '5550123456', NULL, 'buse.aydin@example.com', 'linkedin.com/in/buse', '1994-01-01'),
                                                                                                                                         ('Cihan', NULL, 'Taş', 'Cihan', '5551234567', NULL, 'cihan.tas@example.com', 'linkedin.com/in/cihan', '1992-03-03'),
                                                                                                                                         ('Deniz', NULL, 'Yücel', 'Deniz', '5552345678', NULL, 'deniz.yucel@example.com', 'linkedin.com/in/deniz', '1993-06-06'),
                                                                                                                                         ('Ekin', NULL, 'Şimşek', 'Ekin', '5553456789', NULL, 'ekin.simsek@example.com', 'linkedin.com/in/ekin', '1994-07-07'),
                                                                                                                                         ('Feyza', NULL, 'Gül', 'Feyza', '5554567890', NULL, 'feyza.gul@example.com', 'linkedin.com/in/feyza', '1992-08-08'),
                                                                                                                                         ('Gizem', NULL, 'Kaya', 'Gizem', '5555678901', NULL, 'gizem.kaya@example.com', 'linkedin.com/in/gizem', '1993-09-09');