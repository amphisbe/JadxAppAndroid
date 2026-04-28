package com.kwai.network.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class he {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f22270e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public jc f22273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, qc> f22274d;

    public he(Drawable.Callback callback, String str, jc jcVar, Map<String, qc> map) {
        this.f22272b = str;
        if (!TextUtils.isEmpty(str)) {
            if (this.f22272b.charAt(r4.length() - 1) != '/') {
                this.f22272b = N.n(new StringBuilder(), this.f22272b, '/');
            }
        }
        if (callback instanceof View) {
            this.f22271a = ((View) callback).getContext();
            this.f22274d = map;
            a(jcVar);
        } else {
            Log.w("LOTTIE", "LottieDrawable must be inside of a view for images to work.");
            this.f22274d = new HashMap();
            this.f22271a = null;
        }
    }

    public void a(@Nullable jc jcVar) {
        this.f22273c = jcVar;
    }

    public final Bitmap a(String str, @Nullable Bitmap bitmap) {
        synchronized (f22270e) {
            this.f22274d.get(str).f23099c = bitmap;
        }
        return bitmap;
    }

    public void a() {
        synchronized (f22270e) {
            try {
                Iterator<Map.Entry<String, qc>> it = this.f22274d.entrySet().iterator();
                while (it.hasNext()) {
                    qc value = it.next().getValue();
                    Bitmap bitmap = value.f23099c;
                    if (bitmap != null) {
                        bitmap.recycle();
                        value.f23099c = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
