package n2;

import android.os.Parcel;
import android.os.Parcelable;
import d1.j;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {

    @Deprecated
    public static final Parcelable.Creator<b> CREATOR = new j(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f34878b;

    public b(String str, Map map) {
        this.f34877a = str;
        this.f34878b = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f34877a, bVar.f34877a) && Intrinsics.areEqual(this.f34878b, bVar.f34878b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f34878b.hashCode() + (this.f34877a.hashCode() * 31);
    }

    public final String toString() {
        return "Key(key=" + this.f34877a + ", extras=" + this.f34878b + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f34877a);
        Map map = this.f34878b;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }
}
