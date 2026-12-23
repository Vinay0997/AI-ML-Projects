package com.vinay.docflow.document;

import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(@NotNull DocumentStatus status) {
}
