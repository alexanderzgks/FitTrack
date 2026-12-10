document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('trainer-form');
    if (!form) return;

    const bio = document.getElementById('bio');
    const city = document.getElementById('city');
    const years = document.getElementById('yearsExperience');
    const yearsUnit = document.getElementById('years-unit');
    const stepper = form.querySelector('.stepper-input');
    const specialities = form.querySelector('.specialities');
    const chipInputs = form.querySelectorAll('.chip input');
    const chipCount = document.getElementById('speciality-count');

    const errorEl = (name) => form.querySelector(`[data-error-for="${name}"]`);
    const setError = (name, message, target) => {
        const el = errorEl(name);
        if (el) el.textContent = message || '';
        if (target) target.classList.toggle('is-invalid', Boolean(message));
    };

    // ---------- Character counters (bio 152 / 2000, city 6 / 100) ----------
    form.querySelectorAll('[data-counter]').forEach((input) => {
        const counter = document.getElementById(input.dataset.counter);
        const update = () => {
            counter.textContent = `${input.value.length} / ${input.maxLength}`;
            counter.classList.toggle('is-full', input.value.length >= input.maxLength);
        };
        input.addEventListener('input', update);
        update();
    });

    // ---------- Years of experience: - / + buttons ----------
    const min = Number(years.min);
    const max = Number(years.max);
    const minus = form.querySelector('[data-step="-1"]');
    const plus = form.querySelector('[data-step="1"]');

    const syncYears = () => {
        const value = years.value === '' ? null : Number(years.value);
        years.style.width = `${Math.max(1, String(years.value).length) + 1}ch`; // keep "6 years" centered
        yearsUnit.textContent = value === 1 ? 'year' : 'years';
        minus.disabled = value !== null && value <= min;
        plus.disabled = value !== null && value >= max;
    };
    form.querySelectorAll('.step-btn').forEach((btn) => {
        btn.addEventListener('click', () => {
            const current = years.value === '' ? 0 : Number(years.value);
            const next = Math.min(max, Math.max(min, Math.round(current) + Number(btn.dataset.step)));
            years.value = next;
            syncYears();
            setError('yearsExperience', '', stepper);
        });
    });
    years.addEventListener('input', syncYears);
    syncYears();

    // ---------- Specialities: "3 selected" ----------
    const selectedCount = () => form.querySelectorAll('.chip input:checked').length;
    const syncChips = () => {
        chipCount.textContent = `${selectedCount()} selected`;
        if (selectedCount() > 0) setError('specialities', '', specialities);
    };
    chipInputs.forEach((input) => input.addEventListener('change', syncChips));
    syncChips();

    // ---------- Client-side checks (same rules as TrainerRegistrationRequest) ----------
    const validateText = (input, name, label) => {
        const msg = input.value.trim() === '' ? `${label} is required.` : '';
        setError(name, msg, input);
        return !msg;
    };

    const validateYears = () => {
        let msg = '';
        const value = Number(years.value);
        if (years.value === '') msg = 'Years of experience is required.';
        else if (!Number.isInteger(value)) msg = 'Use a whole number of years.';
        else if (value < min) msg = 'Years of experience cannot be negative.';
        else if (value > max) msg = `Years of experience must be at most ${max}.`;
        setError('yearsExperience', msg, stepper);
        return !msg;
    };

    const validateSpecialities = () => {
        const ok = selectedCount() > 0;
        setError('specialities', ok ? '' : 'Choose at least one speciality.', specialities);
        return ok;
    };

    bio.addEventListener('input', () => { if (errorEl('bio').textContent) validateText(bio, 'bio', 'Bio'); });
    city.addEventListener('input', () => { if (errorEl('city').textContent) validateText(city, 'city', 'City'); });

    form.addEventListener('submit', (e) => {
        const ok = [
            validateText(bio, 'bio', 'Bio'),
            validateText(city, 'city', 'City'),
            validateYears(),
            validateSpecialities()
        ].every(Boolean);
        if (!ok) {
            e.preventDefault();
            const first = form.querySelector('.is-invalid input, .is-invalid textarea, textarea.is-invalid, input.is-invalid');
            if (first) first.focus();
        }
    });
});
