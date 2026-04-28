package Lb;

import android.database.DataSetObserver;
import com.google.android.material.tabs.TabLayout;
import n.H0;
import n.c1;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5437b;

    public /* synthetic */ a(Object obj, int i7) {
        this.f5436a = i7;
        this.f5437b = obj;
    }

    private final void a() {
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f5436a) {
            case 0:
                b bVar = (b) this.f5437b;
                Ib.a aVar = bVar.f5443f;
                aVar.f4153c = bVar.f5442e.a();
                aVar.f4151a.clear();
                aVar.f4152b.clear();
                bVar.a();
                break;
            case 1:
                ((TabLayout) this.f5437b).e();
                break;
            case 2:
                c1 c1Var = (c1) this.f5437b;
                c1Var.f30946a = true;
                c1Var.notifyDataSetChanged();
                break;
            default:
                H0 h02 = (H0) this.f5437b;
                if (h02.f34606z.isShowing()) {
                    h02.show();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f5436a) {
            case 0:
                break;
            case 1:
                ((TabLayout) this.f5437b).e();
                break;
            case 2:
                c1 c1Var = (c1) this.f5437b;
                c1Var.f30946a = false;
                c1Var.notifyDataSetInvalidated();
                break;
            default:
                ((H0) this.f5437b).dismiss();
                break;
        }
    }
}
