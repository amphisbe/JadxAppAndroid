package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.qQ.ed;
import com.bytedance.sdk.component.utils.GEA;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AdSlot {
    public static final int ANCHORED_BANNER = 2;
    public static final int FIX_BANNER = 1;
    public static final int INLINE_BANNER = 3;
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_OPEN_AD = 3;
    public static final int TYPE_REWARD_VIDEO = 7;
    private String CjQ;
    private String GEA;
    private int HFI;
    private int JEb;
    private int JXf;
    private String NJ;
    private int QgL;
    private boolean TH;
    private int VN;
    private Map<String, Object> Vgq;
    private String YF;
    private String ZAy;
    private String blP;
    private boolean bzE;
    private String cMH;
    private int ed;
    private int hjQ;
    private int lw;
    private int nZD;
    private String par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18291pc;
    private boolean qQ;
    private String uLe;
    private int ycf;
    private float ys;
    private boolean zJF;

    public static class Builder {
        private String CjQ;
        private String GEA;
        private String NJ;
        private float QgL;
        private boolean TH;
        private String YF;
        private String ZAy;
        private String bzE;
        private int cMH;
        private int nZD;
        private float par;
        private String uLe;
        private int ed = MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK;
        private int JXf = 320;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final boolean f18292pc = true;
        private int ys = 1;
        private final String HFI = "";
        private final int qQ = 0;
        private String JEb = "defaultUser";
        private boolean blP = true;
        private Map<String, Object> VN = null;
        private int lw = 1;

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.ZAy = this.ZAy;
            adSlot.HFI = this.ys;
            adSlot.qQ = true;
            adSlot.ed = this.ed;
            adSlot.JXf = this.JXf;
            float f5 = this.par;
            if (f5 <= 0.0f) {
                adSlot.f18291pc = this.ed;
                adSlot.ys = this.JXf;
            } else {
                adSlot.f18291pc = f5;
                adSlot.ys = this.QgL;
            }
            adSlot.CjQ = "";
            adSlot.JEb = 0;
            adSlot.cMH = this.CjQ;
            adSlot.par = this.JEb;
            adSlot.QgL = this.cMH;
            adSlot.TH = this.blP;
            adSlot.bzE = this.TH;
            adSlot.GEA = this.bzE;
            adSlot.NJ = this.GEA;
            adSlot.uLe = this.NJ;
            adSlot.YF = this.uLe;
            adSlot.blP = this.YF;
            adSlot.Vgq = this.VN;
            adSlot.hjQ = this.nZD;
            adSlot.ycf = this.lw;
            return adSlot;
        }

        public Builder isExpressAd(boolean z3) {
            this.TH = z3;
            return this;
        }

        public Builder setAdCount(int i7) {
            if (i7 <= 0) {
                i7 = 1;
            }
            if (i7 > 20) {
                i7 = 20;
            }
            this.ys = i7;
            return this;
        }

        public Builder setAdId(String str) {
            this.GEA = str;
            return this;
        }

        public Builder setBannerType(int i7) {
            this.lw = i7;
            return this;
        }

        public Builder setCodeId(String str) {
            this.ZAy = str;
            return this;
        }

        public Builder setCreativeId(String str) {
            this.NJ = str;
            return this;
        }

        public Builder setDurationSlotType(int i7) {
            this.nZD = i7;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f5, float f10) {
            this.par = f5;
            this.QgL = f10;
            return this;
        }

        public Builder setExt(String str) {
            this.uLe = str;
            return this;
        }

        public Builder setImageAcceptedSize(int i7, int i9) {
            this.ed = i7;
            this.JXf = i9;
            return this;
        }

        public Builder setIsAutoPlay(boolean z3) {
            this.blP = z3;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.CjQ = str;
            return this;
        }

        public Builder setNativeAdType(int i7) {
            this.cMH = i7;
            return this;
        }

        public Builder setRequestExtraMap(Map<String, Object> map) {
            this.VN = map;
            return this;
        }

        public Builder setRewardAmount(int i7) {
            return this;
        }

        public Builder setRewardName(String str) {
            return this;
        }

        public Builder setSupportDeepLink(boolean z3) {
            return this;
        }

        public Builder setUserData(String str) {
            this.YF = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.JEb = str;
            return this;
        }

        public Builder withBid(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if (GEA.pc()) {
                ed.ZAy(str);
            }
            this.bzE = str;
            return this;
        }
    }

    public static int getPosition(int i7) {
        if (i7 == 1) {
            return 2;
        }
        if (i7 != 2) {
            return (i7 == 3 || i7 == 4 || i7 == 7 || i7 == 8) ? 5 : 3;
        }
        return 4;
    }

    public static AdSlot getSlot(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Builder builder = new Builder();
        try {
            int iOptInt = jSONObject.optInt("mImgAcceptedWidth", MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK);
            int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", 320);
            double dOptDouble = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
            double dOptDouble2 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
            builder.setCodeId(jSONObject.optString("mCodeId", null));
            builder.setAdCount(jSONObject.optInt("mAdCount", 1));
            builder.setIsAutoPlay(jSONObject.optBoolean("mIsAutoPlay"));
            builder.setImageAcceptedSize(iOptInt, iOptInt2);
            builder.setExpressViewAcceptedSize(Double.valueOf(dOptDouble).floatValue(), Double.valueOf(dOptDouble2).floatValue());
            builder.setSupportDeepLink(jSONObject.optBoolean("mSupportDeepLink", false));
            builder.setRewardName(jSONObject.optString("mRewardName", null));
            builder.setRewardAmount(jSONObject.optInt("mRewardAmount"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra", null));
            builder.setUserID(jSONObject.optString("mUserID", null));
            builder.setNativeAdType(jSONObject.optInt("mNativeAdType"));
            builder.isExpressAd(jSONObject.optBoolean("mIsExpressAd"));
            builder.withBid(jSONObject.optString("mBidAdm"));
            builder.setAdId(jSONObject.optString("mAdId"));
            builder.setCreativeId(jSONObject.optString("mCreativeId"));
            builder.setExt(jSONObject.optString("mExt"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra"));
            builder.setBannerType(jSONObject.optInt("mBannerType"));
        } catch (Exception unused) {
        }
        AdSlot adSlotBuild = builder.build();
        adSlotBuild.setDurationSlotType(jSONObject.optInt("mDurationSlotType"));
        return adSlotBuild;
    }

    public int getAdCount() {
        return this.HFI;
    }

    public String getAdId() {
        return this.NJ;
    }

    public int getBannerType() {
        return this.ycf;
    }

    public String getBidAdm() {
        return this.GEA;
    }

    public String getCodeId() {
        return this.ZAy;
    }

    public String getCreativeId() {
        return this.uLe;
    }

    public int getDurationSlotType() {
        return this.hjQ;
    }

    public float getExpressViewAcceptedHeight() {
        return this.ys;
    }

    public float getExpressViewAcceptedWidth() {
        return this.f18291pc;
    }

    public String getExt() {
        return this.YF;
    }

    public int getImgAcceptedHeight() {
        return this.JXf;
    }

    public int getImgAcceptedWidth() {
        return this.ed;
    }

    public int getIsRotateBanner() {
        return this.VN;
    }

    public String getMediaExtra() {
        return this.cMH;
    }

    public Map<String, Object> getRequestExtraMap() {
        return this.Vgq;
    }

    public int getRewardAmount() {
        return this.JEb;
    }

    public String getRewardName() {
        return this.CjQ;
    }

    public int getRotateOrder() {
        return this.lw;
    }

    public int getRotateTime() {
        return this.nZD;
    }

    public String getUserData() {
        return this.blP;
    }

    public String getUserID() {
        return this.par;
    }

    public boolean isAutoPlay() {
        return this.TH;
    }

    public boolean isExpressAd() {
        return this.bzE;
    }

    public boolean isPreload() {
        return this.zJF;
    }

    public boolean isSupportDeepLink() {
        return this.qQ;
    }

    public void setAdCount(int i7) {
        this.HFI = i7;
    }

    public void setDurationSlotType(int i7) {
        this.hjQ = i7;
    }

    public void setExpressViewAccepted(float f5, float f10) {
        this.f18291pc = f5;
        this.ys = f10;
    }

    public void setIsRotateBanner(int i7) {
        this.VN = i7;
    }

    public void setPreload(boolean z3) {
        this.zJF = z3;
    }

    public void setRotateOrder(int i7) {
        this.lw = i7;
    }

    public void setRotateTime(int i7) {
        this.nZD = i7;
    }

    public void setUserData(String str) {
        this.blP = str;
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.ZAy);
            jSONObject.put("mAdCount", this.HFI);
            jSONObject.put("mIsAutoPlay", this.TH);
            jSONObject.put("mImgAcceptedWidth", this.ed);
            jSONObject.put("mImgAcceptedHeight", this.JXf);
            jSONObject.put("mExpressViewAcceptedWidth", this.f18291pc);
            jSONObject.put("mExpressViewAcceptedHeight", this.ys);
            jSONObject.put("mSupportDeepLink", this.qQ);
            jSONObject.put("mRewardName", this.CjQ);
            jSONObject.put("mRewardAmount", this.JEb);
            jSONObject.put("mMediaExtra", this.cMH);
            jSONObject.put("mUserID", this.par);
            jSONObject.put("mNativeAdType", this.QgL);
            jSONObject.put("mIsExpressAd", this.bzE);
            jSONObject.put("mAdId", this.NJ);
            jSONObject.put("mCreativeId", this.uLe);
            jSONObject.put("mExt", this.YF);
            jSONObject.put("mBidAdm", this.GEA);
            jSONObject.put("mUserData", this.blP);
            jSONObject.put("mDurationSlotType", this.hjQ);
            jSONObject.put("mBannerType", this.ycf);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }

    private AdSlot() {
        this.TH = true;
        this.bzE = false;
        this.VN = 0;
        this.nZD = 0;
        this.lw = 0;
        this.ycf = 1;
    }
}
