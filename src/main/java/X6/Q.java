package X6;

import a5.AbstractC0702b;
import android.os.Message;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class Q implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return AbstractC0702b.i(Long.valueOf(((Message) obj).getWhen()), Long.valueOf(((Message) obj2).getWhen()));
    }
}
