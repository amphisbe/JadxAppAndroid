package com.facebook.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f19750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f19751c;

    public String toString() {
        switch (this.f19749a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("RomInfo{name=");
                sb2.append(this.f19750b);
                sb2.append(", version=");
                return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f19751c, "}");
            case 2:
                StringBuilder sb3 = new StringBuilder("RomInfo{name=");
                sb3.append(this.f19750b);
                sb3.append(", version=");
                return com.mbridge.msdk.video.bt.component.e.i(sb3, this.f19751c, "}");
            default:
                return super.toString();
        }
    }

    public w(String str, String str2) {
        this.f19749a = 0;
        this.f19750b = str;
        this.f19751c = str2;
    }
}
