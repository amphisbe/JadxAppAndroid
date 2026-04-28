package com.facebook.login;

import com.facebook.C1135a;
import com.facebook.C2992h;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1135a f19791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2992h f19792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f19793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f19794d;

    public C(C1135a accessToken, C2992h c2992h, Set recentlyGrantedPermissions, Set recentlyDeniedPermissions) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(recentlyGrantedPermissions, "recentlyGrantedPermissions");
        Intrinsics.checkNotNullParameter(recentlyDeniedPermissions, "recentlyDeniedPermissions");
        this.f19791a = accessToken;
        this.f19792b = c2992h;
        this.f19793c = recentlyGrantedPermissions;
        this.f19794d = recentlyDeniedPermissions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c5 = (C) obj;
        return Intrinsics.areEqual(this.f19791a, c5.f19791a) && Intrinsics.areEqual(this.f19792b, c5.f19792b) && Intrinsics.areEqual(this.f19793c, c5.f19793c) && Intrinsics.areEqual(this.f19794d, c5.f19794d);
    }

    public final int hashCode() {
        int iHashCode = this.f19791a.hashCode() * 31;
        C2992h c2992h = this.f19792b;
        return this.f19794d.hashCode() + ((this.f19793c.hashCode() + ((iHashCode + (c2992h == null ? 0 : c2992h.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "LoginResult(accessToken=" + this.f19791a + ", authenticationToken=" + this.f19792b + ", recentlyGrantedPermissions=" + this.f19793c + ", recentlyDeniedPermissions=" + this.f19794d + ')';
    }
}
