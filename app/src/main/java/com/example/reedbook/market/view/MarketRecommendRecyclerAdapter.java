package com.example.reedbook.market.view;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.DisplayMetrics;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.math.BigDecimal;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestOptions;
import com.example.reedbook.NoteBookContent.Carousel;
import com.example.reedbook.R;
import com.example.reedbook.all.view.MainActivity;
import com.example.reedbook.market.modle.MarketRecommendItem;

import java.util.List;

public class MarketRecommendRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<MarketRecommendItem> items;
    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;
    private int itemWidth;
    private SparseIntArray imageHeightCache = new SparseIntArray();
    private Context context;
    private MainActivity mainActivity;
    public int getItemCount(){
        return items.size();
    }
    public MarketRecommendRecyclerAdapter(List<MarketRecommendItem> items,Context context,MainActivity mainActivity){
        this.items=items;
        this.context=context;
        this.itemWidth = calculateItemWidth();
        this.mainActivity=mainActivity;
        preCalculateHeights();
    }
    private int calculateItemWidth() {
        DisplayMetrics dm = context.getResources().getDisplayMetrics();
        return (dm.widthPixels - dipToPx(16)) / 2;
    }
    private int dipToPx(int dip) {
        return (int) (dip * context.getResources().getDisplayMetrics().density);
    }

    private void preCalculateHeights() {
        if (items.isEmpty()) return;

        // 使用图片资源ID作为key，确保同一图片有相同高度
        for (MarketRecommendItem item : items) {
            if(item instanceof MarketRecommendItem.MarketRecommendGoods){
                int imageResId = ((MarketRecommendItem.MarketRecommendGoods) item).getPicture();

                // 如果这个图片的高度还没有计算过，则计算并缓存
                if (imageHeightCache.indexOfKey(imageResId) < 0) {
                    // 根据图片资源ID生成确定性的高度（同一图片始终相同高度）
                    int height = calculateHeightFromAspectRatio(imageResId);
                    imageHeightCache.put(imageResId, height);
                }

                // 设置item的固定高度
                ((MarketRecommendItem.MarketRecommendGoods) item).setFixedHeight (imageHeightCache.get(imageResId));
            }
        }
    }
    private int calculateHeightFromAspectRatio(int imageResId) {
        try {
            // 获取图片的原始尺寸
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(context.getResources(), imageResId, options);

            int originalWidth = options.outWidth;
            int originalHeight = options.outHeight;

            if (originalWidth > 0 && originalHeight > 0) {
                // 根据宽高比计算高度
                return (int) ((float) originalHeight / originalWidth * itemWidth);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 如果计算失败，使用默认高度
        return 400;
    }
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent,int viewType){
       if(viewType==TYPE_HEADER){
           View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.market_recommend_head,parent,false);
           return new MarketRecommendRecyclerAdapter.HeadViewHolder(view);
       }else{
           View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.market_recommend_goods,parent,false);
           return new MarketRecommendRecyclerAdapter.ItemViewHolder(view);
       }
    }
    public void onBindViewHolder(RecyclerView.ViewHolder holder,int position){
        if (position < 0 || position >= items.size()) {
            return;
        }

        MarketRecommendItem item = items.get(position);
        if(holder instanceof ItemViewHolder && item instanceof MarketRecommendItem.MarketRecommendGoods){
            ((ItemViewHolder) holder).onbind((MarketRecommendItem.MarketRecommendGoods)item,itemWidth,mainActivity);
        }else if(holder instanceof HeadViewHolder && item instanceof MarketRecommendItem.MarketRecommendHead){
            ((HeadViewHolder) holder).onbind((MarketRecommendItem.MarketRecommendHead) item);
            StaggeredGridLayoutManager.LayoutParams layoutParams =
                    (StaggeredGridLayoutManager.LayoutParams) holder.itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.setFullSpan(true);
            }
        }

    }
    public int getItemViewType(int position) {
        if (items.get(position) instanceof MarketRecommendItem.MarketRecommendHead) {
            return TYPE_HEADER;
        }
        return TYPE_ITEM;
    }
    static class HeadViewHolder extends RecyclerView.ViewHolder{
        private ViewPager2 viewPager2;
        private ImageView imageView;
        private MarketRecommendCarousel carousel;
        public HeadViewHolder(View view){
            super(view);
            viewPager2=view.findViewById(R.id.market_recommend_head_viewpager);
            imageView=view.findViewById(R.id.market_recommend_head_circelpicture);
            carousel=new MarketRecommendCarousel(itemView.getContext(),viewPager2);
        }
        public void onbind(MarketRecommendItem.MarketRecommendHead item){
            carousel.setDate(item.getPictures());
            carousel.initViews();
            Glide.with(itemView.getContext())
                    .load(R.drawable.toolbar_background)
                    .apply(RequestOptions.bitmapTransform(new CircleCrop()))
                    .into(imageView);
        }
    }
    static class ItemViewHolder extends RecyclerView.ViewHolder{
        private ImageView picture;
        private TextView name;
        private TextView walfare;
        private TextView price;
        private TextView volume;
        private int itemWidth;
        public ItemViewHolder(View view){
            super(view);
            picture=view.findViewById(R.id.market_recommend_goods_picture);
            name=view.findViewById(R.id.market_recommend_goods_name);
            walfare=view.findViewById(R.id.market_recommend_goods_welfare);
            price=view.findViewById(R.id.market_recommend_goods_price);
            volume=view.findViewById(R.id.market_recommend_goods_volume);
        }
        public void onbind(MarketRecommendItem.MarketRecommendGoods item,int itemWidth,MainActivity mainActivity){
            this.itemWidth=itemWidth;
            loadImageWithFixedHeight(item.getPicture(), item.getFixedHeight());
            name.setText(item.getName());
            walfare.setText(item.getWelface());
            price.setText(doubleToStringBigDecimal(item.getPrice()));
            volume.setText("已售"+item.getVolume());
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    mainActivity.replaceFragment(new GoodsFragment());
                }
            });
        }
        private String doubleToStringBigDecimal(double number) {
            BigDecimal bd = new BigDecimal(String.valueOf(number));
            bd = bd.stripTrailingZeros();
            return bd.toPlainString();
        }
        private void loadImageWithFixedHeight( int imageRes, int fixedHeight) {
            if (picture == null) return;

            // 直接使用固定高度，不重新计算
            ViewGroup.LayoutParams params = picture.getLayoutParams();
            if (params == null) {
                params = new ViewGroup.LayoutParams(itemWidth, fixedHeight);
            } else {
                params.width = itemWidth;
                params.height = fixedHeight;
            }
           picture.setLayoutParams(params);

            Glide.with(itemView.getContext()).clear(picture);

            Glide.with(itemView.getContext())
                    .load(imageRes)
                    .centerCrop()
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .skipMemoryCache(false)
                    .placeholder(picture.getDrawable())
                    .dontAnimate()
                    .override(itemWidth, fixedHeight)
                    .centerCrop()
                    .into(picture);
        }

    }
}
