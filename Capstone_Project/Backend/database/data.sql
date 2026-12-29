-- Fictional educational listings, fresh demo only. Auth startup must create admin id=1 then demo agent id=2.
-- Do not run over an existing database with different user IDs.
INSERT IGNORE INTO real_properties.properties
 (id,agent_id,title,description,city,locality,address,lat,lng,bhk,type,purpose,price,status)
 VALUES
 (1,2,'Riverside 2BHK Apartment','Fictional educational sample with two bedrooms, living area and balcony.','Vijayawada','Benz Circle','Sample Road near Benz Circle',16.4972,80.6480,2,'APARTMENT','RENT',18000.00,'AVAILABLE'),
 (2,2,'Central Park 2BHK Apartment','Fictional educational sale listing, two bedrooms and parking.','Vijayawada','Moghalrajpuram','Sample Lane in Moghalrajpuram',16.5082,80.6311,2,'APARTMENT','SALE',5200000.00,'AVAILABLE'),
 (3,2,'Three Bedroom Townhouse','Fictional sample house for sale.','Vijayawada','Patamata','Sample Colony in Patamata',16.4890,80.6600,3,'HOUSE','SALE',9500000.00,'AVAILABLE');
-- The search projection is seeded once, subsequently maintained by Kafka property-events.
INSERT IGNORE INTO real_search.search_listings
 (id,agent_id,title,description,city,locality,address,lat,lng,bhk,type,purpose,price,status)
 SELECT id,agent_id,title,description,city,locality,address,lat,lng,bhk,type,purpose,price,status FROM real_properties.properties WHERE id BETWEEN 1 AND 3;
