document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('register-form');
    if (!form) return;

    // ---------- Show / hide password ----------
    form.querySelectorAll('[data-toggle-password]').forEach((btn) => {
        const input = document.getElementById(btn.dataset.togglePassword);
        if (!input) return;
        btn.addEventListener('click', () => {
            const show = input.type === 'password';
            input.type = show ? 'text' : 'password';
            btn.classList.toggle('is-active', show);
            btn.setAttribute('aria-label', show ? 'Hide password' : 'Show password');
        });
    });

    // ---------- Confirm password must match ----------
    const password = document.getElementById('rawPassword');
    const confirm = document.getElementById('confirmPassword');
    const confirmError = document.getElementById('confirm-error');

    const checkMatch = () => {
        const mismatch = confirm.value !== '' && confirm.value !== password.value;
        confirm.setCustomValidity(mismatch ? 'Passwords do not match' : '');
        if (confirmError) confirmError.textContent = mismatch ? 'Passwords do not match' : '';
    };
    password.addEventListener('input', checkMatch);
    confirm.addEventListener('input', checkMatch);

    // ---------- Date of birth: no future dates ----------
    const dob = document.getElementById('dateOfBirth');
    if (dob) {
        const now = new Date();
        const pad = (n) => String(n).padStart(2, '0');
        dob.max = `${now.getFullYear()}-${pad(now.getMonth() + 1)}-${pad(now.getDate())}`;
    }

    // ---------- Role cards (Client / Trainer) ----------
    const cards = form.querySelectorAll('.role-card');
    const syncCards = () => {
        cards.forEach((card) => {
            card.classList.toggle('is-selected', card.querySelector('input').checked);
        });
    };
    cards.forEach((card) => card.querySelector('input').addEventListener('change', syncCards));
    syncCards();

    // ---------- Show red borders only after the first submit attempt ----------
    form.addEventListener('invalid', () => form.classList.add('was-validated'), true);
});