// The Pause button on the page works like the one in the app.
const demo = document.getElementById('demo'), status = demo.querySelector('strong'), button = demo.querySelector('button');
demo.querySelector('.switch').hidden = false;
button.addEventListener('click', () => {
  const paused = demo.classList.toggle('paused'), words = demo.dataset;
  status.textContent = paused ? words.paused : words.on;
  button.textContent = paused ? words.resume : words.pause;
  demo.querySelectorAll('.unknown b').forEach(b => { b.textContent = paused ? words.rings : words.blocked; });
});
