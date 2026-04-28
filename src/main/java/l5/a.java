package L5;

import A5.f;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.NonNull;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends View.BaseSavedState {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new f(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5317a;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MaterialCheckBox.SavedState{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" CheckedState=");
        int i7 = this.f5317a;
        return e.i(sb2, i7 != 1 ? i7 != 2 ? "unchecked" : "indeterminate" : "checked", "}");
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeValue(Integer.valueOf(this.f5317a));
    }
}
