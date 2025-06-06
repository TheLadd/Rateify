export default function ConfirmDeleteModal({ id, type, onConfirm, onCancel }) {
  return (
    <div
      className="modal fade"
      id={id} // <-- dynamic ID
      tabIndex="-1"
      aria-labelledby={`${id}-label`}
      aria-hidden="true"
    >
      <div className="modal-dialog modal-dialog-centered admin-modal-dialog">
        <div className="modal-content admin-modal-content">
          <div className="modal-header border-0">
            <h5 className="modal-title admin-modal-title" id={`${id}-label`}>
              Confirm Delete
            </h5>
            <button
              type="button"
              className="btn-close btn-close-white"
              data-bs-dismiss="modal"
              aria-label="Close"
              style={{ filter: "invert(1)" }}
            ></button>
          </div>
          <div className="modal-body admin-modal-body">
            Are you sure you want to delete this <strong>{type}</strong>?
          </div>
          <div className="modal-footer border-0">
            <button
              type="button"
              className="btn btn-outline-secondary admin-modal-btn-cancel"
              data-bs-dismiss="modal"
              onClick={onCancel}
            >
              Cancel
            </button>
            <button
              type="button"
              className="btn admin-modal-btn-confirm"
              data-bs-dismiss="modal"
              onClick={onConfirm}
            >
              Confirm Delete
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}
