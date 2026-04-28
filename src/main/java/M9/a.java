package M9;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5816b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f5817c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5818a;

    public /* synthetic */ a(int i7) {
        this.f5818a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f5818a) {
            case 0:
                Comparable a3 = (Comparable) obj;
                Comparable b8 = (Comparable) obj2;
                Intrinsics.checkNotNullParameter(a3, "a");
                Intrinsics.checkNotNullParameter(b8, "b");
                return a3.compareTo(b8);
            default:
                Comparable a7 = (Comparable) obj;
                Comparable b10 = (Comparable) obj2;
                Intrinsics.checkNotNullParameter(a7, "a");
                Intrinsics.checkNotNullParameter(b10, "b");
                return b10.compareTo(a7);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f5818a) {
            case 0:
                return f5817c;
            default:
                return f5816b;
        }
    }
}
