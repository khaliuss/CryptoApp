package com.example.cryptoapp.domain

import androidx.lifecycle.LiveData
import com.example.cryptoapp.data.database.CoinInfoDbModel

class LoadDataUseCase(val repository: CoinRepository) {
    suspend operator fun invoke() {
        return repository.loadData()
    }
}