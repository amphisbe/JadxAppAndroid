package com.bytedance.vcloud.networkpredictor;

/* JADX INFO: loaded from: classes2.dex */
public interface ISpeedPredictorMLConfig {
    boolean enable();

    String getModelDirName();

    String getModelType();

    String modelUrl();
}
