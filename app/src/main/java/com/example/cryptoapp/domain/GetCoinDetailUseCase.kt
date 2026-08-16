package com.example.cryptoapp.domain

import androidx.lifecycle.LiveData
import com.example.cryptoapp.data.database.CoinInfoDbModel

class GetCoinDetailUseCase(val repository: CoinRepository) {
    operator fun invoke(fSym: String): LiveData<CoinInfo> {
        return repository.getDetailInfo(fSym)
    }
}