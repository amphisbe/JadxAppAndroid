package n5;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f34920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ J[] f34921b;

    static {
        J j = new J("DEFAULT", 0);
        f34920a = j;
        J j9 = new J("UNMETERED_ONLY", 1);
        J j10 = new J("UNMETERED_OR_DAILY", 2);
        J j11 = new J("FAST_IF_RADIO_AWAKE", 3);
        J j12 = new J("NEVER", 4);
        J j13 = new J("UNRECOGNIZED", 5);
        f34921b = new J[]{j, j9, j10, j11, j12, j13};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, j);
        sparseArray.put(1, j9);
        sparseArray.put(2, j10);
        sparseArray.put(3, j11);
        sparseArray.put(4, j12);
        sparseArray.put(-1, j13);
    }

    public static J valueOf(String str) {
        return (J) Enum.valueOf(J.class, str);
    }

    public static J[] values() {
        return (J[]) f34921b.clone();
    }
}
