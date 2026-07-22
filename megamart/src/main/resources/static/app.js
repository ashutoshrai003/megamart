const API = 'http://localhost:8081';
let cart = JSON.parse(localStorage.getItem('mm_cart') || '[]');
let wishlist = JSON.parse(localStorage.getItem('mm_wishlist') || '[]');
let token = localStorage.getItem('mm_token') || null;
let allProducts = [];

window.onload = () => {
  updateCartCount();
  loadProducts();
  if (token) document.getElementById('userLabel').textContent = 'Account';
};

// NAV
function showSection(id) {
  document.querySelectorAll('.section').forEach(s => s.classList.remove('active'));
  document.getElementById(id).classList.add('active');
  if (id === 'cart') renderCart();
  if (id === 'wishlist') renderWishlist();
  window.scrollTo(0, 0);
}

// PRODUCTS
async function loadProducts() {
    try {
        const res = await fetch(`${API}/api/products`);
        const data = await res.json();
        if (data.success && data.data &&
            data.data.length > 0) {
            allProducts = data.data.map(p => ({
                ...p,
                categoryName: p.categoryName ||
                    p.category?.name || 'General',
                discount: p.discountedPrice ?
                    Math.round((1 - p.discountedPrice
                    /p.price)*100) : 0
            }));
            renderProducts(allProducts);
        } else {
            loadDemo();
        }
    } catch(e) {
        console.log('Error:', e);
        loadDemo();
    }
    }

function loadDemo() {
  allProducts = [
    { id:1, name:'Samsung Galaxy S24 Ultra 5G', price:124999, categoryName:'Electronics', rating:4.5, reviews:28432, emoji:'📱', discount:15 },
    { id:2, name:'Apple MacBook Air M3', price:114900, categoryName:'Electronics', rating:4.8, reviews:12543, emoji:'💻', discount:10 },
    { id:3, name:'Sony WH-1000XM5 Headphones', price:29990, categoryName:'Electronics', rating:4.7, reviews:8921, emoji:'🎧', discount:20 },
    { id:4, name:'Nike Air Max 270 Shoes', price:12995, categoryName:'Fashion', rating:4.4, reviews:5432, emoji:'👟', discount:30 },
    { id:5, name:"Levi's 511 Slim Fit Jeans", price:3999, categoryName:'Fashion', rating:4.3, reviews:15678, emoji:'👖', discount:40 },
    { id:6, name:'Tata Sampann Chana Dal 5kg', price:499, categoryName:'Grocery', rating:4.6, reviews:23456, emoji:'🌾', discount:5 },
    { id:7, name:"Lakme 9to5 Lipstick", price:799, categoryName:'Beauty', rating:4.2, reviews:34567, emoji:'💄', discount:25 },
    { id:8, name:'Nivia Storm Football', price:699, categoryName:'Sports', rating:4.4, reviews:6789, emoji:'⚽', discount:18 },
    { id:9, name:'LEGO Classic Creative Bricks', price:3499, categoryName:'Toys', rating:4.8, reviews:9876, emoji:'🧱', discount:22 },
    { id:10, name:'Atomic Habits', price:399, categoryName:'Books', rating:4.8, reviews:45678, emoji:'📚', discount:25 },
  ];
  renderProducts(allProducts);
}

function getEmoji(cat) {
  const m = {Electronics:'📱',Fashion:'👗',Grocery:'🛒',Furniture:'🛋️',Beauty:'💄',Sports:'⚽',Toys:'🧸',Books:'📚'};
  return m[cat] || '📦';
}

