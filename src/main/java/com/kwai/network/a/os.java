package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwai.network.sdk.api.SdkConfig;
import g8.EnumC3521a;

/* JADX INFO: loaded from: classes3.dex */
public class os implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f22963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SdkConfig f22964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC3521a f22965c = EnumC3521a.f32383a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22966d = true;

    public os(@NonNull Context context, @NonNull SdkConfig sdkConfig) {
        this.f22964b = sdkConfig;
        this.f22963a = context;
    }
}
