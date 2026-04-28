package com.ss.ttvideoengine.selector.gracie;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.selector.Selector;
import com.ss.ttvideoengine.superresolution.SRStrategyConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class GracieSelector implements Selector {
    private static final int DEFAULT_ONCE_TYPE = 8;
    public static final int SELECT_SCENE_PRELOAD = 0;
    public static final int SELECT_SCENE_STARTUP = 1;
    private static int sSpeedType = 4;
    private final int mOnceT;
    private final int mScene;

    public static class Params {
        Map<Integer, Object> mMaps = new HashMap();

        public Params abrMax(int i7, String str) {
            if (!TextUtils.isEmpty(str)) {
                this.mMaps.put(Integer.valueOf(ParamsKey.GRACIE_MAX_RESOLUTION_QUALITY.ordinal()), str);
            }
            if (i7 >= 0) {
                this.mMaps.put(Integer.valueOf(ParamsKey.GRACIE_MAX_RESOLUTION_INDEX.ordinal()), Integer.valueOf(i7));
            }
            return this;
        }

        public Params aggressivePortraitLowBitrate(int i7) {
            this.mMaps.put(Integer.valueOf(ParamsKey.AGGR_PORTRAIT_LOW_BIT.ordinal()), Integer.valueOf(i7));
            return this;
        }

        public Map<Integer, Object> build() {
            return this.mMaps;
        }

        public Params cellularMax(int i7, String str) {
            if (!TextUtils.isEmpty(str)) {
                this.mMaps.put(Integer.valueOf(ParamsKey.CELLULAR_MAX_RESOLUTION_QUALITY.ordinal()), str);
            }
            if (i7 >= 0) {
                this.mMaps.put(Integer.valueOf(ParamsKey.CELLULAR_MAX_RESOLUTION_INDEX.ordinal()), Integer.valueOf(i7));
            }
            return this;
        }

        public Params displaySize(int i7, int i9) {
            this.mMaps.put(Integer.valueOf(ParamsKey.DISPLAY_WIDTH.ordinal()), Integer.valueOf(i7));
            this.mMaps.put(Integer.valueOf(ParamsKey.DISPLAY_HEIGHT.ordinal()), Integer.valueOf(i9));
            return this;
        }

        public Params downgrade(int i7, String str) {
            if (!TextUtils.isEmpty(str)) {
                this.mMaps.put(Integer.valueOf(ParamsKey.DOWNGRADE_RESOLUTION_QUALITY.ordinal()), str);
            }
            if (i7 >= 0) {
                this.mMaps.put(Integer.valueOf(ParamsKey.DOWNGRADE_RESOLUTION_INDEX.ordinal()), Integer.valueOf(i7));
            }
            return this;
        }

        public Params screenSize(int i7, int i9) {
            this.mMaps.put(Integer.valueOf(ParamsKey.SCREEN_WIDTH.ordinal()), Integer.valueOf(i7));
            this.mMaps.put(Integer.valueOf(ParamsKey.SCREEN_HEIGHT.ordinal()), Integer.valueOf(i9));
            return this;
        }

        public Params srStrategyConfig(SRStrategyConfig sRStrategyConfig) {
            if (sRStrategyConfig == null) {
                return this;
            }
            sRStrategyConfig.setStrategyType(0);
            this.mMaps.put(Integer.valueOf(ParamsKey.SR_STRATEGY_CONFIG.ordinal()), sRStrategyConfig);
            return this;
        }

        public Params tags(String str, String str2) {
            if (!TextUtils.isEmpty(str)) {
                this.mMaps.put(Integer.valueOf(ParamsKey.TAG.ordinal()), str);
            }
            if (!TextUtils.isEmpty(str2)) {
                this.mMaps.put(Integer.valueOf(ParamsKey.SUB_TAG.ordinal()), str2);
            }
            return this;
        }

        public Params userExpected(int i7, String str) {
            if (!TextUtils.isEmpty(str)) {
                this.mMaps.put(Integer.valueOf(ParamsKey.USER_EXPECTED_RESOLUTION_QUALITY.ordinal()), str);
            }
            if (i7 >= 0) {
                this.mMaps.put(Integer.valueOf(ParamsKey.USER_EXPECTED_RESOLUTION_INDEX.ordinal()), Integer.valueOf(i7));
            }
            return this;
        }

        public Params wifiDefault(int i7, String str) {
            if (!TextUtils.isEmpty(str)) {
                this.mMaps.put(Integer.valueOf(ParamsKey.WIFI_DEFAULT_RESOLUTION_QUALITY.ordinal()), str);
            }
            if (i7 >= 0) {
                this.mMaps.put(Integer.valueOf(ParamsKey.WIFI_DEFAULT_RESOLUTION_INDEX.ordinal()), Integer.valueOf(i7));
            }
            return this;
        }
    }

    public enum ParamsKey {
        SCREEN_WIDTH,
        SCREEN_HEIGHT,
        DISPLAY_WIDTH,
        DISPLAY_HEIGHT,
        WIFI_DEFAULT_RESOLUTION_INDEX,
        WIFI_DEFAULT_RESOLUTION_QUALITY,
        CELLULAR_MAX_RESOLUTION_INDEX,
        CELLULAR_MAX_RESOLUTION_QUALITY,
        USER_EXPECTED_RESOLUTION_INDEX,
        USER_EXPECTED_RESOLUTION_QUALITY,
        GRACIE_MAX_RESOLUTION_INDEX,
        GRACIE_MAX_RESOLUTION_QUALITY,
        DOWNGRADE_RESOLUTION_INDEX,
        DOWNGRADE_RESOLUTION_QUALITY,
        SR_STRATEGY_CONFIG,
        TAG,
        SUB_TAG,
        AGGR_PORTRAIT_LOW_BIT
    }

    public GracieSelector(int i7) {
        this(i7, 8);
    }

    private static int getBitrate(int i7, int i9, @NonNull Map<Integer, Object> map, @NonNull IVideoModel iVideoModel) {
        Object obj = map.get(Integer.valueOf(i7));
        int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : -1;
        Object obj2 = map.get(Integer.valueOf(i9));
        if ((iIntValue == -1 || iIntValue == Resolution.Auto.getIndex()) && obj2 == null) {
            return -1;
        }
        HashMap map2 = new HashMap();
        map2.clear();
        if (obj2 instanceof String) {
            map2.put(32, (String) obj2);
        }
        VideoInfo videoInfo = iVideoModel.getVideoInfo(Resolution.valueOf(iIntValue), (Map<Integer, String>) map2, true);
        if (videoInfo != null) {
            return videoInfo.getValueInt(3);
        }
        return -1;
    }

    public static void setSpeedType(int i7) {
        sSpeedType = i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0551  */
    /* JADX WARN: Type inference failed for: r10v18, types: [com.bytedance.vcloud.abrmodule.ABRVideoStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [int] */
    /* JADX WARN: Type inference failed for: r11v23 */
    @Override // com.ss.ttvideoengine.selector.Selector
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ss.ttvideoengine.selector.SelectedInfo select(@androidx.annotation.Nullable com.ss.ttvideoengine.model.IVideoModel r26, @androidx.annotation.Nullable java.util.Map<java.lang.Integer, java.lang.Object> r27) {
        /*
            Method dump skipped, instruction units count: 1466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.selector.gracie.GracieSelector.select(com.ss.ttvideoengine.model.IVideoModel, java.util.Map):com.ss.ttvideoengine.selector.SelectedInfo");
    }

    public GracieSelector(int i7, int i9) {
        this.mScene = i7;
        this.mOnceT = i9;
    }
}
