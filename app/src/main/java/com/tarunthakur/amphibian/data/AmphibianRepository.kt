package com.tarunthakur.amphibian.data

class AmphibianRepository(private val apiService: AmphibianApiService) {
    suspend fun getAmphibians(): Result<List<Amphibian>> {
        return try {
            Result.success(apiService.getAmphibians())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}