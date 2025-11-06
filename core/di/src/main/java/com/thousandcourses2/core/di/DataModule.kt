package com.thousandcourses2.core.di

import android.content.Context
import android.net.ConnectivityManager
import com.thousandcourses2.core.network.client.NetworkClient
import com.thousandcourses2.core.network.client.RetrofitNetworkClient
import com.thousandcourses2.core.network.factory.ApiServiceFactory
import com.thousandcourses2.core.network.factory.RetrofitFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataModule = module {

    single<ConnectivityManager> {
        androidContext().getSystemService(
            Context.CONNECTIVITY_SERVICE
        ) as ConnectivityManager
    }

    single { RetrofitFactory() }
    single { ApiServiceFactory(get()) }

    single { get<ApiServiceFactory>().createJsonApi() }

    single<NetworkClient> {
        RetrofitNetworkClient(get(), get())
    }

}