/* =========================
   ProjectNest Global JS
   ========================= */

// Toast Notifications
function showToast(message, type = "info") {
  const toast = document.createElement("div");
  toast.className = `fixed bottom-5 right-5 px-4 py-2 rounded shadow-lg text-white z-50
    ${type === "success" ? "bg-green-600" : type === "error" ? "bg-red-600" : "bg-blue-600"}`;
  toast.innerText = message;
  document.body.appendChild(toast);
  setTimeout(() => toast.remove(), 3000);
}

// Table Filter
function filterTable(inputId, tableId, columnIndex) {
  const input = document.getElementById(inputId);
  const filter = input.value.toUpperCase();
  const table = document.getElementById(tableId);
  const tr = table.getElementsByTagName("tr");

  for (let i = 1; i < tr.length; i++) {
    const td = tr[i].getElementsByTagName("td")[columnIndex];
    if (td) {
      const txtValue = td.textContent || td.innerText;
      tr[i].style.display = txtValue.toUpperCase().includes(filter) ? "" : "none";
    }
  }
}

// Confirm Action (for delete, reject, etc.)
function confirmAction(message, url) {
  if (confirm(message)) {
    window.location.href = url;
  }
}
