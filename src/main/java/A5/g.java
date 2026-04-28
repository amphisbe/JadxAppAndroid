package A5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends ViewGroup.MarginLayoutParams implements b {
    public static final Parcelable.Creator<g> CREATOR = new f(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f204i;
    public boolean j;

    @Override // A5.b
    public final int G() {
        return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
    }

    @Override // A5.b
    public final int I() {
        return ((ViewGroup.MarginLayoutParams) this).leftMargin;
    }

    @Override // A5.b
    public final int P() {
        return ((ViewGroup.MarginLayoutParams) this).rightMargin;
    }

    @Override // A5.b
    public final int Q() {
        return this.f202g;
    }

    @Override // A5.b
    public final int R() {
        return this.f204i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // A5.b
    public final int getHeight() {
        return ((ViewGroup.MarginLayoutParams) this).height;
    }

    @Override // A5.b
    public final int getOrder() {
        return this.f196a;
    }

    @Override // A5.b
    public final int getWidth() {
        return ((ViewGroup.MarginLayoutParams) this).width;
    }

    @Override // A5.b
    public final int k() {
        return this.f199d;
    }

    @Override // A5.b
    public final float l() {
        return this.f198c;
    }

    @Override // A5.b
    public final int n() {
        return this.f201f;
    }

    @Override // A5.b
    public final int o() {
        return ((ViewGroup.MarginLayoutParams) this).topMargin;
    }

    @Override // A5.b
    public final void p(int i7) {
        this.f202g = i7;
    }

    @Override // A5.b
    public final float q() {
        return this.f197b;
    }

    @Override // A5.b
    public final float s() {
        return this.f200e;
    }

    @Override // A5.b
    public final void setMinWidth(int i7) {
        this.f201f = i7;
    }

    @Override // A5.b
    public final boolean u() {
        return this.j;
    }

    @Override // A5.b
    public final int w() {
        return this.f203h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f196a);
        parcel.writeFloat(this.f197b);
        parcel.writeFloat(this.f198c);
        parcel.writeInt(this.f199d);
        parcel.writeFloat(this.f200e);
        parcel.writeInt(this.f201f);
        parcel.writeInt(this.f202g);
        parcel.writeInt(this.f203h);
        parcel.writeInt(this.f204i);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }
}
