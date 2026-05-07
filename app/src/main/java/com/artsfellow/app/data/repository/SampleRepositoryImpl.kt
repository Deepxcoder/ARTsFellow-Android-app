package com.artsfellow.app.data.repository

import com.artsfellow.app.domain.models.SampleModel
import com.artsfellow.app.domain.repository.SampleRepository

class SampleRepositoryImpl : SampleRepository {
    override suspend fun getSamples(): List<SampleModel> {
        // Implementation for testing
        return listOf(
            SampleModel(1, "Sample 1"),
            SampleModel(2, "Sample 2")
        )
    }
}
