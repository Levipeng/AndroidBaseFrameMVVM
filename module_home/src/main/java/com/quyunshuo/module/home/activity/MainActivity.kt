package com.quyunshuo.module.home.activity

import android.graphics.Color
import androidx.activity.viewModels
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.alibaba.android.arouter.facade.annotation.Route
import com.quyunshuo.androidbaseframemvvm.base.ktx.observeLiveData
import com.quyunshuo.androidbaseframemvvm.common.constant.RouteUrl
import com.quyunshuo.androidbaseframemvvm.common.ui.BaseActivity
import com.quyunshuo.module.home.R
import com.quyunshuo.module.home.databinding.HomeActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint
import androidx.core.view.get

/**
 * 首页
 *
 * @author Qu Yunshuo
 * @since 5/22/21 2:26 PM
 */
@AndroidEntryPoint
@Route(path = RouteUrl.Main.MainActivity)
class MainActivity : BaseActivity<HomeActivityMainBinding, HomeViewModel>() {

    companion object {
        const val INDEX_HOME = 0
        const val INDEX_SUBSCRIBE_ACCOUNT = 1
        const val INDEX_ME = 2
    }

    private val mVPAdapter by lazy (mode = LazyThreadSafetyMode.NONE){
        object : FragmentStateAdapter(this){
            override fun createFragment(position: Int): Fragment {
               return mViewModel.fragments[position]
            }

            override fun getItemCount(): Int {
                return mViewModel.fragments.size
            }

        }
    }

    /**
     * 通过 viewModels() + Hilt 获取 ViewModel 实例
     */
    override val mViewModel by viewModels<HomeViewModel>()


    override fun HomeActivityMainBinding.initView() {
        mBinding.bottomNavigation.apply {
            itemIconTintList=null
            setOnNavigationItemSelectedListener {
                when(it.itemId){
                    R.id.vNavHome->mBinding.viewPager.currentItem=INDEX_HOME
                    R.id.vNavSubscribeAccount->mBinding.viewPager.currentItem=INDEX_SUBSCRIBE_ACCOUNT
                    R.id.vNavMe->mBinding.viewPager.currentItem=INDEX_ME
                }
                true
            }
        }
        mBinding.viewPager.apply {
            adapter=mVPAdapter
            offscreenPageLimit=3
            registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    mBinding.bottomNavigation.menu[position].isChecked=true
                }
            })
        }
    }

    override fun initObserve() {
        observeLiveData(mViewModel.data, ::processData)
    }

    private fun processData(data: String) {

    }

    override fun initRequestData() {
        // 模拟获取数据
        mViewModel.getData()
    }
}