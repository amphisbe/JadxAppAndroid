package com.applovin.impl;

import android.view.View;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes.dex */
public class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f16069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FriendlyObstructionPurpose f16070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16071c;

    public u3(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f16069a = view;
        this.f16070b = friendlyObstructionPurpose;
        this.f16071c = str;
    }

    public String a() {
        return this.f16071c;
    }

    public FriendlyObstructionPurpose b() {
        return this.f16070b;
    }

    public View c() {
        return this.f16069a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u3 u3Var = (u3) obj;
        View view = this.f16069a;
        if (view == null ? u3Var.f16069a != null : !view.equals(u3Var.f16069a)) {
            return false;
        }
        if (this.f16070b != u3Var.f16070b) {
            return false;
        }
        String str = this.f16071c;
        String str2 = u3Var.f16071c;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        View view = this.f16069a;
        int iHashCode = (view != null ? view.hashCode() : 0) * 31;
        FriendlyObstructionPurpose friendlyObstructionPurpose = this.f16070b;
        int iHashCode2 = (iHashCode + (friendlyObstructionPurpose != null ? friendlyObstructionPurpose.hashCode() : 0)) * 31;
        String str = this.f16071c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }
}
