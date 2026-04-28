package com.mbridge.msdk.foundation.controller;

import android.annotation.SuppressLint;
import com.mbridge.msdk.foundation.controller.a;

/* JADX INFO: loaded from: classes3.dex */
public class c extends a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile c f25167s;

    private c() {
    }

    public static c m() {
        if (f25167s == null) {
            synchronized (c.class) {
                try {
                    if (f25167s == null) {
                        f25167s = new c();
                    }
                } finally {
                }
            }
        }
        return f25167s;
    }

    @Override // com.mbridge.msdk.foundation.controller.a
    public void a(a.e eVar) {
    }
}
