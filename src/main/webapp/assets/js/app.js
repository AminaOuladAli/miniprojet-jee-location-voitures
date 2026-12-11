function initialiserModaleSuppression() {
  var modale = document.getElementById('modalSuppression');
  if (!modale) {
    return;
  }
  modale.addEventListener('show.bs.modal', function (evenement) {
    var bouton = evenement.relatedTarget;
    document.getElementById('suppressionId').value = bouton.getAttribute('data-id');
    document.getElementById('suppressionNom').textContent = bouton.getAttribute('data-nom');
  });
}

function initialiserPrixSuggere() {
  var categorie = document.getElementById('idCategorie');
  var prix = document.getElementById('prixJour');
  if (!categorie || !prix) {
    return;
  }
  categorie.addEventListener('change', function () {
    var prixBase = categorie.options[categorie.selectedIndex].getAttribute('data-prix');
    if (prixBase && !prix.value) {
      prix.value = prixBase;
    }
  });
}

document.addEventListener('DOMContentLoaded', function () {
  initialiserModaleSuppression();
  initialiserPrixSuggere();
});