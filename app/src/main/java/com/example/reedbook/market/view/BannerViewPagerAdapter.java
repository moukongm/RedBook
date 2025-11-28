package com.example.reedbook.market.view;

import com.example.reedbook.R;
import com.zhpan.bannerview.BaseBannerAdapter;
import com.zhpan.bannerview.BaseViewHolder;

public class BannerViewPagerAdapter extends BaseBannerAdapter<Integer> {
    public void bindData(BaseViewHolder<Integer> holder, Integer data, int position, int pageSize) {
        // 设置图片资源
        holder.setImageResource(R.id.banner_view_item, data);
    }

    @Override
    public int getLayoutId(int viewType) {
        // 返回布局资源ID
        return R.layout.banner_viewpager_item;
    }

}
