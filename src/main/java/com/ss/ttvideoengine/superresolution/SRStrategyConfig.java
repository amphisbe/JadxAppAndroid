package com.ss.ttvideoengine.superresolution;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SRStrategyConfig {
    public static final int KEY_EFFECT = 1;
    private Integer mCurrentDuration;
    private Float mCurrentFps;
    private Integer mCurrentHeight;
    private Integer mCurrentPower;
    private Integer mCurrentScene;
    private Integer mCurrentVideoFormatType;
    private Integer mCurrentWidth;
    private Bundle mEffectBuddle;
    private Boolean mEnableHdr;
    private Boolean mEnableSR;
    private Boolean mEnableSpeed;
    private String mExtraConfig;
    private Map<String, String> mExtraInfo = new HashMap();
    private Boolean mIsCharging;
    private Boolean mIsHdr;
    private Boolean mIsSpeed;
    private Long mMaxDuration;
    private Float mMaxFps;
    private Integer mMaxHeight;
    private Integer mMaxWidth;
    private Long mMinDuration;
    private Integer mMinPower;
    private Boolean mResolutionChanged;
    private Integer mSRPercent;
    private Integer mScreenWidth;
    ISRStatusListener mStatusListener;
    ISRStrategyListener mStrategyListener;
    private Integer mStrategyType;
    private Integer mSupportScene;
    private Integer mVideoFormatType;

    public SRStrategyConfig() {
        resetAll();
    }

    public static SRStrategyConfig newConfig() {
        return new SRStrategyConfig();
    }

    public SRStrategyConfig enableSR(boolean z3) {
        this.mEnableSR = Boolean.valueOf(z3);
        return this;
    }

    public SRStrategyConfig enableSpeed(boolean z3) {
        this.mEnableSpeed = Boolean.valueOf(z3);
        return this;
    }

    public Integer getCurrentDuration() {
        return this.mCurrentDuration;
    }

    public Float getCurrentFps() {
        return this.mCurrentFps;
    }

    public Integer getCurrentHeight() {
        return this.mCurrentHeight;
    }

    public Integer getCurrentPower() {
        return this.mCurrentPower;
    }

    public Integer getCurrentScene() {
        return this.mCurrentScene;
    }

    public Integer getCurrentVideoFormatType() {
        return this.mCurrentVideoFormatType;
    }

    public Integer getCurrentWidth() {
        return this.mCurrentWidth;
    }

    public Boolean getEnableHdr() {
        return this.mEnableHdr;
    }

    public Boolean getEnableSR() {
        return this.mEnableSR;
    }

    public Boolean getEnableSpeed() {
        return this.mEnableSpeed;
    }

    public String getExtraConfig() {
        return this.mExtraConfig;
    }

    public Map<String, String> getExtraInfo() {
        return this.mExtraInfo;
    }

    public Boolean getIsCharging() {
        return this.mIsCharging;
    }

    public Boolean getIsHdr() {
        return this.mIsHdr;
    }

    public Boolean getIsSpeed() {
        return this.mIsSpeed;
    }

    public JSONObject getJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean bool = this.mEnableSR;
            if (bool != null) {
                jSONObject.put("e", bool.booleanValue() ? 1 : 0);
            }
            Integer num = this.mStrategyType;
            if (num != null) {
                jSONObject.put("st", num);
            }
            Integer num2 = this.mMaxWidth;
            if (num2 != null) {
                jSONObject.put("mw", num2);
            }
            Integer num3 = this.mMaxHeight;
            if (num3 != null) {
                jSONObject.put("mh", num3);
            }
            Integer num4 = this.mScreenWidth;
            if (num4 != null) {
                jSONObject.put("sw", num4);
            }
            Integer num5 = this.mCurrentWidth;
            if (num5 != null) {
                jSONObject.put("cw", num5);
            }
            Integer num6 = this.mCurrentHeight;
            if (num6 != null) {
                jSONObject.put("ch", num6);
            }
            Integer num7 = this.mVideoFormatType;
            if (num7 != null) {
                jSONObject.put("ft", num7);
            }
            Integer num8 = this.mCurrentVideoFormatType;
            if (num8 != null) {
                jSONObject.put("cft", num8);
            }
            Long l9 = this.mMinDuration;
            if (l9 != null) {
                jSONObject.put("mid", l9);
            }
            Long l10 = this.mMaxDuration;
            if (l10 != null) {
                jSONObject.put("mad", l10);
            }
            Integer num9 = this.mCurrentDuration;
            if (num9 != null) {
                jSONObject.put("cd", num9);
            }
            Integer num10 = this.mSupportScene;
            if (num10 != null) {
                jSONObject.put("ss", num10);
            }
            Integer num11 = this.mCurrentScene;
            if (num11 != null) {
                jSONObject.put(SRStrategy.MEDIAINFO_KEY_CACHE_SIZE, num11);
            }
            Boolean bool2 = this.mEnableSpeed;
            if (bool2 != null) {
                jSONObject.put("es", bool2.booleanValue() ? 1 : 0);
            }
            Boolean bool3 = this.mIsSpeed;
            if (bool3 != null) {
                jSONObject.put("is", bool3.booleanValue() ? 1 : 0);
            }
            Float f5 = this.mMaxFps;
            if (f5 != null) {
                jSONObject.put("mf", f5);
            }
            Float f10 = this.mCurrentFps;
            if (f10 != null) {
                jSONObject.put("cf", f10);
            }
            Boolean bool4 = this.mEnableHdr;
            if (bool4 != null) {
                jSONObject.put("eh", bool4.booleanValue() ? 1 : 0);
            }
            Boolean bool5 = this.mIsHdr;
            if (bool5 != null) {
                jSONObject.put("ih", bool5.booleanValue() ? 1 : 0);
            }
            if (this.mExtraInfo != null) {
                jSONObject.put("ei", new JSONObject(this.mExtraInfo));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public ISRStatusListener getListener() {
        return this.mStatusListener;
    }

    public Long getMaxDuration() {
        return this.mMaxDuration;
    }

    public Float getMaxFps() {
        return this.mMaxFps;
    }

    public Integer getMaxHeight() {
        return this.mMaxHeight;
    }

    public Integer getMaxWidth() {
        return this.mMaxWidth;
    }

    public Long getMinDuration() {
        return this.mMinDuration;
    }

    public Integer getMinPower() {
        return this.mMinPower;
    }

    public Boolean getResolutionChanged() {
        return this.mResolutionChanged;
    }

    public Integer getSRPercent() {
        return this.mSRPercent;
    }

    public Integer getScreenWidth() {
        return this.mScreenWidth;
    }

    public ISRStrategyListener getStrategyListener() {
        return this.mStrategyListener;
    }

    public Integer getStrategyType() {
        return this.mStrategyType;
    }

    public Integer getSupportScene() {
        return this.mSupportScene;
    }

    @Nullable
    public Object getValue(int i7, Object obj) {
        return i7 != 1 ? obj : this.mEffectBuddle;
    }

    public Integer getVideoFormatType() {
        return this.mVideoFormatType;
    }

    public void resetAll() {
        this.mEnableSR = null;
        this.mVideoFormatType = null;
        this.mMinDuration = null;
        this.mMaxDuration = null;
        this.mMinPower = null;
        this.mSupportScene = null;
        this.mEnableSpeed = null;
        this.mSRPercent = null;
        this.mMaxWidth = null;
        this.mMaxHeight = null;
        this.mMaxFps = null;
        this.mEnableHdr = null;
        this.mCurrentVideoFormatType = null;
        this.mCurrentDuration = null;
        this.mCurrentPower = null;
        this.mIsCharging = null;
        this.mCurrentScene = null;
        this.mIsSpeed = null;
        this.mCurrentWidth = null;
        this.mCurrentHeight = null;
        this.mCurrentFps = null;
        this.mIsHdr = null;
        this.mExtraConfig = null;
        this.mExtraInfo.clear();
        this.mStatusListener = null;
        this.mResolutionChanged = null;
        this.mStrategyType = null;
        this.mScreenWidth = null;
        this.mStrategyListener = null;
        this.mEffectBuddle = null;
    }

    public void resetStream() {
        this.mMaxFps = null;
        this.mCurrentVideoFormatType = null;
        this.mCurrentDuration = null;
        this.mCurrentWidth = null;
        this.mCurrentHeight = null;
        this.mCurrentFps = null;
        this.mIsHdr = null;
        this.mResolutionChanged = null;
        this.mIsSpeed = null;
        this.mStrategyType = null;
    }

    public SRStrategyConfig resolutionChanged(boolean z3) {
        this.mResolutionChanged = Boolean.valueOf(z3);
        return this;
    }

    public void setCurrentDuration(int i7) {
        this.mCurrentDuration = Integer.valueOf(i7);
    }

    public SRStrategyConfig setCurrentFps(float f5) {
        this.mCurrentFps = Float.valueOf(f5);
        return this;
    }

    public SRStrategyConfig setCurrentHeight(int i7) {
        this.mCurrentHeight = Integer.valueOf(i7);
        return this;
    }

    public SRStrategyConfig setCurrentPower(int i7) {
        this.mCurrentPower = Integer.valueOf(i7);
        return this;
    }

    public SRStrategyConfig setCurrentScene(int i7) {
        this.mCurrentScene = Integer.valueOf(i7);
        return this;
    }

    public void setCurrentVideoFormatType(int i7) {
        this.mCurrentVideoFormatType = Integer.valueOf(i7);
    }

    public SRStrategyConfig setCurrentWidth(int i7) {
        this.mCurrentWidth = Integer.valueOf(i7);
        return this;
    }

    public SRStrategyConfig setDurationRangeSecond(long j, long j9) {
        this.mMinDuration = Long.valueOf(j);
        this.mMaxDuration = Long.valueOf(j9);
        return this;
    }

    public SRStrategyConfig setEnableHdr(boolean z3) {
        this.mEnableHdr = Boolean.valueOf(z3);
        return this;
    }

    public SRStrategyConfig setExtraConfig(String str) {
        this.mExtraConfig = str;
        return this;
    }

    public SRStrategyConfig setExtraInfo(Map<String, String> map) {
        this.mExtraInfo = map;
        return this;
    }

    public SRStrategyConfig setIsCharging(boolean z3) {
        this.mIsCharging = Boolean.valueOf(z3);
        return this;
    }

    public SRStrategyConfig setIsHdr(boolean z3) {
        this.mIsHdr = Boolean.valueOf(z3);
        return this;
    }

    public SRStrategyConfig setIsSpeed(boolean z3) {
        this.mIsSpeed = Boolean.valueOf(z3);
        return this;
    }

    public SRStrategyConfig setListener(ISRStatusListener iSRStatusListener) {
        this.mStatusListener = iSRStatusListener;
        return this;
    }

    public SRStrategyConfig setMaxFps(float f5) {
        this.mMaxFps = Float.valueOf(f5);
        return this;
    }

    public SRStrategyConfig setMaxHeight(int i7) {
        this.mMaxHeight = Integer.valueOf(i7);
        return this;
    }

    public SRStrategyConfig setMaxWidth(int i7) {
        this.mMaxWidth = Integer.valueOf(i7);
        return this;
    }

    public SRStrategyConfig setMinPower(int i7) {
        this.mMinPower = Integer.valueOf(i7);
        return this;
    }

    public SRStrategyConfig setSRPercent(int i7) {
        this.mSRPercent = Integer.valueOf(i7);
        return this;
    }

    public SRStrategyConfig setScreenWidth(int i7) {
        this.mScreenWidth = Integer.valueOf(i7);
        return this;
    }

    public SRStrategyConfig setStrategyListener(ISRStrategyListener iSRStrategyListener) {
        this.mStrategyListener = iSRStrategyListener;
        return this;
    }

    public SRStrategyConfig setStrategyType(int i7) {
        this.mStrategyType = Integer.valueOf(i7);
        return this;
    }

    public SRStrategyConfig setSupportScene(int i7) {
        this.mSupportScene = Integer.valueOf(i7);
        return this;
    }

    public SRStrategyConfig setValue(int i7, Object obj) {
        if (i7 == 1) {
            this.mEffectBuddle = (Bundle) obj;
        }
        return this;
    }

    public SRStrategyConfig setVideoFormatType(int i7) {
        this.mVideoFormatType = Integer.valueOf(i7);
        return this;
    }

    public String toString() {
        return getJson().toString();
    }

    public void updateFrom(SRStrategyConfig sRStrategyConfig) {
        if (sRStrategyConfig == null) {
            return;
        }
        Boolean resolutionChanged = sRStrategyConfig.getResolutionChanged();
        if (resolutionChanged != null) {
            this.mResolutionChanged = resolutionChanged;
        }
        Boolean enableSR = sRStrategyConfig.getEnableSR();
        if (enableSR != null) {
            this.mEnableSR = enableSR;
        }
        Integer videoFormatType = sRStrategyConfig.getVideoFormatType();
        if (videoFormatType != null) {
            this.mVideoFormatType = videoFormatType;
        }
        Long minDuration = sRStrategyConfig.getMinDuration();
        if (minDuration != null) {
            this.mMinDuration = minDuration;
        }
        Long maxDuration = sRStrategyConfig.getMaxDuration();
        if (maxDuration != null) {
            this.mMaxDuration = maxDuration;
        }
        Integer minPower = sRStrategyConfig.getMinPower();
        if (minPower != null) {
            this.mMinPower = minPower;
        }
        Integer supportScene = sRStrategyConfig.getSupportScene();
        if (supportScene != null) {
            this.mSupportScene = supportScene;
        }
        Boolean enableSpeed = sRStrategyConfig.getEnableSpeed();
        if (enableSpeed != null) {
            this.mEnableSpeed = enableSpeed;
        }
        Integer sRPercent = sRStrategyConfig.getSRPercent();
        if (sRPercent != null) {
            this.mSRPercent = sRPercent;
        }
        Integer maxWidth = sRStrategyConfig.getMaxWidth();
        if (maxWidth != null) {
            this.mMaxWidth = maxWidth;
        }
        Integer maxHeight = sRStrategyConfig.getMaxHeight();
        if (maxHeight != null) {
            this.mMaxHeight = maxHeight;
        }
        Float maxFps = sRStrategyConfig.getMaxFps();
        if (maxFps != null) {
            this.mMaxFps = maxFps;
        }
        Boolean enableHdr = sRStrategyConfig.getEnableHdr();
        if (enableHdr != null) {
            this.mEnableHdr = enableHdr;
        }
        Integer currentVideoFormatType = sRStrategyConfig.getCurrentVideoFormatType();
        if (currentVideoFormatType != null) {
            this.mCurrentVideoFormatType = currentVideoFormatType;
        }
        Integer currentDuration = sRStrategyConfig.getCurrentDuration();
        if (currentDuration != null) {
            this.mCurrentDuration = currentDuration;
        }
        Integer currentPower = sRStrategyConfig.getCurrentPower();
        if (currentPower != null) {
            this.mCurrentPower = currentPower;
        }
        Boolean isCharging = sRStrategyConfig.getIsCharging();
        if (isCharging != null) {
            this.mIsCharging = isCharging;
        }
        Integer currentScene = sRStrategyConfig.getCurrentScene();
        if (currentScene != null) {
            this.mCurrentScene = currentScene;
        }
        Boolean isSpeed = sRStrategyConfig.getIsSpeed();
        if (isSpeed != null) {
            this.mIsSpeed = isSpeed;
        }
        Integer currentWidth = sRStrategyConfig.getCurrentWidth();
        if (currentWidth != null) {
            this.mCurrentWidth = currentWidth;
        }
        Integer currentHeight = sRStrategyConfig.getCurrentHeight();
        if (currentHeight != null) {
            this.mCurrentHeight = currentHeight;
        }
        Float currentFps = sRStrategyConfig.getCurrentFps();
        if (currentFps != null) {
            this.mCurrentFps = currentFps;
        }
        Boolean isHdr = sRStrategyConfig.getIsHdr();
        if (isHdr != null) {
            this.mIsHdr = isHdr;
        }
        ISRStatusListener listener = sRStrategyConfig.getListener();
        if (listener != null) {
            this.mStatusListener = listener;
        }
        ISRStrategyListener strategyListener = sRStrategyConfig.getStrategyListener();
        if (strategyListener != null) {
            this.mStrategyListener = strategyListener;
        }
        Integer strategyType = sRStrategyConfig.getStrategyType();
        if (strategyType != null) {
            this.mStrategyType = strategyType;
        }
        Integer screenWidth = sRStrategyConfig.getScreenWidth();
        if (screenWidth != null) {
            this.mScreenWidth = screenWidth;
        }
        Map<String, String> extraInfo = sRStrategyConfig.getExtraInfo();
        if (extraInfo != null) {
            this.mExtraInfo.putAll(extraInfo);
        }
        Object value = sRStrategyConfig.getValue(1, null);
        if (value != null) {
            this.mEffectBuddle = (Bundle) value;
        }
    }
}
