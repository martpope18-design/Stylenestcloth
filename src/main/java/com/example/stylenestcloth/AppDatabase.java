package com.example.stylenestcloth;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Product.class, CartItem.class, Order.class}, version = 11, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract ProductDao productDao();
    public abstract CartDao cartDao();
    public abstract OrderDao orderDao();

    private static volatile AppDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "stylenest_database")
                            .fallbackToDestructiveMigration()
                            .addCallback(sRoomDatabaseCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    private static final RoomDatabase.Callback sRoomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            databaseWriteExecutor.execute(() -> {
                ProductDao dao = INSTANCE.productDao();
                
                // 1. Shoes (11 GenZ items)
                dao.insert(new Product("Cloud Runner Sneakers", "Aesthetic chunky sneakers with gold accents.", 5800.0, "https://images.unsplash.com/photo-1542291026-7eec264c27ff", "Shoes", "38,39,40,41,42"));
                dao.insert(new Product("Cyber Platform Boots", "High-top boots with techwear aesthetics.", 7500.0, "https://images.unsplash.com/photo-1605812383198-0b1750df1d02", "Shoes", "40,41,42,43"));
                dao.insert(new Product("Vintage Canvas Lows", "Classic cream canvas for a retro look.", 2500.0, "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77", "Shoes", "37,38,39,40"));
                dao.insert(new Product("Suede Street Loafers", "Minimalist suede loafers for urban wear.", 4200.0, "https://images.unsplash.com/photo-1449505278894-297fdb3edbc1", "Shoes", "41,42,43"));
                dao.insert(new Product("Aesthetic Mesh Trainers", "Breathable mesh with neon detailing.", 3500.0, "https://images.unsplash.com/photo-1542291026-7eec264c27ff", "Shoes", "40,41,42"));
                dao.insert(new Product("Black Out Combat Boots", "Durable leather boots with thick soles.", 6800.0, "https://images.unsplash.com/photo-1638247025967-b4e38f787b76", "Shoes", "41,42,43,44"));
                dao.insert(new Product("Retro Runner 90s", "Multi-color paneled running shoes.", 4800.0, "https://images.unsplash.com/photo-1549298916-b41d501d3772", "Shoes", "39,40,41,42"));
                dao.insert(new Product("Minimalist Slide Ons", "Easy-wear summer slides in matte black.", 1800.0, "https://images.unsplash.com/photo-1560769629-975ec94e6a86", "Shoes", "38,40,42"));
                dao.insert(new Product("Gold Sole Sneakers", "Limited edition white leather with gold soles.", 6000.0, "https://images.unsplash.com/photo-1542291026-7eec264c27ff", "Shoes", "40,41,42"));
                dao.insert(new Product("Street Court Highs", "Professional grade streetwear basketball shoes.", 5200.0, "https://images.unsplash.com/photo-1549298916-b41d501d3772", "Shoes", "42,43,44"));
                dao.insert(new Product("Platform Mary Janes", "Chunky gloss black shoes for a Y2K vibe.", 5800.0, "https://images.unsplash.com/photo-1543163521-1bf539c55dd2", "Shoes", "36,37,38,39"));

                // 2. Trousers (11 items)
                dao.insert(new Product("Slim Fit Chinos", "Classic khaki with a modern tailored cut.", 3800.0, "https://images.unsplash.com/photo-1473966968600-fa801b869a1a", "Trousers", "30,32,34"));
                dao.insert(new Product("Baggy Cargo Pants", "Extra wide leg with 8 utility pockets.", 4500.0, "https://images.unsplash.com/photo-1594633312681-425c7b97ccd1", "Trousers", "S,M,L,XL"));
                dao.insert(new Product("Distressed Skate Jeans", "Heavy wash denim with knee rips.", 4200.0, "https://images.unsplash.com/photo-1541099649105-f69ad21f3246", "Trousers", "30,32,34,36"));
                dao.insert(new Product("Parachute Tech Pants", "Lightweight nylon with adjustable toggles.", 3900.0, "https://images.unsplash.com/photo-1624378439575-d8705ad7ae80", "Trousers", "XS,S,M,L"));
                dao.insert(new Product("Pleated Urban Slacks", "Grey melange trousers for a chic look.", 5200.0, "https://images.unsplash.com/photo-1506629082955-511b1aa562c8", "Trousers", "32,34,36"));
                dao.insert(new Product("Corduroy Wide Legs", "Retro brown corduroy with a high waist.", 4800.0, "https://images.unsplash.com/photo-1565084888279-aca607ecce0c", "Trousers", "28,30,32,34"));
                dao.insert(new Product("Linen Tailored Pants", "Breathable white linen for warm climates.", 3500.0, "https://images.unsplash.com/photo-1594932224828-99e001df58b8", "Trousers", "30,32,34"));
                dao.insert(new Product("Cyber Joggers", "Reflective piping with techwear straps.", 4600.0, "https://images.unsplash.com/photo-1552902865-b72c031ac5ea", "Trousers", "M,L,XL"));
                dao.insert(new Product("Vintage Mom Jeans", "Classic 90s silhouette in light blue.", 3800.0, "https://images.unsplash.com/photo-1541099649105-f69ad21f3246", "Trousers", "24,26,28,30"));
                dao.insert(new Product("Velvet Flare Trousers", "Deep burgundy velvet with a dramatic flare.", 5000.0, "https://images.unsplash.com/photo-1565084888279-aca607ecce0c", "Trousers", "S,M,L"));
                dao.insert(new Product("Checks Print Jeggings", "Comfortable stretch fabric with punk print.", 2800.0, "https://images.unsplash.com/photo-1624378439575-d8705ad7ae80", "Trousers", "XS,S,M,L"));

                // 3. Dresses (11 items)
                dao.insert(new Product("Satin Midi Dress", "Glossy emerald satin with cowl neck.", 6500.0, "https://images.unsplash.com/photo-1539008835270-33151465c910", "Dresses", "S,M,L"));
                dao.insert(new Product("Floral Fairy Gown", "Sheer layers with intricate floral embroidery.", 8500.0, "https://images.unsplash.com/photo-1572804013307-a9a11d980335", "Dresses", "XS,S,M"));
                dao.insert(new Product("Black Corset Mini", "Structured top with a flowy skirt.", 4800.0, "https://images.unsplash.com/photo-1515372039744-b8f02a3ae446", "Dresses", "S,M,L"));
                dao.insert(new Product("Boho Maxi Dress", "Tiered dress with balloon sleeves.", 5200.0, "https://images.unsplash.com/photo-1496747611176-843222e1e57c", "Dresses", "M,L,XL"));
                dao.insert(new Product("Mesh Overlay Bodycon", "Cyberprint mesh over a solid slip.", 3500.0, "https://images.unsplash.com/photo-1485230895905-ec40ba36b9bc", "Dresses", "S,M"));
                dao.insert(new Product("Denim Pinafore", "Classic blue denim with silver hardware.", 3200.0, "https://images.unsplash.com/photo-1512436991641-6745cdb1723f", "Dresses", "S,M,L,XL"));
                dao.insert(new Product("Pleated Satin Slip", "Minimalist white satin for a clean look.", 4000.0, "https://images.unsplash.com/photo-1566174053879-31528523f8ae", "Dresses", "S,M,L"));
                dao.insert(new Product("Velvet Wrap Gown", "Elegant evening dress in royal blue.", 7200.0, "https://images.unsplash.com/photo-1539008835270-33151465c910", "Dresses", "M,L,XL"));
                dao.insert(new Product("Gingham Summer Dress", "Cute red and white check pattern.", 2900.0, "https://images.unsplash.com/photo-1572804013307-a9a11d980335", "Dresses", "XS,S,M,L"));
                dao.insert(new Product("Abstract Print Sun Dress", "Colorful visuals for a beach vibe.", 3100.0, "https://images.unsplash.com/photo-1544005313-94ddf0286df2", "Dresses", "S,M,L"));
                dao.insert(new Product("Silk Evening Gown", "Floor length silk with gold detailing.", 9500.0, "https://images.unsplash.com/photo-1518831959646-742c3a14ebf7", "Dresses", "M,L"));

                // 4. Shirts (11 items)
                dao.insert(new Product("Urban Linen Shirt", "White breathable linen with boxy fit.", 3500.0, "https://images.unsplash.com/photo-1523381210434-271e8be1f52b", "Shirts", "M,L,XL"));
                dao.insert(new Product("Boxy Graphic Tee", "Heavy cotton with futuristic print.", 2200.0, "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab", "Shirts", "S,M,L,XL"));
                dao.insert(new Product("Cropped Baby Tee", "Aesthetic fit with y2k butterfly print.", 1800.0, "https://images.unsplash.com/photo-1554568218-0f1715e72254", "Shirts", "XS,S,M"));
                dao.insert(new Product("Oversized Flannel", "Classic plaid in neutral earth tones.", 3200.0, "https://images.unsplash.com/photo-1596755094514-f87e34085b2c", "Shirts", "M,L,XL,XXL"));
                dao.insert(new Product("Satin Button Up", "Smooth black satin for an elegant look.", 4500.0, "https://images.unsplash.com/photo-1603252109303-2751441dd157", "Shirts", "S,M,L"));
                dao.insert(new Product("Acid Wash Denim Shirt", "Vintage look with pearl snaps.", 3800.0, "https://images.unsplash.com/photo-1489987707025-afc232f7ea0f", "Shirts", "M,L,XL"));
                dao.insert(new Product("Mesh Long Sleeve", "Sheer black mesh for layering.", 2500.0, "https://images.unsplash.com/photo-1485230895905-ec40ba36b9bc", "Shirts", "S,M,L"));
                dao.insert(new Product("Tie-Dye Street Tee", "Vibrant spiral pattern on soft cotton.", 1900.0, "https://images.unsplash.com/photo-1503342217505-b0a15ec3261c", "Shirts", "S,M,L,XL"));
                dao.insert(new Product("Polo with Gold Logo", "Navy blue with StyleNest gold embroidery.", 2800.0, "https://images.unsplash.com/photo-1581655353564-df123a1eb820", "Shirts", "M,L,XL"));
                dao.insert(new Product("Structured Poplin Shirt", "Sharp white shirt with unique collar.", 3600.0, "https://images.unsplash.com/photo-1598033129183-c4f50c7176c8", "Shirts", "S,M,L"));
                dao.insert(new Product("Vintage Band Tee", "Distressed black with retro graphics.", 2600.0, "https://images.unsplash.com/photo-1503342217505-b0a15ec3261c", "Shirts", "S,M,L,XL"));

                // 5. Accessories (11 items)
                dao.insert(new Product("Gold Chain Necklace", "24k gold plated chunky industrial link.", 1200.0, "https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f", "Accessories", "One Size"));
                dao.insert(new Product("Leather Crossbody Bag", "Minimalist tan leather with gold clasp.", 4800.0, "https://images.unsplash.com/photo-1584917865442-de89df76afd3", "Accessories", "One Size"));
                dao.insert(new Product("Retro Sunglasses", "Rectangle frames in translucent brown.", 1500.0, "https://images.unsplash.com/photo-1511499767390-a7335b719487", "Accessories", "One Size"));
                dao.insert(new Product("Bucket Hat (Black)", "Canvas hat with StyleNest embroidery.", 1300.0, "https://images.unsplash.com/photo-1576871333019-220ef3c68a5a", "Accessories", "One Size"));
                dao.insert(new Product("Chunky Silver Ring", "Solid sterling silver band.", 2200.0, "https://images.unsplash.com/photo-1611591437281-460bfbe1220a", "Accessories", "6,7,8,9"));
                dao.insert(new Product("Puffer Tote Bag", "Quilted nylon bag in matte black.", 3500.0, "https://images.unsplash.com/photo-1544816155-12df9643f363", "Accessories", "One Size"));
                dao.insert(new Product("Beaded Phone Strap", "Colorful aesthetic beads with charms.", 800.0, "https://images.unsplash.com/photo-1611591437281-460bfbe1220a", "Accessories", "One Size"));
                dao.insert(new Product("Silk Hair Scarf", "Vintage floral print on pure silk.", 1600.0, "https://images.unsplash.com/photo-1584917865442-de89df76afd3", "Accessories", "One Size"));
                dao.insert(new Product("Minimalist Leather Belt", "Black leather with silver square buckle.", 1900.0, "https://images.unsplash.com/photo-1624222247344-550fb8ec5521", "Accessories", "M,L,XL"));
                dao.insert(new Product("Canvas Laptop Sleeve", "Protective sleeve with urban graphic.", 2500.0, "https://images.unsplash.com/photo-1553062407-98eeb64c6a62", "Accessories", "13\",15\""));
                dao.insert(new Product("Gold Hoop Earrings", "Classic large hoops with polished finish.", 1100.0, "https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f", "Accessories", "One Size"));
            });
        }
    };
}