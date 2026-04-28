package com.example.shortsky.common.language;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f19208b;

    public b(long j, LinkedHashMap lanMap) {
        Intrinsics.checkNotNullParameter(lanMap, "lanMap");
        this.f19207a = j;
        this.f19208b = lanMap;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f19207a == bVar.f19207a && Intrinsics.areEqual(this.f19208b, bVar.f19208b);
    }

    public final int hashCode() {
        return this.f19208b.hashCode() + (Long.hashCode(this.f19207a) * 31);
    }

    public final String toString() {
        return "LanModel(time=" + this.f19207a + ", lanMap=" + this.f19208b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.f19207a);
        LinkedHashMap linkedHashMap = this.f19208b;
        dest.writeInt(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            dest.writeString((String) entry.getKey());
            Map map = (Map) entry.getValue();
            dest.writeInt(map.size());
            for (Map.Entry entry2 : map.entrySet()) {
                dest.writeString((String) entry2.getKey());
                dest.writeString((String) entry2.getValue());
            }
        }
    }
}
