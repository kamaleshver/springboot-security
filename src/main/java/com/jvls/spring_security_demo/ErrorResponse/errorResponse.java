package com.jvls.spring_security_demo.ErrorResponse;

import java.time.LocalDateTime;

public record errorResponse(LocalDateTime timestamp,
                            int status,
                            String error,
                            String message,
                            String path)
{
}
