package com.quyunshuo.module.home.fragment

import com.quyunshuo.androidbaseframemvvm.base.mvvm.m.BaseRepository
import com.quyunshuo.androidbaseframemvvm.common.helper.responseCodeExceptionHandler
import com.quyunshuo.module.home.net.HomeApiService
import com.quyunshuo.wanandroid.home.bean.BannerBean
import javax.inject.Inject
import kotlin.code

class HomeFragmentRepo @Inject constructor() : BaseRepository() {

    @Inject
    lateinit var mApi: HomeApiService

    suspend fun getBanners()=request<List<BannerBean>> {
        mApi.getBanners().run {
            responseCodeExceptionHandler(code, msg){
                emit(data)
            }
        }
    }
}