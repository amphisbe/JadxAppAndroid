package u1;

import android.util.SparseBooleanArray;
import java.util.ArrayList;

/* JADX INFO: renamed from: u1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4487f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4484c f37740e = new C4484c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f37741a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4486e f37744d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f37743c = new SparseBooleanArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r.e f37742b = new r.e();

    public C4487f(ArrayList arrayList, ArrayList arrayList2) {
        this.f37741a = arrayList;
        int size = arrayList.size();
        int i7 = Integer.MIN_VALUE;
        C4486e c4486e = null;
        for (int i9 = 0; i9 < size; i9++) {
            C4486e c4486e2 = (C4486e) arrayList.get(i9);
            int i10 = c4486e2.f37735e;
            if (i10 > i7) {
                c4486e = c4486e2;
                i7 = i10;
            }
        }
        this.f37744d = c4486e;
    }
}
