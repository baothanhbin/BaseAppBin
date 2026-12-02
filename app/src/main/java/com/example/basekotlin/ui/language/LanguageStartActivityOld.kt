package com.example.basekotlin.ui.language

import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.isVisible
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.example.basekotlin.R
import com.example.basekotlin.base.BaseActivity
import com.example.basekotlin.base.applyRecyclerTapBehavior
import com.example.basekotlin.base.tap
import com.example.basekotlin.databinding.ActivityLanguageStartOldBinding
import com.example.basekotlin.ui.intro.IntroActivityOld
import com.example.basekotlin.ui.language.adapter.LanguageAdapter
import com.example.basekotlin.util.InsertListManager
import com.example.basekotlin.util.SystemUtil

class LanguageStartActivityOld :
    BaseActivity<ActivityLanguageStartOldBinding>(ActivityLanguageStartOldBinding::inflate) {

    private var codeLang: String? = null
    private var toast: Toast? = null
    private val languageAdapter by lazy {
        LanguageAdapter { selectedCode ->
            codeLang = selectedCode
            binding.ivCheckRight.isVisible = true
        }
    }

    override fun getData() {
        super.getData()
        codeLang = SystemUtil.getPreLanguage(this)
        binding.ivCheckRight.isVisible = !codeLang.isNullOrEmpty()
        submitLanguages()
    }

    override fun initView() {
        applySystemBarInsets()
        window.statusBarColor = ContextCompat.getColor(this, R.color.language_start_bg)
        binding.rvLanguage.applyRecyclerTapBehavior()
        binding.rvLanguage.adapter = languageAdapter
    }

    private fun applySystemBarInsets() {
        val contentTopPadding = binding.main.paddingTop
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val statusBarInsets = insets.getInsets(WindowInsetsCompat.Type.statusBars())
            view.updatePadding(top = contentTopPadding + statusBarInsets.top)
            insets
        }
        ViewCompat.requestApplyInsets(binding.main)
    }

    override fun bindView() {
        binding.ivCheckRight.tap {
            if (!codeLang.isNullOrEmpty()) {
                SystemUtil.saveLocale(this, codeLang)
                startNextActivity()
            } else {
                toast?.cancel()
                toast = Toast.makeText(
                    this,
                    getString(R.string.please_choose_a_language),
                    Toast.LENGTH_SHORT
                )
                toast?.show()
            }
        }
    }

    private fun startNextActivity() {
        startNextActivity(IntroActivityOld::class.java, null)
        finish()
    }

    override fun onBack() {
        finishAffinity()
    }

    private fun submitLanguages() {
        languageAdapter.submitList(
            InsertListManager.getListLanguage(this@LanguageStartActivityOld),
            codeLang
        )
    }
}
