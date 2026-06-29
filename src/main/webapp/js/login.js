const form = document.querySelector("#login-form");
const username = document.querySelector("#username");
const password = document.querySelector("#password");
const error = document.querySelector("#form-error");

form.addEventListener("submit", (event) => {
    error.textContent = "";

    if (!username.value.trim() || !password.value) {
        event.preventDefault();
        error.textContent = "Username and password are required.";
    }
});