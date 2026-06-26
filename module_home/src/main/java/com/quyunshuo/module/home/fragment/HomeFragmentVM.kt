package com.quyunshuo.module.home.fragment

import androidx.lifecycle.viewModelScope
import com.quyunshuo.androidbaseframemvvm.base.mvvm.vm.BaseViewModel
import com.quyunshuo.wanandroid.home.bean.BannerBean
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class HomeFragmentVM @Inject constructor(private val mRepo: HomeFragmentRepo) : BaseViewModel(){
    // 1. 定义私有的可变 StateFlow，并设置初始值为空列表（StateFlow 必须有初始值）
    private val _bannerState = MutableStateFlow<List<BannerBean>>(emptyList())
    
    // 2. 暴露只读的 StateFlow 给外部，注意变量名 _bannerState 的拼写一致
    val bannerState: StateFlow<List<BannerBean>> =_bannerState.asStateFlow()
    
    fun getBanners(){
        viewModelScope.launch {
            mRepo.getBanners()
                .collect { banners ->
                    _bannerState.value = banners
                }
        }
    }
}