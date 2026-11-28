package com.actionplatformplayground.webkotlinspring.api

import com.actionplatformplayground.webkotlinspring.Version
import com.actionplatformplayground.webkotlinspring.dto.Health
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

/** Health. Every API exposes it at the root. */
@RestController
class HealthController {
    @GetMapping("/health")
    fun health() = Health("ok", Version.VERSION)
}
