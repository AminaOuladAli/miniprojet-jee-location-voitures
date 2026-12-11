<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<div class="modal fade" id="modalSuppression" tabindex="-1" aria-hidden="true">
  <div class="modal-dialog modal-dialog-centered">
    <form class="modal-content" method="post" action="${param.action}">
      <div class="modal-header">
        <h2 class="modal-title h5">Confirmer la suppression</h2>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
      </div>
      <div class="modal-body">
        <input type="hidden" name="id" id="suppressionId">
        Voulez-vous vraiment supprimer <strong id="suppressionNom"></strong> ? Cette action est définitive.
      </div>
      <div class="modal-footer">
        <button type="button" class="btn btn-light" data-bs-dismiss="modal">Annuler</button>
        <button type="submit" class="btn btn-danger"><i class="bi bi-trash"></i> Supprimer</button>
      </div>
    </form>
  </div>
</div>