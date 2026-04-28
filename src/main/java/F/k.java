package f;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable {
    public static final Parcelable.Creator<k> CREATOR = new d1.j(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentSender f31698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f31699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31701d;

    public k(IntentSender intentSender, Intent intent, int i7, int i9) {
        Intrinsics.checkNotNullParameter(intentSender, "intentSender");
        this.f31698a = intentSender;
        this.f31699b = intent;
        this.f31700c = i7;
        this.f31701d = i9;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.f31698a, i7);
        dest.writeParcelable(this.f31699b, i7);
        dest.writeInt(this.f31700c);
        dest.writeInt(this.f31701d);
    }
}
