package com.artsfellow.app.domain.usecase

import com.artsfellow.app.domain.models.SampleModel
import com.artsfellow.app.domain.repository.SampleRepository

class GetSampleUseCase(private val repository: SampleRepository) {
    suspend operator fun invoke(): List<SampleModel> {
        return repository.getSamples()
    }
}
