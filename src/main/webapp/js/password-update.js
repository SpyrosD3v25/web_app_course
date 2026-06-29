(function () {
    "use strict";

    const form = document.querySelector("#password-update-form");
    const errorBox = document.querySelector("#form-error");

    if (!form || !errorBox) {
        return;
    }

    form.addEventListener("submit", function (event) {
        const formData = new FormData(form);
        const username = valueOf(formData, "username");
        const currentPassword = valueOf(formData, "currentPassword");
        const newPassword = valueOf(formData, "newPassword");
        const repeatedPassword = valueOf(formData, "repeatedPassword");
        const confirmedPassword = valueOf(formData, "confirmedPassword");

        const error = validate(username, currentPassword, newPassword,
                repeatedPassword, confirmedPassword);

        if (error) {
            event.preventDefault();
            errorBox.textContent = error;
        }
    });

    function valueOf(formData, fieldName) {
        return String(formData.get(fieldName) || "").trim();
    }

    function validate(username, currentPassword, newPassword,
            repeatedPassword, confirmedPassword) {
        if (!username || !currentPassword || !newPassword
                || !repeatedPassword || !confirmedPassword) {
            return "All fields are required.";
        }

        if (newPassword !== repeatedPassword || newPassword !== confirmedPassword) {
            return "The new password must be typed the same way in all three fields.";
        }

        if (newPassword === currentPassword) {
            return "The new password must be different from the existing password.";
        }

        if (newPassword.length <= 6) {
            return "The new password must be longer than 6 characters.";
        }

        if (!/^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]+$/.test(newPassword)) {
            return "The new password must contain only letters and digits, with at least one of each.";
        }

        return "";
    }
}());
