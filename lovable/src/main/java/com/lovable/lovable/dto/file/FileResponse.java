package com.lovable.lovable.dto.file;

import java.time.Instant;

public record FileResponse(String name, Instant createdAt, Instant modifiedAt) {
}
