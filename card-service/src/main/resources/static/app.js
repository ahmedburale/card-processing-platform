async function loadCards() {
  const token = document.getElementById('token').value.trim();
  const output = document.getElementById('output');
  const response = await fetch('/api/v1/cards', {
    headers: { 'Authorization': `Bearer ${token}` }
  });
  output.textContent = JSON.stringify(await response.json(), null, 2);
}
