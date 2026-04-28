package E4;

import c4.C1040E;
import com.example.shortsky.data.JinbiInfoData;
import d.AbstractActivityC3295p;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E4.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0422u implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC3295p f2321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JinbiInfoData f2322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W9.a f2324e;

    public /* synthetic */ C0422u(AbstractActivityC3295p abstractActivityC3295p, JinbiInfoData jinbiInfoData, String str, W9.a aVar, int i7) {
        this.f2320a = i7;
        this.f2321b = abstractActivityC3295p;
        this.f2322c = jinbiInfoData;
        this.f2323d = str;
        this.f2324e = aVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        C1040E view = (C1040E) obj;
        switch (this.f2320a) {
            case 0:
                AbstractActivityC3295p activity = this.f2321b;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                JinbiInfoData jinbiXinxi = this.f2322c;
                Intrinsics.checkNotNullParameter(jinbiXinxi, "$jinbiXinxi");
                Intrinsics.checkNotNullParameter(view, "view");
                C0404b.i(activity, view, jinbiXinxi, this.f2323d, this.f2324e);
                break;
            case 1:
                AbstractActivityC3295p activity2 = this.f2321b;
                Intrinsics.checkNotNullParameter(activity2, "$activity");
                JinbiInfoData jinbiXinxi2 = this.f2322c;
                Intrinsics.checkNotNullParameter(jinbiXinxi2, "$jinbiXinxi");
                Intrinsics.checkNotNullParameter(view, "view");
                C0404b.i(activity2, view, jinbiXinxi2, this.f2323d, this.f2324e);
                break;
            case 2:
                AbstractActivityC3295p activity3 = this.f2321b;
                Intrinsics.checkNotNullParameter(activity3, "$activity");
                JinbiInfoData jinbiXinxi3 = this.f2322c;
                Intrinsics.checkNotNullParameter(jinbiXinxi3, "$jinbiXinxi");
                Intrinsics.checkNotNullParameter(view, "view");
                C0404b.i(activity3, view, jinbiXinxi3, this.f2323d, this.f2324e);
                break;
            default:
                AbstractActivityC3295p activity4 = this.f2321b;
                Intrinsics.checkNotNullParameter(activity4, "$activity");
                JinbiInfoData jinbiXinxi4 = this.f2322c;
                Intrinsics.checkNotNullParameter(jinbiXinxi4, "$jinbiXinxi");
                Intrinsics.checkNotNullParameter(view, "view");
                C0404b.i(activity4, view, jinbiXinxi4, this.f2323d, this.f2324e);
                break;
        }
        return J9.A.f4453a;
    }
}
