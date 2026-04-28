package B;

import android.app.RemoteInput;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {
    public static int a(Object obj) {
        return ((RemoteInput) obj).getEditChoicesBeforeSending();
    }

    public static RemoteInput.Builder b(RemoteInput.Builder builder, int i7) {
        return builder.setEditChoicesBeforeSending(i7);
    }
}
