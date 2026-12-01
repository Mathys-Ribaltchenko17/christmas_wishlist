document.addEventListener("DOMContentLoaded", function () {
    // 1. Filtrage des cadeaux par statut
    const filterButtons = document.querySelectorAll(".filter-btn");
    const giftCards = document.querySelectorAll(".gift-card");

    for (let i = 0; i < filterButtons.length; i++) {
        filterButtons[i].addEventListener("click", function () {
            for (let j = 0; j < filterButtons.length; j++) {
                filterButtons[j].classList.remove("active");
            }
            this.classList.add("active");

            const filter = this.getAttribute("data-filter");

            for (let k = 0; k < giftCards.length; k++) {
                const status = giftCards[k].getAttribute("data-status");
                if (filter === "all" || filter === status) {
                    giftCards[k].style.display = "flex";
                } else {
                    giftCards[k].style.display = "none";
                }
            }
        });
    }

    // 2. Confirmation avant réservation
    const forms = document.querySelectorAll(".reserve-form");
    for (let i = 0; i < forms.length; i++) {
        forms[i].addEventListener("submit", function (event) {
            const button = this.querySelector("button");
            const action = button.getAttribute("data-action");

            let message = "Confirmer la réservation de ce cadeau ?";
            if (action === "annuler") {
                message = "Annuler la réservation de ce cadeau ?";
            }

            if (!confirm(message)) {
                event.preventDefault();
            }
        });
    }
});