package w4;

import E4.C0404b;
import androidx.view.MediatorLiveData;
import androidx.view.MutableLiveData;
import androidx.view.ViewModelKt;
import com.example.shortsky.data.PointRaceData;
import com.example.shortsky.model.PointRuleInfoModel;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends P3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PointRaceData f38503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f38504d = new MutableLiveData("");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f38505e = new MutableLiveData("");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f38506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MediatorLiveData f38507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f38508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f38509i;
    public final MutableLiveData j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f38510l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f38511m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final MutableLiveData f38512n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f38513o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f38514p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData f38515q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData f38516r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PointRuleInfoModel f38517s;

    public l() {
        MutableLiveData mutableLiveData = new MutableLiveData("");
        this.f38506f = mutableLiveData;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(mutableLiveData, new A4.d(new A4.a(mediatorLiveData, 27), 0));
        this.f38507g = mediatorLiveData;
        this.j = new MutableLiveData("00:00:00");
        this.f38510l = new MutableLiveData("00:00:00");
        this.f38511m = new MutableLiveData("");
        this.f38512n = new MutableLiveData(Boolean.FALSE);
        this.f38513o = "0";
        K9.w wVar = K9.w.f4882a;
        this.f38515q = new MutableLiveData(wVar);
        this.f38516r = new MutableLiveData(wVar);
        this.f38517s = new PointRuleInfoModel(null, null, null, null, 15, null);
        AbstractC4133C.w(ViewModelKt.getViewModelScope(this), null, null, new i(this, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(com.example.shortsky.modules.point.PointRaceActivity r19, boolean r20, P9.c r21) {
        /*
            Method dump skipped, instruction units count: 621
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w4.l.d(com.example.shortsky.modules.point.PointRaceActivity, boolean, P9.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [android.text.Spannable, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, mb.j] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(com.example.shortsky.modules.point.PointRaceActivity r14, P9.c r15) {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w4.l.e(com.example.shortsky.modules.point.PointRaceActivity, P9.c):java.lang.Object");
    }

    public final boolean f() {
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        long j = this.f38509i - jCurrentTimeMillis;
        long j9 = this.k - jCurrentTimeMillis;
        this.j.setValue(C0404b.p(Math.max(j, 0L), false));
        MutableLiveData mutableLiveData = this.f38510l;
        long jMax = Math.max(j9, 0L);
        long j10 = 86400;
        long j11 = jMax / j10;
        long j12 = jMax % j10;
        long j13 = 60;
        String str = String.format("%dd:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j11), Long.valueOf(j12 / j13), Long.valueOf(j12 % j13)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        mutableLiveData.setValue(str);
        return j < 0 || j9 < 0;
    }
}
