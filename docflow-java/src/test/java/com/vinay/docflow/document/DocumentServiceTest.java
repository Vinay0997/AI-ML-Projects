package com.vinay.docflow.document;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DocumentServiceTest {
    @Mock
    private DocumentRepository repository;

    private DocumentService service;

    @BeforeEach
    void setUp() {
        service = new DocumentService(repository);
    }

    @Test
    void createStoresTrimmedValuesWithReceivedStatus() {
        when(repository.save(any(DocumentRecord.class))).thenAnswer(invocation -> invocation.getArgument(0));

        DocumentResponse response = service.create(
                new CreateDocumentRequest(" claim.pdf ", " claim ", " demo@example.com "));

        assertEquals("claim.pdf", response.fileName());
        assertEquals("CLAIM", response.documentType());
        assertEquals("demo@example.com", response.submittedBy());
        assertEquals(DocumentStatus.RECEIVED, response.status());
        verify(repository).save(any(DocumentRecord.class));
    }

    @Test
    void getByIdThrowsWhenDocumentDoesNotExist() {
        when(repository.findById(42L)).thenReturn(Optional.empty());

        assertThrows(DocumentNotFoundException.class, () -> service.getById(42L));
    }
}
