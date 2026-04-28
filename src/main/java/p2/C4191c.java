package p2;

import androidx.view.Lifecycle;
import kotlin.jvm.internal.Intrinsics;
import t2.InterfaceC4437d;

/* JADX INFO: renamed from: p2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4191c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f35840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC4437d f35841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f35842c;

    public C4191c(Lifecycle lifecycle, InterfaceC4437d interfaceC4437d, Boolean bool) {
        this.f35840a = lifecycle;
        this.f35841b = interfaceC4437d;
        this.f35842c = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4191c) {
            C4191c c4191c = (C4191c) obj;
            if (Intrinsics.areEqual(this.f35840a, c4191c.f35840a) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f35841b, c4191c.f35841b) && Intrinsics.areEqual(this.f35842c, c4191c.f35842c) && Intrinsics.areEqual((Object) null, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Lifecycle lifecycle = this.f35840a;
        int iHashCode = (lifecycle != null ? lifecycle.hashCode() : 0) * 1742810335;
        InterfaceC4437d interfaceC4437d = this.f35841b;
        int iHashCode2 = (iHashCode + (interfaceC4437d != null ? interfaceC4437d.hashCode() : 0)) * 29791;
        Boolean bool = this.f35842c;
        return (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 923521;
    }
}
