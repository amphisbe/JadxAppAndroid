package d1;

import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends b {
    public static final Parcelable.Creator<i> CREATOR = new C0827b(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f30986a;

    public i(Parcel parcel) {
        int i7 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i7);
        for (int i9 = 0; i9 < i7; i9++) {
            arrayList.add(new h(parcel));
        }
        this.f30986a = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        List list = this.f30986a;
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            h hVar = (h) list.get(i9);
            parcel.writeLong(hVar.f30977a);
            parcel.writeByte(hVar.f30978b ? (byte) 1 : (byte) 0);
            parcel.writeByte(hVar.f30979c ? (byte) 1 : (byte) 0);
            parcel.writeByte(hVar.f30980d ? (byte) 1 : (byte) 0);
            List list2 = hVar.f30982f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i10 = 0; i10 < size2; i10++) {
                g gVar = (g) list2.get(i10);
                parcel.writeInt(gVar.f30975a);
                parcel.writeLong(gVar.f30976b);
            }
            parcel.writeLong(hVar.f30981e);
            parcel.writeByte(hVar.f30983g ? (byte) 1 : (byte) 0);
            parcel.writeLong(hVar.f30984h);
            parcel.writeInt(hVar.f30985i);
            parcel.writeInt(hVar.j);
            parcel.writeInt(hVar.k);
        }
    }

    public i(ArrayList arrayList) {
        this.f30986a = Collections.unmodifiableList(arrayList);
    }
}