function renderProducts(products) {
  const grid = document.getElementById('productsGrid');
  if (!products.length) {
    grid.innerHTML = `<div class="empty-state"><div class="empty-emoji">😔</div><h3>No products found</h3><p>Try a different search or category</p></div>`;
    return;
  }
  grid.innerHTML = products.map(p => {
    const catName = p.categoryName || p.category?.name || p.category || 'General';
    const imgUrl = p.imageUrl || '';
    const emoji = p.emoji || getEmoji(catName);
    const originalPrice = p.discount ? Math.round(p.price / (1 - p.discount/100)) : null;
    const rating = p.rating || 4.2;
    const reviews = p.reviews || Math.floor(Math.random()*10000+500);
    const inWish = wishlist.some(w => w.id === p.id);

    const imgHTML = imgUrl
      ? `<img src="${imgUrl}" alt="${p.name}" style="width:100%;height:100%;object-fit:contain;" onerror="this.style.display='none';this.nextSibling.style.display='flex'" /><span style="display:none;font-size:64px;width:100%;height:100%;align-items:center;justify-content:center">${emoji}</span>`
      : `<span style="font-size:64px">${emoji}</span>`;

    const pData = JSON.stringify({...p, categoryName: catName}).replace(/"/g,'&quot;');

    return `
    <div class="product-card" onclick="quickView(${p.id})">
      ${p.discount ? `<div class="product-badge">${p.discount}% off</div>` : ''}
      <button class="wishlist-btn" onclick="event.stopPropagation();toggleWishlist('${pData}')" title="Wishlist">
        ${inWish ? '❤️' : '🤍'}
      </button>
      <div class="product-img-wrap" style="overflow:hidden">${imgHTML}</div>
      <div class="product-info">
        <div class="product-category">${catName}</div>
        <div class="product-name">${p.name}</div>
        <div class="product-rating">
          <span class="stars">★ ${rating}</span>
          <span class="review-count">(${Number(reviews).toLocaleString()})</span>
        </div>
        <div class="product-price-row">
          <span class="price">₹${Number(p.price).toLocaleString()}</span>
          ${originalPrice ? `<span class="price-original">₹${originalPrice.toLocaleString()}</span>` : ''}
          ${p.discount ? `<span class="price-off">${p.discount}% off</span>` : ''}
        </div>
        <button class="add-btn" onclick="event.stopPropagation();addToCart('${pData}')">
          Add to Cart
        </button>
      </div>
    </div>`;
  }).join('');
}

async function filterCategory(cat) {
    showSection('home');
    if (cat === 'all') {
        renderProducts(allProducts);
        document.querySelector('.section-head h2').textContent = "🔥 Today's Best Deals";
        document.querySelector('.section-wrap').scrollIntoView({behavior:'smooth'});
        return;
    }
    try {
        const res = await fetch(API + '/api/products/category/' + cat);
        const data = await res.json();
        if (data.success && data.data.length > 0) {
            renderProducts(data.data);
        } else {
            renderProducts([]);
        }
    } catch(e) {
        renderProducts([]);
    }
    document.querySelector('.section-head h2').textContent = getEmoji(cat) + ' ' + cat;
    document.querySelector('.section-wrap').scrollIntoView({behavior:'smooth'});
}

function searchProducts() {
  const q = document.getElementById('searchInput').value.toLowerCase().trim();
  if (!q) { renderProducts(allProducts); return; }
  const filtered = allProducts.filter(p => {
    const catName = p.categoryName || p.category?.name || p.category || '';
    return p.name.toLowerCase().includes(q) || catName.toLowerCase().includes(q);
  });
  showSection('home');
  renderProducts(filtered);
  document.querySelector('.section-head h2').textContent = `🔍 Results for "${q}"`;
}

// QUICK VIEW
function quickView(id) {
  const p = allProducts.find(x => x.id === id);
  if (!p) return;
  const catName = p.categoryName || p.category?.name || p.category || 'General';
  const originalPrice = p.discount ? Math.round(p.price / (1 - p.discount/100)) : null;
  const imgUrl = p.imageUrl || '';
  const emoji = p.emoji || getEmoji(catName);
  const imgHTML = imgUrl
    ? `<img src="${imgUrl}" alt="${p.name}" style="width:100%;height:200px;object-fit:contain;border-radius:12px;" onerror="this.outerHTML='<div style=font-size:80px;text-align:center>${emoji}</div>'" />`
    : `<div style="font-size:80px;text-align:center">${emoji}</div>`;

  const pData = JSON.stringify({...p, categoryName: catName}).replace(/"/g,"'");

  document.getElementById('quickViewContent').innerHTML = `
    <div style="background:#f8f9fa;border-radius:16px;padding:20px;margin-bottom:16px;text-align:center">${imgHTML}</div>
    <div style="font-size:11px;font-weight:700;color:#f97316;text-transform:uppercase;letter-spacing:1px;margin-bottom:8px">${catName}</div>
    <h2 style="font-size:20px;font-weight:800;margin-bottom:8px;color:#1a1a2e">${p.name}</h2>
    <p style="font-size:13px;color:#6b7280;margin-bottom:12px">${p.description || ''}</p>
    <div style="display:flex;align-items:center;gap:8px;margin-bottom:16px">
      <span style="background:#388e3c;color:white;font-size:12px;font-weight:700;padding:3px 10px;border-radius:4px">★ ${p.rating||4.2}</span>
      <span style="font-size:12px;color:#6b7280">${p.brand || ''}</span>
    </div>
    <div style="display:flex;align-items:baseline;gap:10px;margin-bottom:20px">
      <span style="font-size:28px;font-weight:900;color:#1a1a2e">₹${Number(p.price).toLocaleString()}</span>
      ${originalPrice ? `<span style="font-size:16px;color:#9ca3af;text-decoration:line-through">₹${originalPrice.toLocaleString()}</span>` : ''}
      ${p.discount ? `<span style="font-size:14px;color:#16a34a;font-weight:700">${p.discount}% off</span>` : ''}
    </div>
    <p style="font-size:13px;color:#6b7280;margin-bottom:20px">✅ In Stock &nbsp;|&nbsp; 🚚 Free Delivery &nbsp;|&nbsp; 🔄 30-day Returns</p>
    <button onclick="addToCart('${pData}');closeQuickView()" style="width:100%;padding:14px;background:#f97316;color:white;border:none;border-radius:12px;font-size:15px;font-weight:700;cursor:pointer;font-family:'Inter',sans-serif">Add to Cart</button>
  `;
  document.getElementById('quickView').classList.add('open');
}

function closeQuickView() {
  document.getElementById('quickView').classList.remove('open');
}

// CART
function addToCart(productData) {
  const product = typeof productData === 'string' ? JSON.parse(productData.replace(/&quot;/g,'"')) : productData;
  const existing = cart.find(i => i.id === product.id);
  if (existing) existing.qty += 1;
  else cart.push({...product, qty:1});
  localStorage.setItem('mm_cart', JSON.stringify(cart));
  updateCartCount();
  showToast(`✅ Added to cart!`);
}

function updateCartCount() {
  document.getElementById('cartCount').textContent = cart.reduce((s,i)=>s+i.qty,0);
}

function renderCart() {
  const items = document.getElementById('cartItems');
  const summary = document.getElementById('cartSummary');
  if (!cart.length) {
    items.innerHTML = `<div class="empty-cart"><div class="empty-emoji">🛒</div><h3>Your cart is empty!</h3><p>Discover great deals and add items to cart</p><button class="btn-primary" onclick="showSection('home')">Shop Now</button></div>`;
    summary.innerHTML = '';
    return;
  }
  items.innerHTML = cart.map((item,i) => {
    const catName = item.categoryName || item.category?.name || item.category || 'General';
    const imgUrl = item.imageUrl || '';
    const emoji = item.emoji || getEmoji(catName);
    const imgHTML = imgUrl
      ? `<img src="${imgUrl}" alt="${item.name}" style="width:70px;height:70px;object-fit:contain;border-radius:8px;" onerror="this.outerHTML='<span style=font-size:40px>${emoji}</span>'" />`
      : `<span style="font-size:40px">${emoji}</span>`;
    return `
    <div class="cart-item">
      <div class="cart-item-emoji">${imgHTML}</div>
      <div class="cart-item-details">
        <div class="cart-item-name">${item.name}</div>
        <div class="cart-item-cat">${catName}</div>
        <div class="cart-item-price">₹${(item.price*item.qty).toLocaleString()}</div>
        <div class="cart-controls">
          <div class="qty-wrap">
            <button class="qty-btn" onclick="changeQty(${i},-1)">−</button>
            <span class="qty-num">${item.qty}</span>
            <button class="qty-btn" onclick="changeQty(${i},1)">+</button>
          </div>
          <button class="remove-btn" onclick="removeItem(${i})">Remove</button>
        </div>
      </div>
    </div>`;
  }).join('');

  const sub = cart.reduce((s,i)=>s+i.price*i.qty,0);
  const disc = Math.round(sub*0.1);
  const delivery = sub>499 ? 0 : 40;
  const total = sub-disc+delivery;

  summary.innerHTML = `
    <h3>Price Details</h3>
    <div class="summary-row"><span>Price (${cart.reduce((s,i)=>s+i.qty,0)} items)</span><span>₹${sub.toLocaleString()}</span></div>
    <div class="summary-row discount"><span>Discount (10%)</span><span>− ₹${disc.toLocaleString()}</span></div>
    <div class="summary-row"><span>Delivery</span><span>${delivery?'₹'+delivery:'<span style="color:#16a34a">FREE</span>'}</span></div>
    <div class="summary-row total"><span>Total</span><span>₹${total.toLocaleString()}</span></div>
    <div class="savings-note">🎉 You save ₹${disc.toLocaleString()} on this order!</div>
    <button class="checkout-btn" onclick="placeOrder()">Proceed to Checkout →</button>`;
}

function changeQty(i, d) {
  cart[i].qty += d;
  if (cart[i].qty <= 0) cart.splice(i,1);
  localStorage.setItem('mm_cart', JSON.stringify(cart));
  updateCartCount();
  renderCart();
}

function removeItem(i) {
  cart.splice(i,1);
  localStorage.setItem('mm_cart', JSON.stringify(cart));
  updateCartCount();
  renderCart();
  showToast('Item removed');
}

function placeOrder() {
    if (!token) {
        showToast('⚠️ Please login first!');
        showSection('auth');
        return;
    }

    // Payment Modal dikhao
    const total = cart.reduce((s,i) => s + i.price * i.qty, 0);
    const disc = total > 499 ? Math.round(total * 0.1) : 0;
    const finalAmount = total - disc;

    // Modal HTML
    document.getElementById('ordersList').innerHTML = `
        <div style="background:white;border-radius:16px;padding:32px;max-width:480px;margin:40px auto;box-shadow:0 4px 20px rgba(0,0,0,0.1)">
            <h2 style="font-size:22px;font-weight:700;margin-bottom:24px;color:#1a1a1a">
                🛒 Choose Payment Method
            </h2>

            <div style="background:#f8f9fa;border-radius:12px;padding:16px;margin-bottom:24px">
                <div style="display:flex;justify-content:space-between;margin-bottom:8px">
                    <span style="color:#666">Total Amount</span>
                    <span style="font-weight:600">₹${finalAmount.toLocaleString()}</span>
                </div>
                <div style="display:flex;justify-content:space-between">
                    <span style="color:#16a34a">You Save</span>
                    <span style="color:#16a34a;font-weight:600">₹${disc.toLocaleString()}</span>
                </div>
            </div>

            <!-- Razorpay Button -->
            <button onclick="payWithRazorpay(${finalAmount})"
                style="width:100%;padding:16px;background:linear-gradient(135deg,#528FF0,#3b5fc4);
                color:white;border:none;border-radius:12px;font-size:16px;
                font-weight:600;cursor:pointer;margin-bottom:12px;
                display:flex;align-items:center;justify-content:center;gap:8px">
                💳 Pay Online (UPI / Card / NetBanking)
            </button>

            <!-- COD Button -->
            <button onclick="payWithCOD()"
                style="width:100%;padding:16px;background:linear-gradient(135deg,#16a34a,#15803d);
                color:white;border:none;border-radius:12px;font-size:16px;
                font-weight:600;cursor:pointer;
                display:flex;align-items:center;justify-content:center;gap:8px">
                🚚 Cash on Delivery (COD)
            </button>

            <p style="text-align:center;color:#999;font-size:12px;margin-top:16px">
                🔒 100% Secure Payment
            </p>
        </div>
    `;
    showSection('orders');
}

// Razorpay Payment

async function payWithRazorpay(amount) {
    try {
        const options = {
            key: 'rzp_test_T9orsCFwjDY2K7',
            amount: amount * 100,
            currency: 'INR',
            name: 'MegaMart',
            description: 'Order Payment',
            handler: function(response) {
                cart = [];
                localStorage.setItem('mm_cart',
                    JSON.stringify(cart));
                updateCartCount();
                document.getElementById(
                    'ordersList').innerHTML = `
                    <div style="text-align:center;
                    padding:48px">
                        <div style="font-size:64px">
                            🎉</div>
                        <h3 style="color:#16a34a">
                            Payment Successful!</h3>
                        <p>Payment ID:
                        ${response.razorpay_payment_id}
                        </p>
                        <p>Order confirmed! Delivered
                        in 3-5 business days.</p>
                    </div>`;
                showToast('🎉 Payment Successful!');
            },
            prefill: {
                name: 'Customer',
                email: 'customer@megamart.com'
            },
            theme: { color: '#f97316' }
        };

        const rzp = new Razorpay(options);
        rzp.open();

    } catch(e) {
        showToast('❌ Error: ' + e.message);
    }
}



// Cash on Delivery
function payWithCOD() {
    cart = [];
    localStorage.setItem('mm_cart', JSON.stringify(cart));
    updateCartCount();
    document.getElementById('ordersList').innerHTML = `
        <div style="background:white;border-radius:16px;padding:48px;text-align:center;max-width:480px;margin:40px auto">
            <div style="font-size:64px;margin-bottom:16px">🎉</div>
            <h3 style="font-size:22px;font-weight:800;color:#16a34a;margin-bottom:8px">
                Order Placed Successfully!
            </h3>
            <p style="color:#6b7280">Cash on Delivery selected.</p>
            <p style="color:#6b7280">Your order will be delivered in 3-5 business days.</p>
        </div>
    `;
    showSection('orders');
    showToast('🚚 Order placed with COD!');
}

// WISHLIST
function toggleWishlist(productData) {
  const product = typeof productData === 'string' ? JSON.parse(productData.replace(/&quot;/g,'"')) : productData;
  const idx = wishlist.findIndex(w => w.id === product.id);
  if (idx > -1) { wishlist.splice(idx,1); showToast('Removed from wishlist'); }
  else { wishlist.push(product); showToast('❤️ Added to wishlist!'); }
  localStorage.setItem('mm_wishlist', JSON.stringify(wishlist));
  renderProducts(allProducts);
}

function renderWishlist() {
  const grid = document.getElementById('wishlistGrid');
  if (!wishlist.length) {
    grid.innerHTML = `<div class="empty-state"><div class="empty-emoji">❤️</div><h3>Your wishlist is empty</h3><p>Save items you love</p><button class="btn-primary" onclick="showSection('home')">Explore Products</button></div>`;
    return;
  }
  grid.innerHTML = wishlist.map(p => {
    const catName = p.categoryName || p.category?.name || p.category || 'General';
    const imgUrl = p.imageUrl || '';
    const emoji = p.emoji || getEmoji(catName);
    const imgHTML = imgUrl
      ? `<img src="${imgUrl}" alt="${p.name}" style="width:100%;height:100%;object-fit:contain;" onerror="this.style.display='none'" />`
      : `<span style="font-size:64px">${emoji}</span>`;
    const pData = JSON.stringify({...p, categoryName: catName}).replace(/"/g,'&quot;');
    return `
    <div class="product-card">
      <button class="wishlist-btn" onclick="toggleWishlist('${pData}')">❤️</button>
      <div class="product-img-wrap">${imgHTML}</div>
      <div class="product-info">
        <div class="product-category">${catName}</div>
        <div class="product-name">${p.name}</div>
        <div class="product-price-row"><span class="price">₹${Number(p.price).toLocaleString()}</span></div>
        <button class="add-btn" onclick="addToCart('${pData}')">Add to Cart</button>
      </div>
    </div>`;
  }).join('');
}

// AUTH
function switchTab(tab) {
  document.querySelectorAll('.auth-tab').forEach(t=>t.classList.remove('active'));
  document.getElementById('loginForm').style.display = tab==='login'?'block':'none';
  document.getElementById('registerForm').style.display = tab==='register'?'block':'none';
  document.querySelectorAll('.auth-tab')[tab==='login'?0:1].classList.add('active');
  document.getElementById('authMessage').className = '';
  document.getElementById('authMessage').textContent = '';
}

async function login() {
  const email = document.getElementById('loginEmail').value;
  const pass = document.getElementById('loginPassword').value;
  if (!email||!pass) { showMsg('Please fill all fields','error'); return; }
  try {
    const res = await fetch(`${API}/api/auth/login`,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({email,password:pass})});
    const data = await res.json();
    if (data.success) {
      token = data.data?.token || data.token;
      localStorage.setItem('mm_token', token);
      document.getElementById('userLabel').textContent = 'Account';
      showMsg('✅ Login successful!','success');
      setTimeout(()=>showSection('home'),1000);
    } else showMsg(data.message||'Login failed','error');
  } catch(e) { showMsg('Cannot connect to server','error'); }
}

async function register() {
  const name = document.getElementById('regName').value;
  const email = document.getElementById('regEmail').value;
  const pass = document.getElementById('regPassword').value;
  if (!name||!email||!pass) { showMsg('Please fill all fields','error'); return; }
  try {
    const res = await fetch(`${API}/api/auth/register`,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({name,email,password:pass})});
    const data = await res.json();
    if (data.success) { showMsg('✅ Account created! Please login.','success'); setTimeout(()=>switchTab('login'),1500); }
    else showMsg(data.message||'Registration failed','error');
  } catch(e) { showMsg('Cannot connect to server','error'); }
}

function showMsg(msg,type) {
  const el = document.getElementById('authMessage');
  el.textContent = msg; el.className = type;
}

function showToast(msg) {
  const t = document.getElementById('toast');
  t.textContent = msg; t.classList.add('show');
  setTimeout(()=>t.classList.remove('show'),3000);
}
