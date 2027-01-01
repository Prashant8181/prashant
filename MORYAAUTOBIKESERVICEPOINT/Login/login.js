
// Default Demo Credentials
const OWNER_USERNAME = "admin";
const OWNER_PASSWORD = "Morya@123";

const loginForm = document.getElementById("loginForm");
const username = document.getElementById("username");
const password = document.getElementById("password");
const togglePassword = document.getElementById("togglePassword");
const errorMessage = document.getElementById("errorMessage");

// Show / Hide Password
togglePassword.addEventListener("click", function () {

    if (password.type === "password") {
        password.type = "text";
        togglePassword.textContent = "Hide";
    } else {
        password.type = "password";
        togglePassword.textContent = "Show";
    }

});

// Login Form Validation
loginForm.addEventListener("submit", function (event) {

    event.preventDefault();

    const user = username.value.trim();
    const pass = password.value;

    errorMessage.textContent = "";

    // Check empty fields
    if (user === "" || pass === "") {
        errorMessage.textContent =
            "Please enter username and password.";
        return;
    }

    // Validate owner credentials
    if (
        user === OWNER_USERNAME &&
        pass === OWNER_PASSWORD
    ) {

        // Redirect to Fetch Details page
        window.location.href =
            "../Fetchdetails/";

    } else {

        errorMessage.textContent =
            "Invalid username or password. Please try again.";

    }

});
