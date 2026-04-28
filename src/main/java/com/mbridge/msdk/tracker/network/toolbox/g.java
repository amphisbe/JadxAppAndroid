package com.mbridge.msdk.tracker.network.toolbox;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.mbridge.msdk.tracker.network.g> f28968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InputStream f28970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f28971e;

    public g(int i7, List<com.mbridge.msdk.tracker.network.g> list) {
        this(i7, list, -1, null);
    }

    public final InputStream a() {
        InputStream inputStream = this.f28970d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.f28971e != null) {
            return new ByteArrayInputStream(this.f28971e);
        }
        return null;
    }

    public final int b() {
        return this.f28969c;
    }

    public final List<com.mbridge.msdk.tracker.network.g> c() {
        return Collections.unmodifiableList(this.f28968b);
    }

    public final int d() {
        return this.f28967a;
    }

    public g(int i7, List<com.mbridge.msdk.tracker.network.g> list, int i9, InputStream inputStream) {
        this.f28967a = i7;
        this.f28968b = list;
        this.f28969c = i9;
        this.f28970d = inputStream;
        this.f28971e = null;
    }
}
