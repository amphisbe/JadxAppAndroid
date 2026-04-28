package com.bytedance.vcloud.networkpredictor;

/* JADX INFO: loaded from: classes2.dex */
public interface ISpeedPredictorAwemeListener {
    String getCountry();

    boolean getDownFileState(String str, String str2, String str3) throws Exception;

    String getFilesCachePath();

    Object getIOExecutor();

    String getNetworkType();

    int getPhoneSignal();
}
