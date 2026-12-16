
// Get cart from browser storage
let cart = JSON.parse(localStorage.getItem("foodCart")) || [];

// Add food item to cart
function addToCart(name, price) {

    let existingItem = cart.find(item => item.name === name);

    if (existingItem) {
        existingItem.quantity++;
    } else {
        cart.push({
            name: name,
            price: price,
            quantity: 1
        });
    }

    localStorage.setItem("foodCart", JSON.stringify(cart));

    alert(name + " added to cart!");
}

// Display cart items
function displayCart() {

    let cartContainer = document.getElementById("cart-items");

    if (!cartContainer) return;

    cart = JSON.parse(localStorage.getItem("foodCart")) || [];

    cartContainer.innerHTML = "";

    if (cart.length === 0) {
        cartContainer.innerHTML = "<h3>Your cart is empty!</h3>";
        updateTotal(0);
        return;
    }

    let subtotal = 0;

    cart.forEach((item, index) => {

        let itemTotal = item.price * item.quantity;
        subtotal += itemTotal;

        cartContainer.innerHTML += `
            <div class="cart-item">
                <div>
                    <h3>${item.name}</h3>
                    <p>Price: ₹${item.price}</p>
                </div>

                <div>
                    <button onclick="changeQuantity(${index}, -1)">-</button>
                    ${item.quantity}
                    <button onclick="changeQuantity(${index}, 1)">+</button>
                </div>

                <h3>₹${itemTotal}</h3>

                <button onclick="removeItem(${index})">Remove</button>
            </div>
        `;
    });

    updateTotal(subtotal);
}

// Update order total
function updateTotal(subtotal) {

    let deliveryFee = subtotal > 0 ? 30 : 0;

    document.getElementById("subtotal").innerText =
        "Subtotal: ₹" + subtotal;

    document.getElementById("total").innerText =
        "Total Amount: ₹" + (subtotal + deliveryFee);
}

// Change quantity
function changeQuantity(index, change) {

    cart[index].quantity += change;

    if (cart[index].quantity <= 0) {
        cart.splice(index, 1);
    }

    localStorage.setItem("foodCart", JSON.stringify(cart));

    displayCart();
}

// Remove item
function removeItem(index) {

    cart.splice(index, 1);

    localStorage.setItem("foodCart", JSON.stringify(cart));

    displayCart();
}

// Run when page loads
displayCart();


// Display cart summary on checkout page
function displayCheckoutSummary() {

    let cart = JSON.parse(localStorage.getItem("foodCart")) || [];

    let itemsContainer = document.getElementById("checkout-items");

    // If we are not on checkout page, stop here
    if (!itemsContainer) {
        return;
    }

    itemsContainer.innerHTML = "";

    if (cart.length === 0) {
        itemsContainer.innerHTML = "<p>Your cart is empty!</p>";

        document.getElementById("checkout-subtotal").innerText =
            "Subtotal: ₹0";

        document.getElementById("checkout-delivery").innerText =
            "Delivery Fee: ₹0";

        document.getElementById("checkout-total").innerText =
            "Total: ₹0";

        return;
    }

    let subtotal = 0;

    cart.forEach(function(item) {

        let itemTotal = item.price * item.quantity;

        subtotal += itemTotal;

        itemsContainer.innerHTML += `
            <div class="checkout-item">
                <span>${item.name} x ${item.quantity}</span>
                <span>₹${itemTotal}</span>
            </div>
        `;
    });

    let deliveryFee = 30;
    let total = subtotal + deliveryFee;

    document.getElementById("checkout-subtotal").innerText =
        "Subtotal: ₹" + subtotal;

    document.getElementById("checkout-delivery").innerText =
        "Delivery Fee: ₹" + deliveryFee;

    document.getElementById("checkout-total").innerText =
        "Total: ₹" + total;
}


// Validate checkout form
function validateCheckout() {

    let cart = JSON.parse(localStorage.getItem("foodCart")) || [];

    if (cart.length === 0) {
        alert("Your cart is empty. Please add food items first.");
        return;
    }

    let form = document.getElementById("checkout-form");

    if (!form.reportValidity()) {
        return;
    }

    let customerName =
        document.getElementById("customerName").value;

    alert("Delivery details received for " + customerName +
          ". Next, we will connect order placement to Java and MySQL.");
}


// Run checkout summary when the page loads
displayCheckoutSummary();
