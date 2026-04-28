package com.mbridge.msdk.click.entity;

import androidx.annotation.NonNull;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f24462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f24463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f24464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f24465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f24468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f24469h;

    public String a() {
        return "statusCode=" + this.f24467f + ", location=" + this.f24462a + ", contentType=" + this.f24463b + ", contentLength=" + this.f24466e + ", contentEncoding=" + this.f24464c + ", referer=" + this.f24465d;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ClickResponseHeader{location='");
        sb2.append(this.f24462a);
        sb2.append("', contentType='");
        sb2.append(this.f24463b);
        sb2.append("', contentEncoding='");
        sb2.append(this.f24464c);
        sb2.append("', referer='");
        sb2.append(this.f24465d);
        sb2.append("', contentLength=");
        sb2.append(this.f24466e);
        sb2.append(", statusCode=");
        sb2.append(this.f24467f);
        sb2.append(", url='");
        sb2.append(this.f24468g);
        sb2.append("', exception='");
        return e.i(sb2, this.f24469h, "'}");
    }
}
