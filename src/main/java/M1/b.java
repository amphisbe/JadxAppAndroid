package M1;

import android.os.Parcel;
import android.util.SparseIntArray;
import r.e;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f5615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f5616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5620i;
    public int j;
    public int k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new e(), new e(), new e());
    }

    @Override // M1.a
    public final b a() {
        Parcel parcel = this.f5616e;
        int iDataPosition = parcel.dataPosition();
        int i7 = this.j;
        if (i7 == this.f5617f) {
            i7 = this.f5618g;
        }
        return new b(parcel, iDataPosition, i7, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f5619h, "  "), this.f5612a, this.f5613b, this.f5614c);
    }

    @Override // M1.a
    public final boolean e(int i7) {
        while (this.j < this.f5618g) {
            int i9 = this.k;
            if (i9 == i7) {
                return true;
            }
            if (String.valueOf(i9).compareTo(String.valueOf(i7)) > 0) {
                return false;
            }
            int i10 = this.j;
            Parcel parcel = this.f5616e;
            parcel.setDataPosition(i10);
            int i11 = parcel.readInt();
            this.k = parcel.readInt();
            this.j += i11;
        }
        return this.k == i7;
    }

    @Override // M1.a
    public final void i(int i7) {
        int i9 = this.f5620i;
        SparseIntArray sparseIntArray = this.f5615d;
        Parcel parcel = this.f5616e;
        if (i9 >= 0) {
            int i10 = sparseIntArray.get(i9);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i10);
            parcel.writeInt(iDataPosition - i10);
            parcel.setDataPosition(iDataPosition);
        }
        this.f5620i = i7;
        sparseIntArray.put(i7, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i7);
    }

    public b(Parcel parcel, int i7, int i9, String str, e eVar, e eVar2, e eVar3) {
        super(eVar, eVar2, eVar3);
        this.f5615d = new SparseIntArray();
        this.f5620i = -1;
        this.k = -1;
        this.f5616e = parcel;
        this.f5617f = i7;
        this.f5618g = i9;
        this.j = i7;
        this.f5619h = str;
    }
}
