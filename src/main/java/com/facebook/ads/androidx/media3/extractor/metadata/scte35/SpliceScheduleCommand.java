package com.facebook.ads.androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.core.C1582Hx;
import com.facebook.ads.redexgen.core.C1584Hz;
import com.facebook.ads.redexgen.core.C4J;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new C1582Hx();
    public final List<C1584Hz> A00;

    public SpliceScheduleCommand(Parcel parcel) {
        int i7 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i7);
        for (int i9 = 0; i9 < i7; i9++) {
            arrayList.add(C1584Hz.A00(parcel));
        }
        this.A00 = Collections.unmodifiableList(arrayList);
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel parcel, C1582Hx c1582Hx) {
        this(parcel);
    }

    public SpliceScheduleCommand(List<C1584Hz> list) {
        this.A00 = Collections.unmodifiableList(list);
    }

    public static SpliceScheduleCommand A00(C4J c4j) {
        int iA0I = c4j.A0I();
        ArrayList arrayList = new ArrayList(iA0I);
        for (int i7 = 0; i7 < iA0I; i7++) {
            arrayList.add(C1584Hz.A02(c4j));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int size = this.A00.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            this.A00.get(i9).A04(parcel);
        }
    }
}
