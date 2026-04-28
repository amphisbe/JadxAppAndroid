package com.iab.omid.library.bytedance2.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.bytedance2.weakreference.a f20915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f20917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f20918d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f20915a = new com.iab.omid.library.bytedance2.weakreference.a(view);
        this.f20916b = view.getClass().getCanonicalName();
        this.f20917c = friendlyObstructionPurpose;
        this.f20918d = str;
    }

    public String a() {
        return this.f20918d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f20917c;
    }

    public com.iab.omid.library.bytedance2.weakreference.a c() {
        return this.f20915a;
    }

    public String d() {
        return this.f20916b;
    }
}
