package com.kwai.network.a;

import android.graphics.Bitmap;
import com.kwai.network.a.z;

/* JADX INFO: loaded from: classes3.dex */
public class vp implements z {

    public static class a implements z.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f23538c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f23539d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Bitmap.Config f23540e;

        public final String a(Object obj) {
            if (obj instanceof String) {
                return (String) obj;
            }
            throw new IllegalArgumentException("unsupport object except String!");
        }
    }

    @Override // com.kwai.network.a.z
    public z.a get() {
        return new a();
    }
}
