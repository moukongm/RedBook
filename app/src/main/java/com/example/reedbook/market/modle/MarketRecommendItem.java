package com.example.reedbook.market.modle;

import java.util.List;

public class MarketRecommendItem {
    public static class MarketRecommendHead extends MarketRecommendItem{
        private List<Integer> pictures;
        public MarketRecommendHead(List<Integer> pictures){
            this.pictures=pictures;
        }

        public List<Integer> getPictures() {
            return pictures;
        }
    }
    public static class MarketRecommendGoods extends MarketRecommendItem{
        private int picture;
        private String name;
        private String welface;
        private double price;
        private int volume;

        private int fixedHeight;
        public MarketRecommendGoods(int picture,String name,String welface,double price,int wolume){
            this.picture=picture;
            this.name=name;
            this.welface=welface;
            this.price=price;
            this.volume=wolume;

        }

        public String getName() {
            return name;
        }

        public int getPicture() {
            return picture;
        }

        public double getPrice() {
            return price;
        }

        public int getVolume() {
            return volume;
        }

        public String getWelface() {
            return welface;
        }
        public int getFixedHeight() {
            return fixedHeight;
        }

        public void setFixedHeight(int fixedHeight) {
            this.fixedHeight = fixedHeight;
        }
    }
}
