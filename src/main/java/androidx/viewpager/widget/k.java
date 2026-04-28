package androidx.viewpager.widget;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC3419b;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AbstractC3419b {
    public static final Parcelable.Creator<k> CREATOR = new I5.e(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Parcelable f10342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ClassLoader f10343c;

    public k(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        classLoader = classLoader == null ? k.class.getClassLoader() : classLoader;
        this.f10341a = parcel.readInt();
        this.f10342b = parcel.readParcelable(classLoader);
        this.f10343c = classLoader;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentPager.SavedState{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" position=");
        return AbstractC3879d.p(sb2, this.f10341a, "}");
    }

    @Override // f0.AbstractC3419b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f10341a);
        parcel.writeParcelable(this.f10342b, i7);
    }
}
