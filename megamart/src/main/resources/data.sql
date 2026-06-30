INSERT IGNORE INTO categories (name) VALUES ('Electronics');
INSERT IGNORE INTO categories (name) VALUES ('Fashion');
INSERT IGNORE INTO categories (name) VALUES ('Beauty');
INSERT IGNORE INTO categories (name) VALUES ('Sports');
INSERT IGNORE INTO categories (name) VALUES ('Toys');
INSERT IGNORE INTO categories (name) VALUES ('Books');
INSERT IGNORE INTO categories (name) VALUES ('Grocery');

-- Electronics (category_id = 1)
INSERT IGNORE INTO products (name, description, price, discounted_price, stock, brand, rating, image_url, category_id) VALUES
('Samsung Galaxy S24 Ultra', '6.8 inch, 200MP Camera, 5000mAh battery', 124999, 109999, 50, 'Samsung', 4.5, 'https://images.unsplash.com/photo-1610945415295-d9bbf067e59c?w=400&q=80', 1),
('Apple iPhone 15 Pro Max', 'A17 Pro chip, 48MP camera, Titanium', 159900, 149900, 30, 'Apple', 4.8, 'https://images.unsplash.com/photo-1695048133142-1a20484d2569?w=400&q=80', 1),
('OnePlus Nord CE 3 Lite', '108MP Camera, 5000mAh, 67W charging', 19999, 17999, 100, 'OnePlus', 4.3, 'https://images.unsplash.com/photo-1585060544812-6b45742d762f?w=400&q=80', 1),
('Sony WH-1000XM5 Headphones', 'Noise cancellation, 30hr battery', 29990, 24990, 75, 'Sony', 4.7, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400&q=80', 1),
('Apple MacBook Air M3', '13 inch, 8GB RAM, 256GB SSD', 114900, 109900, 25, 'Apple', 4.8, 'https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=400&q=80', 1),
('Samsung 65 inch 4K TV', 'Crystal 4K, HDR, Smart TV', 74990, 64990, 20, 'Samsung', 4.4, 'https://images.unsplash.com/photo-1593359677879-a4bb92f829d1?w=400&q=80', 1),
('boAt Rockerz 255 Pro', 'Bluetooth earphones, 40hr battery', 1499, 999, 200, 'boAt', 4.2, 'https://images.unsplash.com/photo-1484704849700-f032a568e944?w=400&q=80', 1),
('Lenovo IdeaPad Slim 3', '15.6 inch, Intel i5, 8GB RAM', 45990, 42990, 40, 'Lenovo', 4.3, 'https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=400&q=80', 1),
('Canon EOS R50 Camera', '24.2MP, 4K Video, Mirrorless', 64995, 59995, 15, 'Canon', 4.6, 'https://images.unsplash.com/photo-1502920917128-1aa500764cbd?w=400&q=80', 1),
('Realme Buds Air 5 Pro', 'ANC, 50dB noise cancellation', 4999, 3999, 150, 'Realme', 4.1, 'https://images.unsplash.com/photo-1590658268037-6bf12165a8df?w=400&q=80', 1);

-- Fashion (category_id = 2)
INSERT IGNORE INTO products (name, description, price, discounted_price, stock, brand, rating, image_url, category_id) VALUES
('Nike Air Max 270 Shoes', 'Running shoes, Air cushioning', 12995, 9999, 80, 'Nike', 4.5, 'https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400&q=80', 2),
('Levis 511 Slim Fit Jeans', 'Slim fit, stretch denim', 3999, 2499, 120, 'Levis', 4.4, 'https://images.unsplash.com/photo-1541099649105-f69ad21f3246?w=400&q=80', 2),
('Puma Men Graphic T-Shirt', 'Regular fit, 100% cotton', 1499, 799, 200, 'Puma', 4.1, 'https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400&q=80', 2),
('W Women Kurta Set', 'Cotton kurta with palazzo', 2499, 1799, 90, 'W', 4.3, 'https://images.unsplash.com/photo-1583391733956-6c78276477e2?w=400&q=80', 2),
('Adidas Ultraboost 22', 'Running shoes, Boost midsole', 17999, 14999, 60, 'Adidas', 4.6, 'https://images.unsplash.com/photo-1608231387042-66d1773070a5?w=400&q=80', 2),
('H&M Oversized Hoodie', 'Cotton blend, kangaroo pocket', 2999, 1999, 150, 'H&M', 4.2, 'https://images.unsplash.com/photo-1556821840-3a63f15732ce?w=400&q=80', 2),
('Zara Floral Dress', 'Midi length, V neck, floral print', 3990, 2990, 70, 'Zara', 4.3, 'https://images.unsplash.com/photo-1515372039744-b8f02a3ae446?w=400&q=80', 2),
('Raymond Formal Shirt', 'Full sleeve, cotton, slim fit', 1999, 1499, 100, 'Raymond', 4.2, 'https://images.unsplash.com/photo-1603252109303-2751441dd157?w=400&q=80', 2),
('Woodland Trekking Shoes', 'Waterproof, ankle support', 4995, 3995, 55, 'Woodland', 4.4, 'https://images.unsplash.com/photo-1520316587275-5e4f06f355e8?w=400&q=80', 2),
('Van Heusen Chinos', 'Slim fit, stretch fabric', 2499, 1799, 85, 'Van Heusen', 4.2, 'https://images.unsplash.com/photo-1473966968600-fa801b869a1a?w=400&q=80', 2);

-- Beauty (category_id = 3)
INSERT IGNORE INTO products (name, description, price, discounted_price, stock, brand, rating, image_url, category_id) VALUES
('Lakme 9to5 Primer Lipstick', 'Matte finish, long lasting 16hr', 799, 599, 300, 'Lakme', 4.2, 'https://images.unsplash.com/photo-1586495777744-4e6232bf4e91?w=400&q=80', 3),
('LOreal Paris Serum', 'Hyaluronic acid, anti aging 30ml', 1299, 999, 150, 'LOreal', 4.4, 'https://images.unsplash.com/photo-1620916566398-39f1143ab7be?w=400&q=80', 3),
('Maybelline Fit Me Foundation', 'Natural finish, buildable coverage', 599, 449, 200, 'Maybelline', 4.3, 'https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=400&q=80', 3),
('Neutrogena Face Wash', 'Oil free, salicylic acid 175ml', 499, 399, 250, 'Neutrogena', 4.5, 'https://images.unsplash.com/photo-1556228578-8c89e6adf883?w=400&q=80', 3),
('Forest Essentials Face Cream', 'Ayurvedic, saffron almond 50gm', 2495, 1995, 80, 'Forest Essentials', 4.6, 'https://images.unsplash.com/photo-1611080626919-7cf5a9dbab12?w=400&q=80', 3),
('Biotique Bio Honey Gel', 'Refreshing foaming face wash 100ml', 199, 149, 400, 'Biotique', 4.1, 'https://images.unsplash.com/photo-1571781926291-c477ebfd024b?w=400&q=80', 3),
('VLCC Diamond Facial Kit', 'Brightening, anti tan, 7 step', 799, 599, 100, 'VLCC', 4.2, 'https://images.unsplash.com/photo-1522338242992-e1a54906a8da?w=400&q=80', 3),
('Dove Body Lotion', 'Deep moisture, 48hr nourishment 250ml', 299, 249, 350, 'Dove', 4.4, 'https://images.unsplash.com/photo-1608248543803-ba4f8c70ae0b?w=400&q=80', 3),
('Mamaearth Vitamin C Serum', 'Brightening, anti pollution 30ml', 699, 549, 180, 'Mamaearth', 4.3, 'https://images.unsplash.com/photo-1617897903246-719242758050?w=400&q=80', 3),
('Nykaa Cosmetics Kajal', 'Intense black, waterproof', 299, 249, 500, 'Nykaa', 4.2, 'https://images.unsplash.com/photo-1631214524020-3c69f5c69d55?w=400&q=80', 3);

-- Sports (category_id = 4)
INSERT IGNORE INTO products (name, description, price, discounted_price, stock, brand, rating, image_url, category_id) VALUES
('Nivia Storm Football', 'Size 5, PU material, match quality', 699, 549, 100, 'Nivia', 4.4, 'https://images.unsplash.com/photo-1508098682722-e99c43a406b2?w=400&q=80', 4),
('Yonex Badminton Racket', 'Isometric head, graphite, 85gm', 2999, 2499, 60, 'Yonex', 4.6, 'https://images.unsplash.com/photo-1626224583764-f87db24ac4ea?w=400&q=80', 4),
('Cosco Cricket Bat', 'Kashmir willow, full size', 1499, 1199, 45, 'Cosco', 4.2, 'https://images.unsplash.com/photo-1531415074968-036ba1b575da?w=400&q=80', 4),
('Decathlon Yoga Mat', '6mm thick, non slip, carry strap', 999, 799, 150, 'Decathlon', 4.5, 'https://images.unsplash.com/photo-1592432678016-e910b452f9a2?w=400&q=80', 4),
('Adidas Running Shorts', 'Moisture wicking, quick dry', 1299, 999, 120, 'Adidas', 4.3, 'https://images.unsplash.com/photo-1591195853828-11db59a44f43?w=400&q=80', 4),
('Wildcraft Rucksack 45L', 'Waterproof, laptop compartment', 2499, 1999, 55, 'Wildcraft', 4.4, 'https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=400&q=80', 4),
('SG Cricket Helmet', 'ABS shell, foam lining, adjustable', 1999, 1699, 40, 'SG', 4.3, 'https://images.unsplash.com/photo-1540747913346-19e32dc3e97e?w=400&q=80', 4),
('Strauss Gym Gloves', 'Anti slip, breathable, wrist support', 599, 449, 200, 'Strauss', 4.1, 'https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=400&q=80', 4),
('Nike Water Bottle 1L', 'BPA free, insulated, stainless steel', 1499, 1199, 90, 'Nike', 4.4, 'https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=400&q=80', 4),
('Boldfit Resistance Bands', 'Set of 5, latex, home workout', 799, 599, 175, 'Boldfit', 4.2, 'https://images.unsplash.com/photo-1598289431512-b97b0917affc?w=400&q=80', 4);

-- Toys (category_id = 5)
INSERT IGNORE INTO products (name, description, price, discounted_price, stock, brand, rating, image_url, category_id) VALUES
('LEGO Classic Creative Bricks', '1500 pieces, multicolor, age 4+', 3499, 2799, 60, 'LEGO', 4.8, 'https://images.unsplash.com/photo-1587654780291-39c9404d746b?w=400&q=80', 5),
('Hot Wheels 20 Car Gift Pack', 'Die cast cars, collectible, age 3+', 999, 799, 120, 'Hot Wheels', 4.5, 'https://images.unsplash.com/photo-1594787317571-2a4b3f6e9e0c?w=400&q=80', 5),
('Barbie Dreamhouse', '3 story, 8 rooms, 70+ accessories', 12999, 9999, 25, 'Barbie', 4.7, 'https://images.unsplash.com/photo-1559715745-e1b33a271c8f?w=400&q=80', 5),
('Remote Control Car', '2.4GHz, 4WD, 1:16 scale', 2499, 1999, 80, 'Generic', 4.3, 'https://images.unsplash.com/photo-1581235720704-06d3acfcb36f?w=400&q=80', 5),
('Play-Doh 10 Color Set', 'Non toxic, modeling compound', 799, 599, 200, 'Play-Doh', 4.6, 'https://images.unsplash.com/photo-1566140967404-b8b3932483f5?w=400&q=80', 5),
('Funskool Monopoly', 'Classic board game, age 8+', 999, 799, 90, 'Funskool', 4.5, 'https://images.unsplash.com/photo-1611996575749-79a3a250f948?w=400&q=80', 5),
('Nerf Elite Blaster', 'Fires 27m, 12 dart clip, age 8+', 2999, 2499, 45, 'Nerf', 4.4, 'https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400&q=80', 5),
('Rubik Cube 3x3', 'Original, smooth rotation', 599, 449, 300, 'Rubik', 4.6, 'https://images.unsplash.com/photo-1577401239170-897942555fb3?w=400&q=80', 5),
('Crayola 64 Crayons', 'Built in sharpener, bright colors', 699, 549, 250, 'Crayola', 4.5, 'https://images.unsplash.com/photo-1513364776144-60967b0f800f?w=400&q=80', 5),
('UNO Card Game', 'Classic card game, 108 cards', 399, 299, 400, 'Mattel', 4.7, 'https://images.unsplash.com/photo-1585504198199-20277593b94f?w=400&q=80', 5);

-- Books (category_id = 6)
INSERT IGNORE INTO products (name, description, price, discounted_price, stock, brand, rating, image_url, category_id) VALUES
('Atomic Habits', 'Build good habits, break bad ones', 399, 299, 200, 'Penguin', 4.8, 'https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=400&q=80', 6),
('The Alchemist', 'Inspirational novel, Paulo Coelho', 299, 199, 300, 'HarperCollins', 4.7, 'https://images.unsplash.com/photo-1512820790803-83ca734da794?w=400&q=80', 6),
('Rich Dad Poor Dad', 'Financial literacy, investment mindset', 350, 249, 250, 'Plata', 4.6, 'https://images.unsplash.com/photo-1553729459-efe14ef6055d?w=400&q=80', 6),
('Harry Potter Box Set', 'All 7 books, paperback', 2999, 2299, 80, 'Bloomsbury', 4.9, 'https://images.unsplash.com/photo-1474932430478-367dbb6832c1?w=400&q=80', 6),
('Wings of Fire APJ Kalam', 'Autobiography, inspirational', 299, 199, 400, 'Universities Press', 4.8, 'https://images.unsplash.com/photo-1543002588-bfa74002ed7e?w=400&q=80', 6),
('Zero to One Peter Thiel', 'Startup secrets, innovation', 499, 349, 150, 'Crown Business', 4.5, 'https://images.unsplash.com/photo-1497633762265-9d179a990aa6?w=400&q=80', 6),
('The Psychology of Money', 'Timeless lessons on wealth', 399, 299, 180, 'Jaico', 4.7, 'https://images.unsplash.com/photo-1491841573634-28140fc7ced7?w=400&q=80', 6),
('Ikigai Japanese Secret', 'Long and happy life, purpose', 299, 199, 220, 'Penguin', 4.6, 'https://images.unsplash.com/photo-1456513080510-7bf3a84b82f8?w=400&q=80', 6),
('Deep Work Cal Newport', 'Focus, distraction free productivity', 449, 349, 130, 'Piatkus', 4.5, 'https://images.unsplash.com/photo-1434030216411-0b793f4b4173?w=400&q=80', 6),
('Think and Grow Rich', 'Napoleon Hill, success principles', 199, 149, 500, 'Fingerprint', 4.6, 'https://images.unsplash.com/photo-1461360370896-922624d12aa1?w=400&q=80', 6);

-- Grocery (category_id = 7)
INSERT IGNORE INTO products (name, description, price, discounted_price, stock, brand, rating, image_url, category_id) VALUES
('Aashirvaad Atta 10kg', 'Whole wheat, superior quality', 389, 349, 500, 'Aashirvaad', 4.7, 'https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=400&q=80', 7),
('Tata Sampann Chana Dal 5kg', 'Unpolished, high protein', 499, 449, 400, 'Tata', 4.6, 'https://images.unsplash.com/photo-1585032226651-759b368d7246?w=400&q=80', 7),
('Amul Butter 500gm', 'Pasteurized, table butter', 299, 279, 600, 'Amul', 4.8, 'https://images.unsplash.com/photo-1589985270826-4b7bb135bc9d?w=400&q=80', 7),
('Saffola Gold Oil 5L', 'Blended edible oil, heart healthy', 999, 899, 300, 'Saffola', 4.5, 'https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=400&q=80', 7),
('Maggi Noodles 12 Pack', '70gm each, masala flavor', 199, 179, 800, 'Nestle', 4.6, 'https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=400&q=80', 7),
('Bournvita 1kg Jar', 'Chocolate malt drink, calcium', 499, 449, 350, 'Cadbury', 4.7, 'https://images.unsplash.com/photo-1542990253-0d0f5be5f0ed?w=400&q=80', 7),
('Fortune Rice 26kg', 'Premium basmati, long grain', 1599, 1499, 200, 'Fortune', 4.5, 'https://images.unsplash.com/photo-1536304993881-ff86e0c9b6b0?w=400&q=80', 7),
('Haldiram Bhujia 1kg', 'Crispy namkeen, party pack', 399, 349, 250, 'Haldiram', 4.6, 'https://images.unsplash.com/photo-1599490659213-e2b9527bd087?w=400&q=80', 7),
('Red Label Tea 1kg', 'Natural care, Tulsi Ginger', 449, 399, 450, 'Brooke Bond', 4.7, 'https://images.unsplash.com/photo-1564890369478-c89ca6d9cde9?w=400&q=80', 7),
('Kissan Mixed Fruit Jam 1kg', 'Real fruit pieces, no artificial color', 299, 249, 300, 'Kissan', 4.4, 'https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=400&q=80', 7);
