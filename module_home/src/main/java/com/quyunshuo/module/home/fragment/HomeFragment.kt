package com.quyunshuo.module.home.fragment

import androidx.fragment.app.viewModels
import com.alibaba.android.arouter.facade.annotation.Route
import com.quyunshuo.androidbaseframemvvm.common.constant.RouteUrl
import com.quyunshuo.androidbaseframemvvm.common.ui.BaseFragment
import com.quyunshuo.module.home.databinding.HomeFragmentHomeBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
@Route(path = RouteUrl.Home.HomeFragment)
class HomeFragment : BaseFragment<HomeFragmentHomeBinding, HomeFragmentVM>(){
    override val mViewModel: HomeFragmentVM by viewModels()


    override fun HomeFragmentHomeBinding.initView() {
        TODO("Not yet implemented")
    }

    override fun initObserve() {
        TODO("Not yet implemented")
    }

    override fun initRequestData() {
        TODO("Not yet implemented")
    }

}