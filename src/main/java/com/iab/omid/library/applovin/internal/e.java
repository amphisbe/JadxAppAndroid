package com.iab.omid.library.applovin.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.applovin.weakreference.a f20786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f20788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f20789d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.f20786a = new com.iab.omid.library.applovin.weakreference.a(view);
        this.f20787b = view.getClass().getCanonicalName();
        this.f20788c = friendlyObstructionPurpose;
        this.f20789d = str;
    }

    public String a() {
        return this.f20789d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f20788c;
    }

    public com.iab.omid.library.applovin.weakreference.a c() {
        return this.f20786a;
    }

    public String d() {
        return this.f20787b;
    }
}
