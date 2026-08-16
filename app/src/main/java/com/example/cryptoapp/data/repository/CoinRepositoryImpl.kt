package com.example.cryptoapp.data.repository

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.example.cryptoapp.data.database.AppDatabase
import com.example.cryptoapp.data.mapper.CoinMapper
import com.example.cryptoapp.data.network.ApiFactory
import com.example.cryptoapp.domain.CoinInfo
import com.example.cryptoapp.domain.CoinRepository
import kotlinx.coroutines.delay

class CoinRepositoryImpl(private val application: Application) : CoinRepository {

    val coinInfoDao = AppDatabase.getInstance(application).coinPriceInfoDao()
    val mapper = CoinMapper()

    override fun getCoinList(): LiveData<List<CoinInfo>> {
        return coinInfoDao.getPriceList().map {
            it.map {
                mapper.toEntity(it)
            }
        }
    }


    override fun getDetailInfo(fSym: String): LiveData<CoinInfo> {
        return coinInfoDao.getPriceInfoAboutCoin(fSym).map {
            mapper.toEntity(it)
        }
    }


    override suspend fun loadData() {
        while (true) {
            try {
                val topCoins = ApiFactory.apiService.getTopCoinsInfo(limit = 50)
                val fSyms = mapper.mapNamesListToString(topCoins)
                val jsonContainer = ApiFactory.apiService.getFullPriceList(fSyms = fSyms)
                val coinInfoDtoList = mapper.mapJsonContainerToListCoinInfo(jsonContainer)
                val dbModelList = coinInfoDtoList.map { mapper.dtoToDb(it) }
                coinInfoDao.insertPriceList(dbModelList)
            } catch (e: Exception) {
            }
            delay(100000)
        }
    }


}