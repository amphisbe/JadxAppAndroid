package l3;

import com.mbridge.msdk.video.bt.component.e;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: renamed from: l3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3841a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34123d;

    public C3841a(String title, String message, String str, String str2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        this.f34120a = title;
        this.f34121b = message;
        this.f34122c = str;
        this.f34123d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3841a)) {
            return false;
        }
        C3841a c3841a = (C3841a) obj;
        return Intrinsics.areEqual(this.f34120a, c3841a.f34120a) && Intrinsics.areEqual(this.f34121b, c3841a.f34121b) && Intrinsics.areEqual(this.f34122c, c3841a.f34122c) && Intrinsics.areEqual(this.f34123d, c3841a.f34123d);
    }

    public final int hashCode() {
        int iF = AbstractC3879d.f(this.f34120a.hashCode() * 31, 31, this.f34121b);
        String str = this.f34122c;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f34123d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DialogData(title=");
        sb2.append(this.f34120a);
        sb2.append(", message=");
        sb2.append(this.f34121b);
        sb2.append(", positiveButtonText=");
        sb2.append(this.f34122c);
        sb2.append(", negativeButtonText=");
        return e.i(sb2, this.f34123d, ")");
    }
}
