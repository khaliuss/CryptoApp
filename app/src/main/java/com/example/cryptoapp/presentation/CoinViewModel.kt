package com.example.cryptoapp.presentation

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.cryptoapp.data.network.ApiFactory
import com.example.cryptoapp.data.database.AppDatabase
import com.example.cryptoapp.data.database.CoinInfoDbModel
import com.example.cryptoapp.data.models.CoinInfoJsonObjectDto
import com.example.cryptoapp.data.repository.CoinRepositoryImpl
import com.example.cryptoapp.domain.CoinInfo
import com.example.cryptoapp.domain.GetCoinDetailUseCase
import com.example.cryptoapp.domain.GetCoinListUseCase
import com.example.cryptoapp.domain.LoadDataUseCase
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.schedulers.Schedulers
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class CoinViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CoinRepositoryImpl(application)
    private val getCoinListUseCase = GetCoinListUseCase(repository)
    private val getCoinDetailUseCase = GetCoinDetailUseCase(repository)
    private val loadDataUseCase = LoadDataUseCase(repository)

    init {
        viewModelScope.launch {
            loadDataUseCase()
        }
    }

    val priceList = getCoinListUseCase.invoke()

    fun getDetailInfo(fSym: String): LiveData<CoinInfo> {
        return getCoinDetailUseCase(fSym)
    }

}