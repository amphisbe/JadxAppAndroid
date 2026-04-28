package v4;

import E4.b0;
import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import c4.C1042G;
import com.example.shortsky.model.MyItemModel;
import com.example.shortsky.modules.help.HelpCenterActivity;
import com.example.shortsky.modules.invite.InviteFriendsActivity;
import com.example.shortsky.modules.mine.PlayListActivity;
import com.example.shortsky.modules.rewards.RewardActivity;
import com.example.shortsky.modules.settings.SettingsActivity;
import com.formal.shortsky.R;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import n7.C4040b;

/* JADX INFO: renamed from: v4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4522b implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f38129b;

    public /* synthetic */ C4522b(k kVar, int i7) {
        this.f38128a = i7;
        this.f38129b = kVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        Intent intent;
        Intent intent2;
        J9.A a3 = J9.A.f4453a;
        int i7 = 1;
        int i9 = 3;
        k this$0 = this.f38129b;
        switch (this.f38128a) {
            case 0:
                r3.d setup = (r3.d) obj;
                RecyclerView it = (RecyclerView) obj2;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(setup, "$this$setup");
                Intrinsics.checkNotNullParameter(it, "it");
                C4.c cVar = new C4.c(setup, i9);
                if (Modifier.isInterface(MyItemModel.class.getModifiers())) {
                    setup.f36898s.put(Reflection.typeOf(MyItemModel.class), (W9.p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(cVar, 2));
                } else {
                    setup.f36897r.put(Reflection.typeOf(MyItemModel.class), (W9.p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(cVar, 2));
                }
                setup.o(new int[]{R.id.ll}, new C4522b(this$0, i7));
                break;
            default:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).getClass();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                MyItemModel myItemModel = (MyItemModel) onClick.r();
                if (myItemModel.getIcon() != 0) {
                    int icon = myItemModel.getIcon();
                    Context context = onClick.f36878t;
                    switch (icon) {
                        case R.drawable.my_list_icon_help /* 2131165804 */:
                            myItemModel.updateRedOt(false);
                            J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                            Context context2 = this$0.getContext();
                            if (context2 != null) {
                                J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length);
                                intent = new Intent(context2, (Class<?>) HelpCenterActivity.class);
                                if (jVarArr2.length != 0) {
                                    com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                                }
                            } else {
                                intent = new Intent();
                            }
                            this$0.startActivity(intent);
                            break;
                        case R.drawable.my_list_icon_history /* 2131165805 */:
                            C4040b c4040b = PlayListActivity.f19349f;
                            Context context3 = this$0.requireContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "requireContext(...)");
                            c4040b.getClass();
                            Intrinsics.checkNotNullParameter(context3, "context");
                            C4040b.d(context3, 1);
                            break;
                        case R.drawable.my_list_icon_invite /* 2131165807 */:
                            b0 b0Var = b0.f2232a;
                            if (!b0.j()) {
                                int i10 = InviteFriendsActivity.f19335e;
                                J4.i.t(context);
                            } else {
                                new C1042G(null, 3).q();
                            }
                            break;
                        case R.drawable.my_list_icon_reward /* 2131165811 */:
                            int i11 = RewardActivity.f19367d;
                            I4.d.n(context, false);
                            break;
                        case R.drawable.my_list_icon_settings /* 2131165812 */:
                            J9.j[] jVarArr3 = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                            Context context4 = this$0.getContext();
                            if (context4 != null) {
                                J9.j[] jVarArr4 = (J9.j[]) Arrays.copyOf(jVarArr3, jVarArr3.length);
                                intent2 = new Intent(context4, (Class<?>) SettingsActivity.class);
                                if (jVarArr4.length != 0) {
                                    com.bumptech.glide.d.A0(intent2, (J9.j[]) Arrays.copyOf(jVarArr4, jVarArr4.length));
                                }
                            } else {
                                intent2 = new Intent();
                            }
                            this$0.startActivity(intent2);
                            break;
                    }
                }
                break;
        }
        return a3;
    }
}
