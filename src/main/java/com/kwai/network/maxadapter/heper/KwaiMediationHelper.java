package com.kwai.network.maxadapter.heper;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class KwaiMediationHelper {
    @Nullable
    public static <T> T optBundleValue(@Nullable Bundle bundle, @Nullable String str, @Nullable T t10) {
        if (!TextUtils.isEmpty(str) && bundle != null && bundle.containsKey(str)) {
            try {
                return (T) bundle.get(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return t10;
    }
}
