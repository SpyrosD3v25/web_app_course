const form = document.querySelector("#new-topic-form");
const nameInput = document.querySelector("#name");
const descriptionInput = document.querySelector("#description");
const result = document.querySelector("#form-result");

form.addEventListener("submit", async (event) => {
    event.preventDefault();

    const name = nameInput.value.trim();
    const description = descriptionInput.value.trim();

    if (!name || !description) {
        result.textContent = "Topic name and description are required.";
        return;
    }

    try {
        const response = await fetch("api/topics", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ name, description })
        });

        const data = await response.json();

        result.textContent = data.message;
        result.className = data.success ? "success" : "error";

        if (data.success) {
            form.reset();
        }

    } catch {
        result.textContent = "Could not contact the server.";
        result.className = "error";
    }
});