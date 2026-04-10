const BASE_URL = 'http://localhost:8080';

//Number formatting
function formatNumber(num) {
    if (num >= 1000000000) return (num / 1000000000).toFixed(1) + 'b';
    if (num >= 1000000) return (num / 1000000).toFixed(1) + 'm';
    if (num >= 1000) return (num / 1000).toFixed(1) + 'k';
    return num;
}

// Fetch current state and update display
function updateDisplay() {
    fetch(`${BASE_URL}/state`)
        .then(res => res.json())
        .then(data => {
            console.log('Data received:', data);
            document.getElementById('chickens').textContent = formatNumber(data.chickens);
            document.getElementById('money').textContent = formatNumber(data.money);
            document.getElementById('eggs').textContent = formatNumber(data.eggs);
            document.getElementById('chickenCost').textContent = formatNumber(data.chickens * 2);
            document.getElementById('autoSell').textContent = data.autoSell ? 'ON' : 'OFF';
            const hasAutoSell = data.upgrades["AutoSell"][0] > 0;
            document.getElementById('autoSellBtn').disabled = !hasAutoSell;
        })
        .catch(err => console.error('Error:', err));
}

// Sell eggs
function sellEggs() {
    fetch(`${BASE_URL}/sell`, { method: 'POST' })
        .then(() => updateDisplay());
}

// Tick (produces eggs from chickens)
function tick() {
    fetch(`${BASE_URL}/tick`, { method: 'POST' })
        .then(() => updateDisplay());
}

// Buy (charges user to give a new chicken)
function buyChicken() {
    fetch(`${BASE_URL}/buy`, { method: 'POST' })
        .then(() => updateDisplay());
}

function toggleAutoSell() {
    fetch(`${BASE_URL}/toggleAutoSell`, { method: 'POST' })
        .then(() => updateDisplay());
}

function openUpgrades() {
    document.getElementById('gameScreen').style.display = 'none';
    document.getElementById('upgradeScreen').style.display = 'block';
}

function goBack() {
    document.getElementById('upgradeScreen').style.display = 'none';
    document.getElementById('gameScreen').style.display = 'block';
}

function buyUpgrade(upgradeType) {
    fetch(`${BASE_URL}/upgrade`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ type: upgradeType })
    })
    .then(() => updateUpgradesDisplay());
}

function updateUpgradesDisplay() {
    fetch(`${BASE_URL}/state`)
        .then(res => res.json())
        .then(data => {
            for (const [type, info] of Object.entries(data.upgrades)) {
                document.getElementById(`${type}Level`).textContent = info[0];

                if (info[0] >= info[2]) {
                    document.getElementById(`${type}Cost`).textContent = 'MAX';
                } else {
                    document.getElementById(`${type}Cost`).textContent = '$' + info[1];
                }

                document.getElementById(`buy${type}`).disabled = data.money < info[1] || info[0] >= info[2];
            }
        });
}

// Auto-tick every second and refresh display
setInterval(() => {
    tick();
}, 1000);

setInterval(() => {
    updateUpgradesDisplay();
}, 1000);

// Load initial state on page load
updateDisplay();