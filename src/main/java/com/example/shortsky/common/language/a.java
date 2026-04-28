package com.example.shortsky.common.language;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        long j = parcel.readLong();
        int i7 = parcel.readInt();
        LinkedHashMap linkedHashMap = new LinkedHashMap(i7);
        for (int i9 = 0; i9 != i7; i9++) {
            String string = parcel.readString();
            int i10 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                linkedHashMap2.put(parcel.readString(), parcel.readString());
            }
            linkedHashMap.put(string, linkedHashMap2);
        }
        return new b(j, linkedHashMap);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new b[i7];
    }
}
