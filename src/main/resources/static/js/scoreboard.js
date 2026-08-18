async function loadScoreboard() {
    const res = await fetch("/api/scoreboard");
    const data = await res.json();
    const list = document.getElementById("scoreList");
    list.innerHTML = "";
    data.forEach(p => {
        const li = document.createElement("li");
        li.textContent = `${p.name} — ${p.bounty}`;
        list.appendChild(li);
    });
}
loadScoreboard();
setInterval(loadScoreboard, 10000);
