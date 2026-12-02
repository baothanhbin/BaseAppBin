package com.example.basekotlin.ui.intro.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.example.basekotlin.base.BaseAdapter
import com.example.basekotlin.databinding.ItemIntroOldBinding
import com.example.basekotlin.model.IntroModel

class IntroAdapter : BaseAdapter<IntroModel, ItemIntroOldBinding>() {

    override fun setBinding(
        inflater: LayoutInflater,
        parent: ViewGroup,
        viewType: Int,
    ): ItemIntroOldBinding {
        return ItemIntroOldBinding.inflate(inflater, parent, false)
    }

    override fun addListData(newList: MutableList<IntroModel>) {
        submitData(newList)
    }

    override fun setData(binding: ItemIntroOldBinding, item: IntroModel, layoutPosition: Int) {
        binding.tvTitle.text = context!!.getString(item.title)
        binding.tvContent.text = context!!.getString(item.content)
        context?.let { Glide.with(it).load("file:///android_asset/${item.image}").into(binding.ivIntro) }
    }

    override fun getItemCount(): Int = listData.size

}
