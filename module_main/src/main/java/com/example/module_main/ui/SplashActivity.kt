package com.example.module_main.ui

import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.alibaba.android.arouter.launcher.ARouter
import com.example.module_main.databinding.MainSplashActivityBinding
import com.quyunshuo.androidbaseframemvvm.base.mvvm.vm.EmptyViewModel
import com.quyunshuo.androidbaseframemvvm.common.constant.RouteUrl
import com.quyunshuo.androidbaseframemvvm.common.ui.BaseActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashActivity : BaseActivity<MainSplashActivityBinding, EmptyViewModel>() {
    override val mViewModel: EmptyViewModel by viewModels<EmptyViewModel>()

    override fun MainSplashActivityBinding.initView() {
        lifecycleScope.launch {
            delay(2000)
            ARouter.getInstance()
                .build(RouteUrl.Main.MainActivity)
                .navigation()
            finish()
        }
    }

    override fun initObserve() {
    }

    override fun initRequestData() {
    }
}