package com.mbridge.msdk.tracker.network;

/* JADX INFO: loaded from: classes3.dex */
public class e implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f28859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f28861d;

    public e() {
        this(2500, 1);
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public long a() {
        return this.f28859b;
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public int b() {
        return this.f28858a;
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public int c() {
        return this.f28860c;
    }

    public e(int i7, int i9) {
        this(i7, 60000L, i9);
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public boolean a(b0 b0Var) {
        int i7 = this.f28860c + 1;
        this.f28860c = i7;
        return i7 <= this.f28861d;
    }

    public e(int i7, long j, int i9) {
        this.f28859b = j;
        this.f28858a = i7;
        this.f28861d = i9;
    }
}
