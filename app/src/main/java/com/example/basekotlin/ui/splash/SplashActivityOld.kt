package com.example.basekotlin.ui.splash

import android.os.Handler
import com.example.basekotlin.base.BaseActivity
import com.example.basekotlin.databinding.ActivitySplashOldBinding
import com.example.basekotlin.ui.language.LanguageStartActivityOld
import com.example.basekotlin.util.SharedPreUtils

class SplashActivityOld : BaseActivity<ActivitySplashOldBinding>(ActivitySplashOldBinding::inflate) {


    override fun initView() {
        SharedPreUtils.getInstance().setCountOpenApp(this)

        Handler(mainLooper).postDelayed({
            startNextActivity()
        }, 1500)
    }

    private fun startNextActivity() {
        startNextActivity(LanguageStartActivityOld::class.java, null)
        finishAffinity()
    }

    override fun onBack() {}
}