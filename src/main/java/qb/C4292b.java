package qb;

import com.example.shortsky.model.VideoModel;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import tb.AbstractC4469g;
import v4.C4520D;

/* JADX INFO: renamed from: qb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4292b implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36462c;

    public /* synthetic */ C4292b(int i7, Object obj, Object obj2) {
        this.f36460a = i7;
        this.f36461b = obj;
        this.f36462c = obj2;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f36460a) {
            case 0:
                AbstractC4469g.a((W9.l) this.f36461b, this.f36462c, (N9.i) obj3);
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                Boolean bool = (Boolean) obj3;
                bool.getClass();
                r3.d this_setup = (r3.d) this.f36461b;
                Intrinsics.checkNotNullParameter(this_setup, "$this_setup");
                v4.x this$0 = (v4.x) this.f36462c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                VideoModel videoModel = null;
                if (this_setup.l(iIntValue)) {
                    Object obj4 = this_setup.f36904y.get(iIntValue);
                    videoModel = (VideoModel) (obj4 instanceof VideoModel ? obj4 : null);
                } else if (this_setup.k(iIntValue)) {
                    Object obj5 = this_setup.f36905z.get((iIntValue - this_setup.f36904y.size()) - this_setup.h());
                    videoModel = (VideoModel) (obj5 instanceof VideoModel ? obj5 : null);
                } else {
                    ArrayList arrayList = this_setup.f36885A;
                    if (arrayList != null) {
                        Object objF0 = K9.t.F0(iIntValue - this_setup.f36904y.size(), arrayList);
                        videoModel = (VideoModel) (objF0 instanceof VideoModel ? objF0 : null);
                    }
                }
                if (videoModel != null) {
                    videoModel.setChecked(zBooleanValue);
                    videoModel.notifyChange();
                    ((v4.p) this$0.f38177G.getValue()).f38160e.setValue(bool);
                    ((v4.p) this$0.f38177G.getValue()).f38161f.setValue(Integer.valueOf(this_setup.f36888D.size()));
                }
                break;
            case 2:
                int iIntValue2 = ((Integer) obj).intValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                Boolean bool2 = (Boolean) obj3;
                bool2.getClass();
                r3.d this_setup2 = (r3.d) this.f36461b;
                Intrinsics.checkNotNullParameter(this_setup2, "$this_setup");
                C4520D this$02 = (C4520D) this.f36462c;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                VideoModel videoModel2 = (VideoModel) this_setup2.g(iIntValue2);
                videoModel2.setChecked(zBooleanValue2);
                videoModel2.notifyChange();
                ((v4.p) this$02.f38127G.getValue()).f38160e.setValue(bool2);
                ((v4.p) this$02.f38127G.getValue()).f38161f.setValue(Integer.valueOf(this_setup2.f36888D.size()));
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = xb.c.f38886h;
                ((xb.b) this.f36462c).getClass();
                xb.c cVar = (xb.c) this.f36461b;
                atomicReferenceFieldUpdater.set(cVar, null);
                cVar.e(null);
                break;
        }
        return J9.A.f4453a;
    }
}
