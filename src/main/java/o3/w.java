package o3;

import android.content.Context;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.formal.shortsky.R;
import dc.C3337h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35426a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Serializable f35427b;

    public w(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.f35427b = content;
    }

    @Override // o3.p
    public final C3337h a(Context context) {
        switch (this.f35426a) {
            case 0:
                Intrinsics.checkNotNullParameter(context, "context");
                C3337h c3337h = new C3337h();
                c3337h.c0(((String) this.f35427b) + "\n");
                return c3337h;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                C3337h c3337h2 = new C3337h();
                c3337h2.c0(K9.t.J0((ArrayList) this.f35427b, AbstractC4549a.g("\n", context.getString(R.string.chucker_export_separator), "\n"), AbstractC3879d.m(context.getString(R.string.chucker_export_prefix), "\n"), AbstractC4549a.g("\n", context.getString(R.string.chucker_export_postfix), "\n"), new A4.a(context, 21), 24));
                return c3337h2;
        }
    }

    public w(List transactions) {
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        List list = transactions;
        ArrayList arrayList = new ArrayList(K9.q.k0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new x((HttpTransaction) it.next(), false));
        }
        this.f35427b = arrayList;
    }
}
