package com.ss.ttvideoengine;

/* JADX INFO: loaded from: classes4.dex */
public class EngineGlobalConfig {
    private static final String TAG = "EngineGlobalConfig";
    private int dnsCustomType;
    private boolean onlyUseMediaLoader = true;
    private int renderType = -1;
    private int outputLogLevel = 0;
    private int outputLogLevelPercise = -1;
    private long mALogWriteAddr = 0;
    private int mEnableCPPh265CodecOpt = -1;
    private int mEnableBmf = 0;
    private int mEnableUseRealBitrate = 0;
    private int mLazyLoadVideodec = 0;
    private int mEnablePcdnAuto = 0;
    private long mEngineOptimizeFlag = 3;
    private int mEnableSelectStringMapMethod = 0;
    private int mEnableSelectUseObject = 0;
    public int dataLoaderHelperLockType = 0;
    public int enableMdlLockOptimizeV2 = 0;

    public static final class InstanceHolder {
        private static final EngineGlobalConfig sInstance = new EngineGlobalConfig();

        private InstanceHolder() {
        }
    }

    public static EngineGlobalConfig getInstance() {
        return InstanceHolder.sInstance;
    }

    public long getALogWriteAddr() {
        return this.mALogWriteAddr;
    }

    public int getDnsCustomType() {
        return this.dnsCustomType;
    }

    public int getEnableBmf() {
        return this.mEnableBmf;
    }

    public int getEnableCPPh265CodecOpt() {
        return this.mEnableCPPh265CodecOpt;
    }

    public int getEnableSelectStringMapMethod() {
        return this.mEnableSelectStringMapMethod;
    }

    public int getEnableSelectUseObject() {
        return this.mEnableSelectUseObject;
    }

    public int getEnableUseRealBitrate() {
        return this.mEnableUseRealBitrate;
    }

    public long getEngineOptimizeFlag() {
        return this.mEngineOptimizeFlag;
    }

    public int getLazyLoadVideodec() {
        return this.mLazyLoadVideodec;
    }

    public int getOutputLogLevel() {
        return this.outputLogLevel;
    }

    public int getOutputLogLevelPercise() {
        return this.outputLogLevelPercise;
    }

    public int getPcdnAuto() {
        return this.mEnablePcdnAuto;
    }

    public int getRenderType() {
        return this.renderType;
    }

    public boolean isOnlyUseMediaLoader() {
        return this.onlyUseMediaLoader;
    }

    public void onlyUseMediaLoader(boolean z3) {
        this.onlyUseMediaLoader = z3;
    }

    public void setALogWriteAddr(long j) {
        this.mALogWriteAddr = j;
    }

    public void setDnsCustomType(int i7) {
        this.dnsCustomType = i7;
    }

    public void setEnableBmf(int i7) {
        this.mEnableBmf = i7;
    }

    public void setEnableCPPh265CodecOpt(int i7) {
        this.mEnableCPPh265CodecOpt = i7;
    }

    public void setEnablePcdnAuto(int i7) {
        this.mEnablePcdnAuto = i7;
    }

    public void setEnableSelectStringMapMethod(int i7) {
        this.mEnableSelectStringMapMethod = i7;
    }

    public void setEnableSelectUseObject(int i7) {
        this.mEnableSelectUseObject = i7;
    }

    public void setEnableUseRealBitrate(int i7) {
        this.mEnableUseRealBitrate = i7;
    }

    public void setEngineOptimizeFlag(long j) {
        this.mEngineOptimizeFlag = j;
    }

    public void setLazyLoadVideodec(int i7) {
        this.mLazyLoadVideodec = i7;
    }

    public void setOutputLogLevel(int i7) {
        this.outputLogLevel = i7;
    }

    public void setOutputLogLevelPercise(int i7) {
        this.outputLogLevelPercise = i7;
    }

    public void setRenderType(int i7) {
        this.renderType = i7;
    }
}
