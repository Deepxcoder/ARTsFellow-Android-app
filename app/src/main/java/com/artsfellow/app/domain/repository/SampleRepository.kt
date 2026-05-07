package com.artsfellow.app.domain.repository

import com.artsfellow.app.domain.models.SampleModel

interface SampleRepository {
    suspend fun getSamples(): List<SampleModel>
}
