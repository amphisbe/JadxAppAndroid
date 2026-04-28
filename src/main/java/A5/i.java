package A5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends RecyclerView.LayoutParams implements b {
    public static final Parcelable.Creator<i> CREATOR = new f(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f221i;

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
        return this.f218f;
    }

    @Override // A5.b
    public final int R() {
        return this.f220h;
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
        return 1;
    }

    @Override // A5.b
    public final int getWidth() {
        return ((ViewGroup.MarginLayoutParams) this).width;
    }

    @Override // A5.b
    public final int k() {
        return this.f215c;
    }

    @Override // A5.b
    public final float l() {
        return this.f214b;
    }

    @Override // A5.b
    public final int n() {
        return this.f217e;
    }

    @Override // A5.b
    public final int o() {
        return ((ViewGroup.MarginLayoutParams) this).topMargin;
    }

    @Override // A5.b
    public final void p(int i7) {
        this.f218f = i7;
    }

    @Override // A5.b
    public final float q() {
        return this.f213a;
    }

    @Override // A5.b
    public final float s() {
        return this.f216d;
    }

    @Override // A5.b
    public final void setMinWidth(int i7) {
        this.f217e = i7;
    }

    @Override // A5.b
    public final boolean u() {
        return this.f221i;
    }

    @Override // A5.b
    public final int w() {
        return this.f219g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeFloat(this.f213a);
        parcel.writeFloat(this.f214b);
        parcel.writeInt(this.f215c);
        parcel.writeFloat(this.f216d);
        parcel.writeInt(this.f217e);
        parcel.writeInt(this.f218f);
        parcel.writeInt(this.f219g);
        parcel.writeInt(this.f220h);
        parcel.writeByte(this.f221i ? (byte) 1 : (byte) 0);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }
}
