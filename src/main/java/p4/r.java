package p4;

import E4.C0404b;
import E4.b0;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.N;
import androidx.view.MutableLiveData;
import b4.F1;
import com.example.shortsky.data.TodaySignNotifyData;
import com.example.shortsky.modules.search.SearchActivity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import n7.C4040b;
import v4.InterfaceC4521a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f36008b;

    public /* synthetic */ r(v vVar, int i7) {
        this.f36007a = i7;
        this.f36008b = vVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W9.l
    public final Object invoke(Object obj) {
        Intent intent;
        J9.A a3 = J9.A.f4453a;
        v this$0 = this.f36008b;
        switch (this.f36007a) {
            case 0:
                Boolean bool = (Boolean) obj;
                C4040b c4040b = v.f36013K;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                ((F1) this$0.m()).f10685C.setUserInputEnabled(!bool.booleanValue());
                LiveEventBus.get("show_hide_bottom_tab").post(Boolean.valueOf(!bool.booleanValue()));
                break;
            case 1:
                View it = (View) obj;
                C4040b c4040b2 = v.f36013K;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                LinearLayout rightLayout = ((F1) this$0.m()).f10694y;
                Intrinsics.checkNotNullExpressionValue(rightLayout, "rightLayout");
                rightLayout.setVisibility(0);
                MutableLiveData mutableLiveData = this$0.o().f38158c;
                Boolean bool2 = Boolean.FALSE;
                mutableLiveData.setValue(bool2);
                this$0.o().f38160e.setValue(bool2);
                InterfaceC4521a interfaceC4521aT = this$0.t();
                if (interfaceC4521aT != null) {
                    interfaceC4521aT.k(false);
                }
                break;
            case 2:
                View it2 = (View) obj;
                C4040b c4040b3 = v.f36013K;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                InterfaceC4521a interfaceC4521aT2 = this$0.t();
                if (interfaceC4521aT2 != null) {
                    interfaceC4521aT2.i();
                }
                break;
            case 3:
                View it3 = (View) obj;
                C4040b c4040b4 = v.f36013K;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it3, "it");
                MutableLiveData mutableLiveData2 = this$0.o().f38160e;
                Intrinsics.checkNotNull(this$0.o().f38160e.getValue());
                mutableLiveData2.setValue(Boolean.valueOf(!((Boolean) r0).booleanValue()));
                InterfaceC4521a interfaceC4521aT3 = this$0.t();
                if (interfaceC4521aT3 != null) {
                    interfaceC4521aT3.j();
                }
                break;
            case 4:
                Integer num = (Integer) obj;
                C4040b c4040b5 = v.f36013K;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (num.intValue() <= 0) {
                    ((F1) this$0.m()).f10691v.setAlpha(0.5f);
                    ((F1) this$0.m()).f10690u.setText(com.example.shortsky.common.language.e.a("mylist_button_select"));
                } else {
                    ((F1) this$0.m()).f10691v.setAlpha(1.0f);
                    ((F1) this$0.m()).f10690u.setText(com.example.shortsky.common.language.e.a("remove") + "(" + num + ")");
                }
                break;
            case 5:
                C4040b c4040b6 = v.f36013K;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                t4.h hVar = t4.h.f37449a;
                LinearLayout rightLayout2 = ((F1) this$0.m()).f10694y;
                Intrinsics.checkNotNullExpressionValue(rightLayout2, "rightLayout");
                t4.h.a(rightLayout2, (List) obj, "favorite");
                break;
            case 6:
                TodaySignNotifyData it4 = (TodaySignNotifyData) obj;
                C4040b c4040b7 = v.f36013K;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it4, "it");
                b0 b0Var = b0.f2232a;
                if (!b0.k()) {
                    this$0.o().f38162g.setValue(it4);
                }
                break;
            case 7:
                View it5 = (View) obj;
                C4040b c4040b8 = v.f36013K;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it5, "it");
                N activity = this$0.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
            case 8:
                View it6 = (View) obj;
                C4040b c4040b9 = v.f36013K;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it6, "it");
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                Context context = this$0.getContext();
                if (context != null) {
                    J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length);
                    intent = new Intent(context, (Class<?>) SearchActivity.class);
                    if (jVarArr2.length != 0) {
                        com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                    }
                } else {
                    intent = new Intent();
                }
                this$0.startActivity(intent);
                break;
            case 9:
                View it7 = (View) obj;
                C4040b c4040b10 = v.f36013K;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it7, "it");
                Context contextRequireContext = this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                C0404b.m(contextRequireContext);
                break;
            default:
                View it8 = (View) obj;
                C4040b c4040b11 = v.f36013K;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it8, "it");
                LinearLayout rightLayout3 = ((F1) this$0.m()).f10694y;
                Intrinsics.checkNotNullExpressionValue(rightLayout3, "rightLayout");
                rightLayout3.setVisibility(8);
                MutableLiveData mutableLiveData3 = this$0.o().f38158c;
                InterfaceC4521a interfaceC4521aT4 = this$0.t();
                mutableLiveData3.setValue(interfaceC4521aT4 != null ? Boolean.valueOf(interfaceC4521aT4.k(true)) : null);
                break;
        }
        return a3;
    }
}
