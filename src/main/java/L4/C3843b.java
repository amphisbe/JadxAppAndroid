package l4;

import J9.A;
import W9.p;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.WithdrawModel;
import com.formal.shortsky.R;
import i4.C3674e;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: l4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3843b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f34127b;

    public /* synthetic */ C3843b(c cVar, int i7) {
        this.f34126a = i7;
        this.f34127b = cVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        Object next;
        switch (this.f34126a) {
            case 0:
                r3.d dVar = (r3.d) obj;
                c this$0 = this.f34127b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", String.class)) {
                    dVar.f36898s.put(Reflection.typeOf(String.class), new C3674e(2, 6));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(String.class), new C3674e(2, 7));
                }
                dVar.o(new int[]{R.id.item}, new C3843b(this$0, 1));
                break;
            default:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).getClass();
                c this$02 = this.f34127b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                String str = (String) onClick.r();
                Iterator<T> it = this$02.f34129y.getTypeMap().entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Map.Entry) next).getValue(), str)) {
                        }
                    } else {
                        next = null;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                WithdrawModel withdrawModel = this$02.f34129y;
                if (entry != null) {
                    withdrawModel.getTypeData().setValue(entry.getKey());
                }
                withdrawModel.getShowTypeList().setValue(Boolean.FALSE);
                break;
        }
        return A.f4453a;
    }
}
