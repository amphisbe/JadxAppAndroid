package androidx.fragment.app;

import android.util.Log;
import f.C3410a;
import f.InterfaceC3411b;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Y implements InterfaceC3411b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0766i0 f9982b;

    public /* synthetic */ Y(AbstractC0766i0 abstractC0766i0, int i7) {
        this.f9981a = i7;
        this.f9982b = abstractC0766i0;
    }

    @Override // f.InterfaceC3411b
    public final void onActivityResult(Object obj) {
        switch (this.f9981a) {
            case 0:
                Map map = (Map) obj;
                String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    iArr[i7] = ((Boolean) arrayList.get(i7)).booleanValue() ? 0 : -1;
                }
                AbstractC0766i0 abstractC0766i0 = this.f9982b;
                C0758e0 c0758e0 = (C0758e0) abstractC0766i0.f10037F.pollFirst();
                if (c0758e0 == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    t0 t0Var = abstractC0766i0.f10049c;
                    String str = c0758e0.f10016a;
                    Fragment fragmentC = t0Var.c(str);
                    if (fragmentC == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    } else {
                        fragmentC.onRequestPermissionsResult(c0758e0.f10017b, strArr, iArr);
                    }
                }
                break;
            case 1:
                C3410a c3410a = (C3410a) obj;
                AbstractC0766i0 abstractC0766i02 = this.f9982b;
                C0758e0 c0758e02 = (C0758e0) abstractC0766i02.f10037F.pollLast();
                if (c0758e02 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                } else {
                    t0 t0Var2 = abstractC0766i02.f10049c;
                    String str2 = c0758e02.f10016a;
                    Fragment fragmentC2 = t0Var2.c(str2);
                    if (fragmentC2 == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                    } else {
                        fragmentC2.onActivityResult(c0758e02.f10017b, c3410a.f31676a, c3410a.f31677b);
                    }
                }
                break;
            default:
                C3410a c3410a2 = (C3410a) obj;
                AbstractC0766i0 abstractC0766i03 = this.f9982b;
                C0758e0 c0758e03 = (C0758e0) abstractC0766i03.f10037F.pollFirst();
                if (c0758e03 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    t0 t0Var3 = abstractC0766i03.f10049c;
                    String str3 = c0758e03.f10016a;
                    Fragment fragmentC3 = t0Var3.c(str3);
                    if (fragmentC3 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                    } else {
                        fragmentC3.onActivityResult(c0758e03.f10017b, c3410a2.f31676a, c3410a2.f31677b);
                    }
                }
                break;
        }
    }
}
