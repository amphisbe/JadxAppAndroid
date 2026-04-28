package com.kwai.network.a;

import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes3.dex */
public class ib {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22344b;

    public ib(int i7, int i9) {
        this.f22343a = i7;
        this.f22344b = i9;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(9);
        sb2.append(this.f22343a);
        sb2.append(TextureRenderKeys.KEY_IS_X);
        sb2.append(this.f22344b);
        return sb2.toString();
    }

    public ib(int i7, int i9, int i10) {
        if (i10 % 180 == 0) {
            this.f22343a = i7;
            this.f22344b = i9;
        } else {
            this.f22343a = i9;
            this.f22344b = i7;
        }
    }
}
