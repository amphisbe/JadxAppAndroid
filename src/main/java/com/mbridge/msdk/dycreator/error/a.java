package com.mbridge.msdk.dycreator.error;

import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25018b;

    public a(b bVar) {
        if (bVar != null) {
            this.f25017a = bVar.a();
            this.f25018b = bVar.b();
        }
    }

    public String toString() {
        return e.h(new StringBuilder("DyError{errorCode="), this.f25017a, '}');
    }

    public a(int i7, String str) {
        this.f25017a = i7;
        this.f25018b = str;
    }
}
