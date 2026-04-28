package d;

import K9.C0525i;
import android.util.Log;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0764h0;
import androidx.fragment.app.H0;
import androidx.fragment.app.I0;
import androidx.fragment.app.M0;
import androidx.fragment.app.Z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class s extends Lambda implements W9.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f30924f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(z zVar, int i7) {
        super(1);
        this.f30923e = i7;
        this.f30924f = zVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        Object objPrevious;
        Object objPrevious2;
        switch (this.f30923e) {
            case 0:
                Intrinsics.checkNotNullParameter((C3281b) obj, "backEvent");
                z zVar = this.f30924f;
                C0525i c0525i = zVar.f30940b;
                ListIterator listIterator = c0525i.listIterator(c0525i.b());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        if (((Z) objPrevious).f9983a) {
                        }
                    } else {
                        objPrevious = null;
                    }
                }
                Z z3 = (Z) objPrevious;
                if (zVar.f30941c != null) {
                    zVar.a();
                }
                zVar.f30941c = z3;
                if (z3 != null) {
                    boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
                    AbstractC0766i0 abstractC0766i0 = z3.f9986d;
                    if (zIsLoggable) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + abstractC0766i0);
                    }
                    abstractC0766i0.w();
                    abstractC0766i0.x(new C0764h0(abstractC0766i0), false);
                }
                return J9.A.f4453a;
            default:
                C3281b backEvent = (C3281b) obj;
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                z zVar2 = this.f30924f;
                Z z7 = zVar2.f30941c;
                if (z7 == null) {
                    C0525i c0525i2 = zVar2.f30940b;
                    ListIterator listIterator2 = c0525i2.listIterator(c0525i2.b());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            objPrevious2 = listIterator2.previous();
                            if (((Z) objPrevious2).f9983a) {
                            }
                        } else {
                            objPrevious2 = null;
                        }
                    }
                    z7 = (Z) objPrevious2;
                }
                if (z7 != null) {
                    boolean zIsLoggable2 = Log.isLoggable("FragmentManager", 2);
                    AbstractC0766i0 abstractC0766i02 = z7.f9986d;
                    if (zIsLoggable2) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + abstractC0766i02);
                    }
                    if (abstractC0766i02.f10054h != null) {
                        for (M0 m02 : abstractC0766i02.f(new ArrayList(Collections.singletonList(abstractC0766i02.f10054h)), 0, 1)) {
                            m02.getClass();
                            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + backEvent.f30898c);
                            }
                            ArrayList arrayList = m02.f9958c;
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                K9.r.o0(((I0) it.next()).k, arrayList2);
                            }
                            List listC1 = K9.t.c1(K9.t.g1(arrayList2));
                            int size = listC1.size();
                            for (int i7 = 0; i7 < size; i7++) {
                                ((H0) listC1.get(i7)).d(backEvent, m02.f9956a);
                            }
                        }
                        Iterator it2 = abstractC0766i02.f10058n.iterator();
                        if (it2.hasNext()) {
                            throw com.mbridge.msdk.video.bt.component.e.e(it2);
                        }
                    }
                }
                return J9.A.f4453a;
        }
    }
}
