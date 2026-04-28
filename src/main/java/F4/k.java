package F4;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Parcelable {
    public static final Parcelable.Creator<k> CREATOR = new A5.f(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f2946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2949d;

    public /* synthetic */ k(Uri uri, String str, int i7, int i9) {
        this(uri, str, (i9 & 4) != 0 ? 0 : i7, "");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.areEqual(this.f2946a, kVar.f2946a) && Intrinsics.areEqual(this.f2947b, kVar.f2947b) && this.f2948c == kVar.f2948c && Intrinsics.areEqual(this.f2949d, kVar.f2949d);
    }

    public final int hashCode() {
        Uri uri = this.f2946a;
        return this.f2949d.hashCode() + com.mbridge.msdk.video.bt.component.e.a(this.f2948c, AbstractC3879d.f((uri == null ? 0 : uri.hashCode()) * 31, 31, this.f2947b), 31);
    }

    public final String toString() {
        return "LinkData(uri=" + this.f2946a + ", tag=" + this.f2947b + ", rId=" + this.f2948c + ", pageType=" + this.f2949d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.f2946a, i7);
        dest.writeString(this.f2947b);
        dest.writeInt(this.f2948c);
        dest.writeString(this.f2949d);
    }

    public k(Uri uri, String tag, int i7, String pageType) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.f2946a = uri;
        this.f2947b = tag;
        this.f2948c = i7;
        this.f2949d = pageType;
    }
}
