package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.n6;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t.AbstractC4428f;

/* JADX INFO: renamed from: com.applovin.impl.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC1098h0 extends d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.applovin.impl.sdk.k f14036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k2 f14037b;

    /* JADX INFO: renamed from: com.applovin.impl.h0$a */
    public class a extends k2 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f14038e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List f14039f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f14040g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ List f14041h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f14042i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, List list, List list2, List list3, List list4, List list5) {
            super(context);
            this.f14038e = list;
            this.f14039f = list2;
            this.f14040g = list3;
            this.f14041h = list4;
            this.f14042i = list5;
        }

        @Override // com.applovin.impl.k2
        public int b() {
            return c.values().length;
        }

        @Override // com.applovin.impl.k2
        public List c(int i7) {
            List list;
            boolean z3 = true;
            if (i7 == c.MISSING_TC_NETWORKS.ordinal()) {
                list = this.f14038e;
            } else if (i7 == c.MISSING_AC_NETWORKS.ordinal()) {
                list = this.f14039f;
            } else {
                z3 = false;
                list = i7 == c.LISTED_TC_NETWORKS.ordinal() ? this.f14040g : i7 == c.LISTED_AC_NETWORKS.ordinal() ? this.f14041h : this.f14042i;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractActivityC1098h0.this.a((n6) it.next(), z3));
            }
            return arrayList;
        }

        @Override // com.applovin.impl.k2
        public int d(int i7) {
            return i7 == c.MISSING_TC_NETWORKS.ordinal() ? this.f14038e.size() : i7 == c.MISSING_AC_NETWORKS.ordinal() ? this.f14039f.size() : i7 == c.LISTED_TC_NETWORKS.ordinal() ? this.f14040g.size() : i7 == c.LISTED_AC_NETWORKS.ordinal() ? this.f14041h.size() : this.f14042i.size();
        }

        @Override // com.applovin.impl.k2
        public j2 e(int i7) {
            return i7 == c.MISSING_TC_NETWORKS.ordinal() ? new j4("MISSING TCF VENDORS (TC STRING)") : i7 == c.MISSING_AC_NETWORKS.ordinal() ? new j4("MISSING ATP NETWORKS (AC STRING)") : i7 == c.LISTED_TC_NETWORKS.ordinal() ? new j4("LISTED TCF VENDORS (TC STRING)") : i7 == c.LISTED_AC_NETWORKS.ordinal() ? new j4("LISTED ATP NETWORKS (AC STRING)") : new j4("NON-CONFIGURABLE NETWORKS");
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.h0$b */
    public class b implements k2.a {
        public b() {
        }

        @Override // com.applovin.impl.k2.a
        public void a(d2 d2Var, j2 j2Var) {
            a7.a(j2Var.c(), j2Var.b(), AbstractActivityC1098h0.this);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.h0$c */
    public enum c {
        MISSING_TC_NETWORKS,
        MISSING_AC_NETWORKS,
        LISTED_TC_NETWORKS,
        LISTED_AC_NETWORKS,
        OTHER_NETWORKS
    }

    @Override // com.applovin.impl.d3
    public com.applovin.impl.sdk.k getSdk() {
        return this.f14036a;
    }

    public void initialize(List<n6> list, List<n6> list2, List<n6> list3, List<n6> list4, List<n6> list5, com.applovin.impl.sdk.k kVar) {
        this.f14036a = kVar;
        a aVar = new a(this, list, list2, list3, list4, list5);
        this.f14037b = aVar;
        aVar.a(new b());
        this.f14037b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle("Configured CMP Networks");
        ((ListView) findViewById(R.id.listView)).setAdapter((ListAdapter) this.f14037b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j2 a(n6 n6Var, boolean z3) {
        j2.b bVarA = j2.a();
        boolean zB = this.f14036a.r0().b();
        n6.a aVarF = n6Var.f();
        n6.a aVar = n6.a.TCF_VENDOR;
        if (aVarF == aVar || (n6Var.f() == n6.a.ATP_NETWORK && zB)) {
            String strC = n6Var.c();
            String str = n6Var.f() == aVar ? "IAB Vendor ID: " : "Google ATP ID: ";
            j2.b bVarB = bVarA.d(strC).d(z3 ? -65536 : -16777216).b(strC);
            StringBuilder sbB = AbstractC4428f.b(str);
            sbB.append(n6Var.d());
            bVarB.a(sbB.toString()).a(true);
        } else {
            bVarA.d(n6Var.b());
        }
        return bVarA.a();
    }
}
