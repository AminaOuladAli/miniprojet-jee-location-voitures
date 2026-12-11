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

function initialiserModalesLocation() {
  ['modalCloture', 'modalAnnulation'].forEach(function (identifiant) {
    var modale = document.getElementById(identifiant);
    if (!modale) {
      return;
    }
    modale.addEventListener('show.bs.modal', function (evenement) {
      var bouton = evenement.relatedTarget;
      modale.querySelector('input[name="id"]').value = bouton.getAttribute('data-id');
      modale.querySelector('.cible').textContent = bouton.getAttribute('data-nom');
      var kilometrage = modale.querySelector('input[name="kilometrageRetour"]');
      if (kilometrage) {
        kilometrage.value = bouton.getAttribute('data-km');
        kilometrage.min = bouton.getAttribute('data-km');
      }
    });
  });
}

function initialiserEstimationPrix() {
  var vehicule = document.getElementById('idVehicule');
  var debut = document.getElementById('dateDebut');
  var fin = document.getElementById('dateFin');
  var zone = document.getElementById('estimationPrix');
  if (!vehicule || !debut || !fin || !zone) {
    return;
  }
  function calculer() {
    var prix = parseFloat(vehicule.options[vehicule.selectedIndex].getAttribute('data-prix'));
    var jours = (new Date(fin.value) - new Date(debut.value)) / 86400000 + 1;
    if (isNaN(prix) || isNaN(jours) || jours < 1) {
      zone.textContent = '—';
      return;
    }
    zone.textContent = (prix * jours).toFixed(2) + ' DH (' + jours + (jours > 1 ? ' jours)' : ' jour)');
  }
  [vehicule, debut, fin].forEach(function (element) {
    element.addEventListener('change', calculer);
  });
  calculer();
}

document.addEventListener('DOMContentLoaded', function () {
  initialiserModaleSuppression();
  initialiserPrixSuggere();
  initialiserModalesLocation();
  initialiserEstimationPrix();
});