create table plants(
	plant_id INT auto_increment primary key,
    scientific_name VARCHAR(100) NOT NULL,
    common_name VARCHAR(100),
    family VARCHAR(100)
);

create table characteristics(
	char_id INT auto_increment primary key,
    trait VARCHAR(50),
    description TEXT
);

create table plant_characteristics(
	plant_id INT,
    char_id INT,
    value VARCHAR(50),
    primary KEY(plant_id, char_id),
    foreign KEY(plant_id) REFERENCES plants(plant_id) ON DELETE CASCADE,
    foreign KEY(char_id) REFERENCES characteristics(char_id) ON DELETE CASCADE
);

INSERT INTO plants (scientific_name, common_name, family) VALUES 
('Monstera deliciosa', 'Swiss Cheese Plant', 'Araceae'),
('Lavandula angustifolia', 'English Lavender', 'Lamiaceae'),
('Ficus elastica', 'Rubber Plant', 'Moraceae'),
('Adiantum capillus-veneris', 'Maidenhair Fern', 'Pteridaceae');

INSERT INTO characteristics (trait, description) VALUES 
('Light Requirement', 'The amount of sunlight needed for optimal growth.'),
('Watering Frequency', 'How often the soil needs moisture.'),
('Toxicity', 'Whether the plant is poisonous to pets or humans.'),
('Growth Rate', 'How fast the plant reaches maturity.');

INSERT INTO plant_characteristics (plant_id, char_id, value) VALUES 
(1, 1, 'Indirect Bright Light'),
(1, 3, 'Toxic to cats/dogs'),    
(2, 1, 'Full Sun'),               
(2, 2, 'Once a week'),            
(4, 2, 'Keep soil moist');        