package b1;

import y0.E;

/* JADX INFO: loaded from: classes.dex */
public abstract class k implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10473a;

    public k(String str) {
        this.f10473a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f10473a;
    }
}
