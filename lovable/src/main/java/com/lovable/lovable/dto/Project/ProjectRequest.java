package com.lovable.lovable.dto.Project;

import jakarta.validation.constraints.Size;

public record ProjectRequest(@Size(min = 4) String name) {
}
