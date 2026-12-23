package com.vinay.docflow.document;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DocumentService {
    private final DocumentRepository repository;

    public DocumentService(DocumentRepository repository) {
        this.repository = repository;
    }

    public DocumentResponse create(CreateDocumentRequest request) {
        DocumentRecord document = new DocumentRecord(
                request.fileName().trim(), request.documentType().trim().toUpperCase(), request.submittedBy().trim());
        return DocumentResponse.from(repository.save(document));
    }

    @Transactional(readOnly = true)
    public DocumentResponse getById(Long id) {
        return DocumentResponse.from(findDocument(id));
    }

    @Transactional(readOnly = true)
    public Page<DocumentResponse> list(Pageable pageable) {
        return repository.findAll(pageable).map(DocumentResponse::from);
    }

    public DocumentResponse updateStatus(Long id, DocumentStatus status) {
        DocumentRecord document = findDocument(id);
        document.updateStatus(status);
        return DocumentResponse.from(repository.save(document));
    }

    private DocumentRecord findDocument(Long id) {
        return repository.findById(id).orElseThrow(() -> new DocumentNotFoundException(id));
    }
}
