package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ys {
    public abstract int a();

    public String a(@Nullable Throwable th) {
        if (th == null || TextUtils.isEmpty(th.toString())) {
            return b() + " error";
        }
        return b() + " " + th.toString();
    }

    public abstract void a(Context context);

    public abstract String b();
}
