"use strict";
const btn = document.getElementById("copyBtn");
const output = document.getElementById("output");
if (btn && output) {
    btn.addEventListener("click", async () => {
        await navigator.clipboard.writeText(output.innerText);
        btn.innerText = "Copied!";
        setTimeout(() => { btn.innerText = "Copy output"; }, 1500);
    });
}
