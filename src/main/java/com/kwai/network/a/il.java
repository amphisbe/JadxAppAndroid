package com.kwai.network.a;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.kwai.network.a.vi;

/* JADX INFO: loaded from: classes3.dex */
public final class il implements vi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nj f22367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mj f22368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f22369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Rect f22370d;

    public il(nj njVar, mj mjVar, float f5, Rect rect) {
        this.f22367a = njVar;
        this.f22368b = mjVar;
        this.f22369c = f5;
        this.f22370d = rect;
    }

    @Override // com.kwai.network.a.vi.a
    @NonNull
    public nj a() {
        return u8.a(this.f22367a, this.f22368b);
    }

    @Override // com.kwai.network.a.vi.a
    public float b() {
        return this.f22369c;
    }

    @Override // com.kwai.network.a.vi.a
    @NonNull
    public Rect c() {
        return u8.a(this.f22370d, this.f22368b);
    }
}
