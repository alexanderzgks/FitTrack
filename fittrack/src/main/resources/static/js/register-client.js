document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('client-form');
    if (!form) return;

    const height = document.getElementById('height');
    const levels = form.querySelector('.levels');
    const levelCards = form.querySelectorAll('.level-card');
    const goalToggle = document.getElementById('addGoal1'); // th:field gives checkbox ids a "1" suffix
    const goalPanel = document.getElementById('goal-panel');
    const goalTitle = document.getElementById('goalTitle');
    const goalDate = document.getElementById('goalTargetDate');

    const errorEl = (name) => form.querySelector(`[data-error-for="${name}"]`);
    const setError = (name, message, target) => {
        const el = errorEl(name);
        if (el) el.textContent = message || '';
        if (target) target.classList.toggle('is-invalid', Boolean(message));
    };

    // ---------- Fitness level cards ----------
    const syncLevels = () => {
        levelCards.forEach((card) => card.classList.toggle('is-selected', card.querySelector('input').checked));
    };
    levelCards.forEach((card) => card.querySelector('input').addEventListener('change', () => {
        syncLevels();
        setError('fitnessLevel', '', levels);
    }));
    syncLevels();

    // ---------- Goal toggle: show the panel and only send the fields when it is on ----------
    const syncGoal = () => {
        const on = goalToggle.checked;
        goalPanel.hidden = !on;
        goalPanel.querySelectorAll('input, textarea').forEach((el) => { el.disabled = !on; });
    };
    if (goalToggle) {
        goalToggle.addEventListener('change', syncGoal);
        syncGoal();
    }

    // ---------- Target date: only future dates ----------
    if (goalDate) {
        const tomorrow = new Date();
        tomorrow.setDate(tomorrow.getDate() + 1);
        const pad = (n) => String(n).padStart(2, '0');
        goalDate.min = `${tomorrow.getFullYear()}-${pad(tomorrow.getMonth() + 1)}-${pad(tomorrow.getDate())}`;
    }

    // ---------- Client-side checks (same rules as ClientRegistrationRequest) ----------
    const validateHeight = () => {
        let msg = '';
        if (height.value.trim() === '') msg = 'Height is required.';
        else if (height.validity.badInput) msg = 'Height must be a number.';
        else if (Number(height.value) < 50) msg = 'Height must be at least 50 cm.';
        else if (Number(height.value) > 260) msg = 'Height must be at most 260 cm.';
        setError('height', msg, height.closest('.input-group'));
        return !msg;
    };

    const validateLevel = () => {
        const ok = form.querySelector('input[name="fitnessLevel"]:checked') !== null;
        setError('fitnessLevel', ok ? '' : 'Please choose your fitness level.', levels);
        return ok;
    };

    const validateGoal = () => {
        if (!goalToggle || !goalToggle.checked) return true;
        const titleMsg = goalTitle.value.trim() === '' ? 'Goal title is required.' : '';
        let dateMsg = '';
        if (goalDate.value === '') dateMsg = 'Target date is required.';
        else if (goalDate.value < goalDate.min) dateMsg = 'Target date must be in the future.';
        setError('goalTitle', titleMsg, goalTitle);
        setError('goalTargetDate', dateMsg, goalDate);
        return !titleMsg && !dateMsg;
    };

    height.addEventListener('input', () => { if (errorEl('height').textContent) validateHeight(); });
    goalTitle.addEventListener('input', () => { if (errorEl('goalTitle').textContent) validateGoal(); });
    goalDate.addEventListener('change', () => { if (errorEl('goalTargetDate').textContent) validateGoal(); });

    form.addEventListener('submit', (e) => {
        const ok = [validateHeight(), validateLevel(), validateGoal()].every(Boolean);
        if (!ok) {
            e.preventDefault();
            const first = form.querySelector('.is-invalid input, input.is-invalid, .levels.is-invalid input');
            if (first) first.focus();
        }
    });
});
