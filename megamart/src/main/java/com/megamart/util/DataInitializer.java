package com.megamart.util;

import com.megamart.entity.Category;
import com.megamart.entity.Product;
import com.megamart.repository.CategoryRepository;
import com.megamart.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {

        // ✅ YE CHECK ZAROORI HAI — duplicate se bachata hai
        if (categoryRepository.count() > 0) {
            System.out.println("✅ Data already hai, skip kar raha hoon");
            return;
        }

        System.out.println("🚀 Data load ho raha hai...");

        // ── CATEGORIES ──
        Category electronics = new Category();
        electronics.setName("Electronics");
        electronics = categoryRepository.save(electronics);

        Category fashion = new Category();
        fashion.setName("Fashion");
        fashion = categoryRepository.save(fashion);

        Category beauty = new Category();
        beauty.setName("Beauty");
        beauty = categoryRepository.save(beauty);

        Category sports = new Category();
        sports.setName("Sports");
        sports = categoryRepository.save(sports);

        Category toys = new Category();
        toys.setName("Toys");
        toys = categoryRepository.save(toys);

        Category books = new Category();
        books.setName("Books");
        books = categoryRepository.save(books);

        Category grocery = new Category();
        grocery.setName("Grocery");
        grocery = categoryRepository.save(grocery);

        // ── ELECTRONICS ──
        productRepository.saveAll(Arrays.asList(
                p("Wireless Headphones","Noise cancelling headphones",2499,1999,50,"https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400","SoundCore",4.3,120,electronics),
                p("Smart Watch","Fitness tracking smartwatch",3999,3499,40,"https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400","FitPro",4.1,95,electronics),
                p("Laptop 15.6 inch","High performance laptop",49999,45999,15,"https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=400","TechBook",4.5,60,electronics),
                p("4K Smart TV 43 inch","Ultra HD smart television",32999,28999,20,"https://images.unsplash.com/photo-1593359677879-a4bb92f829d1?w=400","VisionMax",4.4,80,electronics),
                p("Wireless Mouse","Ergonomic wireless mouse",799,599,100,"https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=400","ClickTech",4.0,210,electronics),
                p("Mechanical Keyboard","RGB backlit keyboard",2999,2499,60,"https://images.unsplash.com/photo-1541140532154-b024d705b90a?w=400","KeyForce",4.2,75,electronics),
                p("Bluetooth Speaker","Portable waterproof speaker",1899,1499,70,"https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=400","BoomBox",4.0,140,electronics),
                p("DSLR Camera 24MP","Professional DSLR camera",44999,39999,10,"https://images.unsplash.com/photo-1502920917128-1aa500764cbd?w=400","PixelShot",4.6,30,electronics),
                p("Power Bank 20000mAh","Fast charging power bank",1599,1299,80,"https://images.unsplash.com/photo-1609091839311-d5365f9ff1c5?w=400","ChargeUp",4.1,165,electronics),
                p("Smartphone 128GB","Latest Android smartphone",21999,18999,30,"https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=400","PhoneX",4.3,200,electronics),
                p("Gaming Console","Next-gen gaming console",39999,34999,12,"https://images.unsplash.com/photo-1486401899868-0e435ed85128?w=400","GameZone",4.7,45,electronics),
                p("Tablet 10 inch","Lightweight Android tablet",18999,15999,25,"https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=400","TabPro",4.0,55,electronics),
                p("Wireless Earbuds","True wireless earbuds",3499,2999,90,"https://images.unsplash.com/photo-1572569511254-d8f925fe2cbb?w=400","AudioFit",4.2,180,electronics),
                p("External HDD 1TB","Portable storage drive",4499,3999,45,"https://images.unsplash.com/photo-1597872200969-2b65d56bd16b?w=400","DataSafe",4.1,70,electronics),
                p("Smart Speaker","Voice assistant speaker",4999,4499,35,"https://images.unsplash.com/photo-1543512214-318c7553f230?w=400","EchoHome",4.0,65,electronics),
                p("Action Camera 4K","Waterproof action camera",9999,8999,18,"https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f?w=400","GoShot",4.3,40,electronics),
                p("USB-C Hub 7in1","Multiport USB-C hub",1999,1599,55,"https://images.unsplash.com/photo-1591290619762-c4101b2a8f33?w=400","ConnectAll",3.9,50,electronics),
                p("Monitor 24 inch","Full HD IPS monitor",11999,9999,22,"https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=400","ViewClear",4.2,38,electronics),
                p("Wi-Fi Router 6","High speed Wi-Fi 6 router",3999,3299,38,"https://images.unsplash.com/photo-1606904825846-647eb07f5be2?w=400","NetSpeed",4.1,60,electronics),
                p("Webcam 1080p","HD webcam with mic",2299,1899,65,"https://images.unsplash.com/photo-1587826080692-f439065e1b6c?w=400","ClearView",3.8,42,electronics)
        ));

        // ── FASHION ──
        productRepository.saveAll(Arrays.asList(
                p("Men Cotton T-Shirt","Comfortable cotton t-shirt",699,499,100,"https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400","UrbanWear",4.0,150,fashion),
                p("Women Floral Dress","Summer floral midi dress",1699,1299,60,"https://images.unsplash.com/photo-1595777457583-95e059d581b8?w=400","BloomStyle",4.2,90,fashion),
                p("Men Denim Jacket","Classic slim fit jacket",2799,2199,40,"https://images.unsplash.com/photo-1551028719-00167b16eac5?w=400","DenimCo",4.3,70,fashion),
                p("Women Casual Top","Stylish printed top",899,699,80,"https://images.unsplash.com/photo-1496747611176-843222e1e57c?w=400","ChicWear",3.9,110,fashion),
                p("Men Formal Shirt","Slim fit formal shirt",1299,999,70,"https://images.unsplash.com/photo-1620012253295-c15cc3e65df4?w=400","FormalEdge",4.1,95,fashion),
                p("Women High Waist Jeans","Stretchable skinny jeans",1999,1599,55,"https://images.unsplash.com/photo-1541099649105-f69ad21f3246?w=400","DenimCo",4.2,130,fashion),
                p("Men Fleece Hoodie","Warm zip-up hoodie",1799,1399,50,"https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=400","WarmFit",4.0,80,fashion),
                p("Women Silk Saree","Elegant handwoven saree",2999,2499,30,"https://images.unsplash.com/photo-1610189844302-83b88c3e0d09?w=400","EthnicGlow",4.5,60,fashion),
                p("Men Track Pants","Dry-fit track pants",999,799,90,"https://images.unsplash.com/photo-1556906781-9a412961c28c?w=400","ActiveFit",3.8,100,fashion),
                p("Women Printed Kurti","Floral cotton kurti",1199,899,75,"https://images.unsplash.com/photo-1583391733956-6c78276477e2?w=400","EthnicGlow",4.1,85,fashion),
                p("Men Polo Shirt","Classic collar polo",1199,899,65,"https://images.unsplash.com/photo-1593032465175-481ac7f401a0?w=400","UrbanWear",4.2,75,fashion),
                p("Women Puffer Jacket","Winter hooded jacket",2799,2299,35,"https://images.unsplash.com/photo-1551488831-00ddcb6c6bd3?w=400","WarmFit",4.3,50,fashion),
                p("Men Cargo Shorts","Multi-pocket shorts",799,599,85,"https://images.unsplash.com/photo-1591195853828-11db59a44f6b?w=400","ChicWear",3.9,70,fashion),
                p("Women Leggings","High waist yoga leggings",699,549,100,"https://images.unsplash.com/photo-1506629905607-bb5269d09b2c?w=400","ActiveFit",4.0,120,fashion),
                p("Men Wool Sweater","Crew neck wool sweater",1899,1499,45,"https://images.unsplash.com/photo-1576566588028-4147f3842f27?w=400","WarmFit",4.1,55,fashion),
                p("Women Office Blazer","Formal single button blazer",3299,2799,25,"https://images.unsplash.com/photo-1591369822096-ffd140ec948f?w=400","FormalEdge",4.4,40,fashion),
                p("Men Cargo Pants","Loose fit cargo pants",1499,1199,55,"https://images.unsplash.com/photo-1517438476312-10d79c077509?w=400","UrbanWear",4.0,65,fashion),
                p("Women Midi Skirt","Flowy A-line skirt",999,799,60,"https://images.unsplash.com/photo-1583496661160-fb5886a13d77?w=400","ChicWear",3.8,48,fashion),
                p("Unisex Raincoat","Waterproof raincoat",1299,999,40,"https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?w=400","WeatherGuard",4.1,35,fashion),
                p("Men Linen Shirt","Breathable linen shirt",1399,1099,55,"https://images.unsplash.com/photo-1602810318383-e386cc2a3ccf?w=400","UrbanWear",4.0,45,fashion)
        ));

        // ── BEAUTY ──
        productRepository.saveAll(Arrays.asList(
                p("Vitamin C Face Serum","Brightening serum 30ml",799,649,80,"https://images.unsplash.com/photo-1620916566398-39f1143ab7be?w=400","GlowLab",4.4,200,beauty),
                p("Matte Lipstick Set","6 shades long lasting",599,449,120,"https://images.unsplash.com/photo-1586495777744-4e6232bf2177?w=400","ColorPop",4.2,180,beauty),
                p("Moisturizing Face Cream","SPF 30 daily moisturizer",699,549,90,"https://images.unsplash.com/photo-1556228578-0d85b1a4d571?w=400","SkinGlow",4.3,150,beauty),
                p("Eyeshadow Palette","12 color shimmer palette",899,699,70,"https://images.unsplash.com/photo-1512496015851-a90fb38ba796?w=400","ColorPop",4.1,130,beauty),
                p("Hair Growth Serum","Anti hair fall serum 100ml",999,799,60,"https://images.unsplash.com/photo-1571781926291-c477ebfd024b?w=400","HairPro",4.5,95,beauty),
                p("Liquid Foundation","Full coverage 30ml",849,699,75,"https://images.unsplash.com/photo-1522335789203-aabd1fc54bc9?w=400","GlowLab",4.0,110,beauty),
                p("Charcoal Face Wash","Deep cleansing 100ml",349,299,100,"https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?w=400","SkinGlow",4.2,160,beauty),
                p("Rose Water Toner","Pure rose water 200ml",299,249,110,"https://images.unsplash.com/photo-1598440947619-2c35fc9aa908?w=400","NatureBloom",4.3,140,beauty),
                p("Floral Perfume 100ml","Long lasting eau de parfum",1499,1199,45,"https://images.unsplash.com/photo-1541643600914-78b084683702?w=400","ScentPure",4.4,75,beauty),
                p("Waterproof Kajal","Smudge proof eyeliner",199,149,150,"https://images.unsplash.com/photo-1583241800698-e8ab01830a66?w=400","ColorPop",4.1,220,beauty),
                p("Keratin Hair Mask","Deep repair mask 200g",649,499,65,"https://images.unsplash.com/photo-1527799820374-dcf8d9d4a388?w=400","HairPro",4.3,85,beauty),
                p("Body Lotion SPF15","Whitening body lotion 400ml",449,349,80,"https://images.unsplash.com/photo-1607006344380-b6775a0824a7?w=400","SkinGlow",4.0,100,beauty),
                p("Nail Polish Set","6 piece gel polish set",399,299,90,"https://images.unsplash.com/photo-1604654894610-df63bc536371?w=400","ColorPop",3.9,70,beauty),
                p("Sunscreen SPF50","Broad spectrum 60ml",549,449,85,"https://images.unsplash.com/photo-1556228578-8c89e6adf883?w=400","SkinGlow",4.5,120,beauty),
                p("Beard Growth Oil","Natural beard oil 50ml",499,399,55,"https://images.unsplash.com/photo-1621607512022-6aecc4fed814?w=400","ManGroome",4.2,60,beauty),
                p("Micellar Water","Gentle makeup remover 200ml",399,299,70,"https://images.unsplash.com/photo-1556228720-195a672e8a03?w=400","NatureBloom",4.1,80,beauty),
                p("Under Eye Cream","Dark circle cream 15ml",699,549,50,"https://images.unsplash.com/photo-1620916566398-39f1143ab7be?w=400","GlowLab",4.3,65,beauty),
                p("Compact Powder","Oil control powder",449,349,75,"https://images.unsplash.com/photo-1583241475880-083f84372725?w=400","ColorPop",4.0,90,beauty),
                p("Anti Dandruff Shampoo","Zinc formula 200ml",299,249,100,"https://images.unsplash.com/photo-1585751119414-ef2636f8aede?w=400","HairPro",4.2,130,beauty),
                p("BB Cream 5in1","Tinted BB cream SPF 30ml",599,479,60,"https://images.unsplash.com/photo-1522335789203-aabd1fc54bc9?w=400","GlowLab",4.1,75,beauty)
        ));

        // ── SPORTS ──
        productRepository.saveAll(Arrays.asList(
                p("Men Running Shoes","Lightweight mesh shoes",2499,1999,60,"https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400","SprintX",4.3,140,sports),
                p("Yoga Mat Anti-Slip","6mm thick non-slip mat",999,799,80,"https://images.unsplash.com/photo-1601925228086-cf40da9c9a8e?w=400","FlexFit",4.4,160,sports),
                p("Dumbbell Set 10kg","Rubber coated hex pair",1799,1499,40,"https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=400","IronCore",4.5,90,sports),
                p("Cricket Bat","Kashmir willow full size",1299,999,35,"https://images.unsplash.com/photo-1531415074968-036ba1b575da?w=400","PlayOn",4.2,70,sports),
                p("Football Size 5","Match football FIFA",899,699,55,"https://images.unsplash.com/photo-1614632537423-1e6c2e7e0aab?w=400","SportZone",4.1,100,sports),
                p("Badminton Racket Set","Aluminum racket pair",799,599,70,"https://images.unsplash.com/photo-1626224583764-f87db24ac4ea?w=400","PlayOn",4.0,85,sports),
                p("Cycling Helmet","Adult adjustable helmet",1199,899,45,"https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400","SafeRide",4.3,50,sports),
                p("Resistance Bands Set","5 piece fabric bands",599,449,90,"https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=400","FlexFit",4.2,110,sports),
                p("Skipping Rope","Steel cable speed rope",399,299,100,"https://images.unsplash.com/photo-1571019613576-2b22c76fd955?w=400","SprintX",4.0,130,sports),
                p("Sports Bottle 1L","Stainless steel BPA free",499,399,120,"https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=400","HydraFit",4.1,150,sports),
                p("Gym Gloves","Anti-slip workout gloves",499,399,80,"https://images.unsplash.com/photo-1617337952809-4a56cb696a44?w=400","IronCore",3.9,65,sports),
                p("Tennis Racket","Graphite beginner racket",1599,1299,30,"https://images.unsplash.com/photo-1622279457486-62dcc4a431d6?w=400","PlayOn",4.2,40,sports),
                p("Knee Cap Support","Compression knee pair",399,299,95,"https://images.unsplash.com/photo-1571731956672-f2b94d7dd0cb?w=400","SafeRide",4.1,75,sports),
                p("Swimming Goggles","Anti-fog UV goggles",599,499,60,"https://images.unsplash.com/photo-1576013551627-0cc20b96c2a7?w=400","AquaPro",4.3,55,sports),
                p("Basketball","Rubber outdoor size 7",999,799,40,"https://images.unsplash.com/photo-1546519638405-a9f9c1f0e8e3?w=400","SportZone",4.0,60,sports),
                p("Treadmill Home","Foldable 3HP motor",24999,21999,10,"https://images.unsplash.com/photo-1576678927484-cc907957088c?w=400","IronCore",4.4,25,sports),
                p("Protein Shaker 700ml","BPA free blender bottle",349,299,100,"https://images.unsplash.com/photo-1622979135225-d2ba269cf1ac?w=400","HydraFit",4.0,80,sports),
                p("Foam Roller","Deep tissue roller 30cm",699,549,55,"https://images.unsplash.com/photo-1599058945522-28d584b6f0ff?w=400","FlexFit",4.2,45,sports),
                p("Volleyball","Indoor outdoor with net",1199,899,35,"https://images.unsplash.com/photo-1612872087720-bb876e2e67d1?w=400","SportZone",4.1,38,sports),
                p("Sports Socks 3 pair","Cushioned ankle socks",299,249,150,"https://images.unsplash.com/photo-1586350977771-b3b0abd50c82?w=400","SprintX",3.8,90,sports)
        ));

        // ── TOYS ──
        productRepository.saveAll(Arrays.asList(
                p("LEGO Blocks 500pcs","Colorful building blocks",999,799,60,"https://images.unsplash.com/photo-1587654780291-39c9404d746b?w=400","BrickFun",4.6,120,toys),
                p("Remote Control Car","Fast RC rechargeable car",1299,999,45,"https://images.unsplash.com/photo-1594736797933-d0501ba2fe65?w=400","SpeedKid",4.3,90,toys),
                p("Baby Rattle Set 6pcs","Soft BPA free rattles",499,399,80,"https://images.unsplash.com/photo-1515488042361-ee00e0ddd4e4?w=400","TinyJoy",4.4,100,toys),
                p("Barbie Doll Set","Fashion doll accessories",799,649,70,"https://images.unsplash.com/photo-1559715541-5daf8a0296d0?w=400","DreamPlay",4.2,80,toys),
                p("Wooden Puzzle 100pcs","Educational jigsaw puzzle",699,549,55,"https://images.unsplash.com/photo-1606092195730-5d7b9af1efc5?w=400","BrainBox",4.5,65,toys),
                p("Nerf Blaster Gun","Foam dart blaster 20 darts",999,799,50,"https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400","NerfZone",4.1,75,toys),
                p("Play Kitchen Set","Pretend cooking toy set",1499,1199,35,"https://images.unsplash.com/photo-1530325553241-4f6e7690cf36?w=400","FunHome",4.3,55,toys),
                p("Dinosaur Figurine Set","12 piece dino figures",599,499,65,"https://images.unsplash.com/photo-1606159068539-43f36b99d1b2?w=400","DinoWorld",4.4,85,toys),
                p("Crayons 64 Colors","Wax crayon set kids",349,299,100,"https://images.unsplash.com/photo-1513542789411-b6a5d4f31634?w=400","ColorKid",4.2,110,toys),
                p("Stuffed Teddy Bear","Super soft plush bear",799,649,75,"https://images.unsplash.com/photo-1558618047-3c8c76ca7d13?w=400","HugBuddy",4.5,90,toys),
                p("Hot Wheels Car Set","20 die-cast car collection",1199,999,40,"https://images.unsplash.com/photo-1594736797933-d0501ba2fe65?w=400","SpeedKid",4.3,70,toys),
                p("Family Board Game","Classic 2-6 players game",899,699,45,"https://images.unsplash.com/photo-1611996575749-79a3a250f948?w=400","BrainBox",4.1,60,toys),
                p("Magnetic Drawing Board","Kids doodle drawing pad",499,399,85,"https://images.unsplash.com/photo-1596461404969-9ae70f2830c1?w=400","BrainBox",4.4,95,toys),
                p("Kids Doctor Kit","Pretend play doctor set",699,549,60,"https://images.unsplash.com/photo-1607619056574-7b8d3ee536b2?w=400","FunHome",4.2,50,toys),
                p("Sand Play Beach Set","Mold and bucket play set",399,299,70,"https://images.unsplash.com/photo-1530325553241-4f6e7690cf36?w=400","TinyJoy",4.0,45,toys),
                p("Rubik Cube 3x3","Speed cube smooth rotation",299,249,110,"https://images.unsplash.com/photo-1500462918058-0ef8a7cee9e4?w=400","BrainBox",4.3,130,toys),
                p("Mini Drone Kids","Easy fly LED drone",1999,1699,25,"https://images.unsplash.com/photo-1473968512647-3e447244af8f?w=400","SkyKid",4.1,35,toys),
                p("Water Gun Pump","Large capacity water gun",449,349,80,"https://images.unsplash.com/photo-1602526431959-a24b24e46437?w=400","FunHome",4.2,60,toys),
                p("Kids Cycle 16 inch","With training wheels",4999,4299,20,"https://images.unsplash.com/photo-1532298229144-0ec0c57515c7?w=400","RideKid",4.5,40,toys),
                p("Clay Modeling Kit","Air dry clay 24 colors",549,449,65,"https://images.unsplash.com/photo-1513542789411-b6a5d4f31634?w=400","ColorKid",4.3,55,toys)
        ));

        // ── BOOKS ──
        productRepository.saveAll(Arrays.asList(
                p("The Alchemist","Paulo Coelho inspirational",299,199,100,"https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400","HarperCollins",4.8,500,books),
                p("Atomic Habits","James Clear habits book",399,299,80,"https://images.unsplash.com/photo-1512820790803-83ca734da794?w=400","Penguin",4.9,450,books),
                p("Rich Dad Poor Dad","Robert Kiyosaki finance",349,249,90,"https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=400","Plata",4.7,380,books),
                p("Wings of Fire","APJ Abdul Kalam autobiography",249,199,120,"https://images.unsplash.com/photo-1497633762265-9d179a990aa6?w=400","Universities Press",4.8,420,books),
                p("The Power of Now","Eckhart Tolle spiritual",299,229,70,"https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400","New World Library",4.6,200,books),
                p("Think and Grow Rich","Napoleon Hill success",199,149,100,"https://images.unsplash.com/photo-1512820790803-83ca734da794?w=400","Fingerprint",4.7,310,books),
                p("Harry Potter Box Set","Complete 7 book series",2999,2399,30,"https://images.unsplash.com/photo-1481627834876-b7833e8f5570?w=400","Bloomsbury",4.9,600,books),
                p("Ikigai","Japanese purpose of life",249,199,85,"https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=400","Penguin",4.6,280,books),
                p("Deep Work","Cal Newport focus book",349,279,65,"https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400","Piatkus",4.5,150,books),
                p("Zero to One","Peter Thiel startup book",399,299,55,"https://images.unsplash.com/photo-1512820790803-83ca734da794?w=400","Virgin Books",4.6,180,books),
                p("NCERT Physics Class 12","Physics Part 1 and 2",299,249,150,"https://images.unsplash.com/photo-1497633762265-9d179a990aa6?w=400","NCERT",4.5,200,books),
                p("Maths Olympiad Guide","Complete olympiad guide",449,349,45,"https://images.unsplash.com/photo-1481627834876-b7833e8f5570?w=400","Arihant",4.4,80,books),
                p("The 5AM Club","Robin Sharma morning book",299,229,70,"https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400","HarperCollins",4.5,170,books),
                p("Wren and Martin Grammar","English grammar book",349,279,90,"https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=400","S Chand",4.6,250,books),
                p("The Subtle Art","Mark Manson self help",299,249,80,"https://images.unsplash.com/photo-1512820790803-83ca734da794?w=400","HarperOne",4.4,190,books),
                p("Sherlock Holmes Complete","Arthur Conan Doyle works",599,449,40,"https://images.unsplash.com/photo-1481627834876-b7833e8f5570?w=400","Wordsworth",4.7,130,books),
                p("Python Programming","Learn Python for beginners",499,399,60,"https://images.unsplash.com/photo-1497633762265-9d179a990aa6?w=400","OReilly",4.5,110,books),
                p("Sapiens","Yuval Harari human history",449,349,55,"https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400","Vintage",4.8,300,books),
                p("Good to Great","Jim Collins business book",349,279,45,"https://images.unsplash.com/photo-1512820790803-83ca734da794?w=400","Random House",4.5,120,books),
                p("Ramayana Illustrated","Full Valmiki Ramayana",799,649,35,"https://images.unsplash.com/photo-1481627834876-b7833e8f5570?w=400","Amar Chitra",4.7,85,books)
        ));

        // ── GROCERY ──
        productRepository.saveAll(Arrays.asList(
                p("Basmati Rice 5kg","Premium aged basmati rice",699,599,100,"https://images.unsplash.com/photo-1586201375761-83865001e31c?w=400","India Gate",4.4,200,grocery),
                p("Whole Wheat Atta 5kg","Stone ground wheat flour",299,249,120,"https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=400","Aashirvaad",4.2,180,grocery),
                p("Sunflower Oil 1L","Refined sunflower oil",189,159,90,"https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=400","Fortune",4.1,150,grocery),
                p("Toor Dal 1kg","Split pigeon peas dal",169,139,85,"https://images.unsplash.com/photo-1610725664285-7c57e6eea3a6?w=400","Tata Sampann",4.3,95,grocery),
                p("Sugar 1kg","Refined white sugar",59,49,150,"https://images.unsplash.com/photo-1581441363689-1f3c3c414635?w=400","Uttam",4.0,110,grocery),
                p("CTC Tea Powder 500g","Strong CTC premium tea",249,199,95,"https://images.unsplash.com/photo-1597481499750-3e6b22637e12?w=400","Tata Tea",4.5,220,grocery),
                p("Filter Coffee 200g","South Indian coffee blend",299,249,70,"https://images.unsplash.com/photo-1559056199-641a0ac8b55e?w=400","Bru",4.4,130,grocery),
                p("Iodized Salt 1kg","Double fortified salt",29,25,200,"https://images.unsplash.com/photo-1518110925495-7e3a25fcaa92?w=400","Tata Salt",4.0,80,grocery),
                p("Turmeric Powder 200g","Pure farm fresh turmeric",109,89,110,"https://images.unsplash.com/photo-1615485290382-441e4d049cb5?w=400","Everest",4.2,90,grocery),
                p("Red Chilli Powder 200g","Hot spicy chilli powder",119,99,100,"https://images.unsplash.com/photo-1583119022894-919a68a3d0e3?w=400","Everest",4.1,85,grocery),
                p("Pure Honey 500g","Raw natural forest honey",349,299,60,"https://images.unsplash.com/photo-1587049352846-4a222e784d38?w=400","Dabur",4.6,100,grocery),
                p("Peanut Butter 500g","Creamy no sugar peanut butter",399,349,55,"https://images.unsplash.com/photo-1567945716310-4745a6b7844c?w=400","Sundrop",4.3,75,grocery),
                p("Cornflakes 500g","Crunchy multigrain flakes",249,199,75,"https://images.unsplash.com/photo-1521483451900-cc78a2f81bf2?w=400","Kelloggs",4.0,60,grocery),
                p("Milk Powder 500g","Full cream spray dried",329,279,65,"https://images.unsplash.com/photo-1550583724-b2692b85b150?w=400","Nestle",4.2,70,grocery),
                p("Durum Wheat Pasta 500g","Italian style pasta",129,99,80,"https://images.unsplash.com/photo-1551462147-37885acc36f1?w=400","Borges",4.1,65,grocery),
                p("Tomato Ketchup 1kg","Rich tangy ketchup",179,149,90,"https://images.unsplash.com/photo-1607301406259-dfb186e15de8?w=400","Heinz",4.0,95,grocery),
                p("Glucose Biscuits 400g","Classic energy biscuits",59,49,130,"https://images.unsplash.com/photo-1558961363-fa8fdf82db35?w=400","Parle",3.9,140,grocery),
                p("Mixed Dry Fruits 250g","Cashew almond raisin mix",449,399,50,"https://images.unsplash.com/photo-1599599810769-bcde5a160d32?w=400","Happilo",4.4,55,grocery),
                p("Extra Virgin Olive Oil","Cold pressed olive oil 500ml",499,449,40,"https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=400","Figaro",4.5,48,grocery),
                p("Green Tea 25 bags","Antioxidant green tea bags",219,179,70,"https://images.unsplash.com/photo-1627435601361-ec25f5b1d0e5?w=400","Lipton",4.3,50,grocery)
        ));

        System.out.println("✅ Data load complete!");
        System.out.println("📦 Categories: " + categoryRepository.count());
        System.out.println("🛍️ Products: " + productRepository.count());
    }

    // ── Helper Method ──
    private Product p(String name, String desc, double price, double disc,
                      int stock, String img, String brand,
                      double rating, int reviews, Category cat) {
        Product pr = new Product();
        pr.setName(name);
        pr.setDescription(desc);
        pr.setPrice(price);
        pr.setDiscountedPrice(disc);
        pr.setStock(stock);
        pr.setImageUrl(img);
        pr.setBrand(brand);
        pr.setRating(rating);
        pr.setTotalReviews(reviews);
        pr.setCategory(cat);
        return pr;
    }
}