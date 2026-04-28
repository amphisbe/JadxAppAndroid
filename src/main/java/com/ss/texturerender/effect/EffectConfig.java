package com.ss.texturerender.effect;

import Z1.a;
import com.ss.texturerender.TextureRenderLog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class EffectConfig {
    private static final String LOG_TAG = "EffectConfig";
    private int mEGLBitDepth;
    private ConcurrentHashMap<Integer, Integer> mEffectOpenMap;
    private int mTexType;
    private boolean openSR;
    private boolean openSharpen;
    private boolean openTile;

    public EffectConfig(int i7) {
        this.openSR = false;
        this.openSharpen = false;
        this.openTile = false;
        this.mEffectOpenMap = new ConcurrentHashMap<>();
        this.mEGLBitDepth = 8;
        this.mTexType = i7;
    }

    public int getEGLBitDepth() {
        return this.mEGLBitDepth;
    }

    public ConcurrentHashMap<Integer, Integer> getEffectConfigMap() {
        return this.mEffectOpenMap;
    }

    public boolean getEffectOpen(int i7) {
        Integer num = this.mEffectOpenMap.get(Integer.valueOf(i7));
        return num != null && num.intValue() == 1;
    }

    public boolean hasFboEffect() {
        for (Map.Entry<Integer, Integer> entry : this.mEffectOpenMap.entrySet()) {
            if (entry.getKey().intValue() != 1 && entry.getKey().intValue() != 5) {
                return true;
            }
        }
        return false;
    }

    public boolean isOpenSR() {
        return this.openSR;
    }

    public boolean isOpenSharpen() {
        return this.openSharpen;
    }

    public boolean isOpenTile() {
        return this.openTile;
    }

    public boolean isSubSet(EffectConfig effectConfig) {
        if (effectConfig.openSR && !this.openSR) {
            return false;
        }
        if (effectConfig.openSharpen && !this.openSharpen) {
            return false;
        }
        if (effectConfig.getEffectOpen(14) && !getEffectOpen(14)) {
            return false;
        }
        if (effectConfig.getEffectOpen(16) && !getEffectOpen(16)) {
            return false;
        }
        if (effectConfig.openSharpen || effectConfig.openSR || effectConfig.getEffectOpen(14) || effectConfig.getEffectOpen(16)) {
            return true;
        }
        return (this.openSR || this.openSharpen || getEffectOpen(14) || getEffectOpen(16)) ? false : true;
    }

    public void reset() {
        this.mEffectOpenMap.clear();
        this.openSR = false;
        this.openSharpen = false;
    }

    public void setEGLBitDepth(int i7) {
        this.mEGLBitDepth = i7;
    }

    public EffectConfig setEffectOpen(int i7, int i9) {
        TextureRenderLog.i(this.mTexType, LOG_TAG, a.e(i7, i9, "setEffectOpen effect:", ",isOpen:"));
        if (i7 == 1) {
            this.openSharpen = i9 == 1;
        }
        if (i7 == 5) {
            this.openSR = i9 == 1;
        }
        this.mEffectOpenMap.put(Integer.valueOf(i7), Integer.valueOf(i9));
        return this;
    }

    public EffectConfig setOpenSR(boolean z3) {
        this.openSR = z3;
        this.mEffectOpenMap.put(5, Integer.valueOf(z3 ? 1 : 0));
        return this;
    }

    public EffectConfig setOpenSharpen(boolean z3) {
        this.openSharpen = z3;
        this.mEffectOpenMap.put(1, Integer.valueOf(z3 ? 1 : 0));
        return this;
    }

    public EffectConfig setOpenTile(boolean z3) {
        this.openTile = z3;
        return this;
    }

    public void setTexType(int i7) {
        this.mTexType = i7;
    }

    public int texType() {
        return this.mTexType;
    }

    public String toString() {
        return "Config:[opengSR:" + this.openSR + " opengSharpen:" + this.openSharpen + " config:" + this.mEffectOpenMap.toString() + "]";
    }

    public EffectConfig() {
        this(-1);
    }
}
