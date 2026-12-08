const btn = document.getElementById("copyBtn") as HTMLButtonElement | null;
const output = document.getElementById("output") as HTMLElement | null;

if (btn && output) {
  btn.addEventListener("click", async () => {
    await navigator.clipboard.writeText(output.innerText);
    btn.innerText = "Copied!";
    setTimeout(() => { btn.innerText = "Copy output"; }, 1500);
  });
}
