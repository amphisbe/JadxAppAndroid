package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class fp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public String f22103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public String f22104b = "";

    public fp(@NonNull String str) {
        this.f22103a = str;
    }

    @NonNull
    public String a() {
        return TextUtils.isEmpty(this.f22104b) ? this.f22103a : this.f22104b;
    }

    public synchronized void a(@NonNull Map<String, String> map) {
        try {
            String strA = a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    String str = "#(" + entry.getKey() + ")";
                    if (strA.contains(str)) {
                        strA = strA.replace(str, entry.getValue());
                    }
                }
            }
            if (strA != null) {
                this.f22104b = strA;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
