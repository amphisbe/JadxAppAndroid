package androidx.core.app;

import M1.a;
import M1.b;
import M1.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarH = remoteActionCompat.f9677a;
        if (aVar.e(1)) {
            cVarH = aVar.h();
        }
        remoteActionCompat.f9677a = (IconCompat) cVarH;
        CharSequence charSequence = remoteActionCompat.f9678b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f5616e);
        }
        remoteActionCompat.f9678b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f9679c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f5616e);
        }
        remoteActionCompat.f9679c = charSequence2;
        remoteActionCompat.f9680d = (PendingIntent) aVar.g(remoteActionCompat.f9680d, 4);
        boolean z3 = remoteActionCompat.f9681e;
        if (aVar.e(5)) {
            z3 = ((b) aVar).f5616e.readInt() != 0;
        }
        remoteActionCompat.f9681e = z3;
        boolean z7 = remoteActionCompat.f9682f;
        if (aVar.e(6)) {
            z7 = ((b) aVar).f5616e.readInt() != 0;
        }
        remoteActionCompat.f9682f = z7;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f9677a;
        aVar.i(1);
        aVar.k(iconCompat);
        CharSequence charSequence = remoteActionCompat.f9678b;
        aVar.i(2);
        Parcel parcel = ((b) aVar).f5616e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f9679c;
        aVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f9680d;
        aVar.i(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z3 = remoteActionCompat.f9681e;
        aVar.i(5);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z7 = remoteActionCompat.f9682f;
        aVar.i(6);
        parcel.writeInt(z7 ? 1 : 0);
    }
}
