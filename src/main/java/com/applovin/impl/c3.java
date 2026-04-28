package com.applovin.impl;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.AbstractC1089d;
import com.applovin.impl.e3;
import com.applovin.impl.k2;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitsListActivity;
import com.applovin.mediation.MaxDebuggerDetailActivity;
import com.applovin.mediation.MaxDebuggerTcfConsentStatusesListActivity;
import com.applovin.mediation.MaxDebuggerTcfInfoListActivity;
import com.applovin.mediation.MaxDebuggerTestLiveNetworkActivity;
import com.applovin.mediation.MaxDebuggerTestModeNetworkActivity;
import com.applovin.mediation.MaxDebuggerUnifiedFlowActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract class c3 extends d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e3 f13736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DataSetObserver f13737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FrameLayout f13738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ListView f13739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C1083a f13740e;

    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            c3.this.a();
            c3 c3Var = c3.this;
            c3Var.b((Context) c3Var);
        }
    }

    public class b implements k2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1087c f13742a;

        public class a implements AbstractC1089d.b {
            public a() {
            }

            @Override // com.applovin.impl.AbstractC1089d.b
            public void a(MaxDebuggerUnifiedFlowActivity maxDebuggerUnifiedFlowActivity) {
                maxDebuggerUnifiedFlowActivity.initialize(c3.this.f13736a.t());
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.c3$b$b, reason: collision with other inner class name */
        public class C0021b implements AbstractC1089d.b {
            public C0021b() {
            }

            @Override // com.applovin.impl.AbstractC1089d.b
            public void a(MaxDebuggerTcfInfoListActivity maxDebuggerTcfInfoListActivity) {
                maxDebuggerTcfInfoListActivity.initialize(c3.this.f13736a.d(), c3.this.f13736a.t());
            }
        }

        public class c implements AbstractC1089d.b {
            public c() {
            }

            @Override // com.applovin.impl.AbstractC1089d.b
            public void a(MaxDebuggerTcfConsentStatusesListActivity maxDebuggerTcfConsentStatusesListActivity) {
                maxDebuggerTcfConsentStatusesListActivity.initialize(c3.this.f13736a.d(), c3.this.f13736a.t());
            }
        }

        public class d implements AbstractC1089d.b {
            public d() {
            }

            @Override // com.applovin.impl.AbstractC1089d.b
            public void a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                maxDebuggerAdUnitsListActivity.initialize(c3.this.f13736a.f(), false, c3.this.f13736a.t());
            }
        }

        public class e implements AbstractC1089d.b {
            public e() {
            }

            @Override // com.applovin.impl.AbstractC1089d.b
            public void a(MaxDebuggerTestLiveNetworkActivity maxDebuggerTestLiveNetworkActivity) {
                maxDebuggerTestLiveNetworkActivity.initialize(c3.this.f13736a.k(), c3.this.f13736a.w(), c3.this.f13736a.t());
            }
        }

        public class f implements AbstractC1089d.b {
            public f() {
            }

            @Override // com.applovin.impl.AbstractC1089d.b
            public void a(MaxDebuggerTestModeNetworkActivity maxDebuggerTestModeNetworkActivity) {
                maxDebuggerTestModeNetworkActivity.initialize(c3.this.f13736a.v(), c3.this.f13736a.t());
            }
        }

        public class g implements AbstractC1089d.b {
            public g() {
            }

            @Override // com.applovin.impl.AbstractC1089d.b
            public void a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                maxDebuggerAdUnitsListActivity.initialize(c3.this.f13736a.o(), true, c3.this.f13736a.t());
            }
        }

        public class h implements AbstractC1089d.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j2 f13751a;

            public h(j2 j2Var) {
                this.f13751a = j2Var;
            }

            @Override // com.applovin.impl.AbstractC1089d.b
            public void a(MaxDebuggerDetailActivity maxDebuggerDetailActivity) {
                maxDebuggerDetailActivity.initialize(((o3) this.f13751a).r());
            }
        }

        public b(C1087c c1087c) {
            this.f13742a = c1087c;
        }

        @Override // com.applovin.impl.k2.a
        public void a(d2 d2Var, j2 j2Var) {
            int iB = d2Var.b();
            if (iB == e3.e.APP_INFO.ordinal()) {
                a7.a(j2Var.c(), j2Var.b(), c3.this);
                return;
            }
            if (iB == e3.e.MAX.ordinal()) {
                if (c3.this.f13736a.a(j2Var)) {
                    AbstractC1089d.a(c3.this, MaxDebuggerUnifiedFlowActivity.class, this.f13742a, new a());
                    return;
                } else {
                    a7.a(j2Var.c(), j2Var.b(), c3.this);
                    return;
                }
            }
            if (iB == e3.e.PRIVACY.ordinal()) {
                if (d2Var.a() != e3.d.CMP.ordinal()) {
                    if (d2Var.a() == e3.d.NETWORK_CONSENT_STATUSES.ordinal()) {
                        AbstractC1089d.a(c3.this, MaxDebuggerTcfConsentStatusesListActivity.class, this.f13742a, new c());
                        return;
                    }
                    return;
                } else if (StringUtils.isValidString(c3.this.f13736a.t().r0().j())) {
                    AbstractC1089d.a(c3.this, MaxDebuggerTcfInfoListActivity.class, this.f13742a, new C0021b());
                    return;
                } else {
                    a7.a(j2Var.c(), j2Var.b(), c3.this);
                    return;
                }
            }
            if (iB != e3.e.ADS.ordinal()) {
                if ((iB == e3.e.MICRO_SDK_PARTNER_NETWORKS.ordinal() || iB == e3.e.INCOMPLETE_NETWORKS.ordinal() || iB == e3.e.COMPLETED_NETWORKS.ordinal()) && (j2Var instanceof o3)) {
                    AbstractC1089d.a(c3.this, MaxDebuggerDetailActivity.class, this.f13742a, new h(j2Var));
                    return;
                }
                return;
            }
            if (d2Var.a() == e3.b.AD_UNITS.ordinal()) {
                if (c3.this.f13736a.f().size() > 0) {
                    AbstractC1089d.a(c3.this, MaxDebuggerAdUnitsListActivity.class, this.f13742a, new d());
                    return;
                } else {
                    a7.a("No live ad units", "Please setup or enable your MAX ad units on https://applovin.com.", c3.this);
                    return;
                }
            }
            if (d2Var.a() == e3.b.SELECT_LIVE_NETWORKS.ordinal()) {
                if (c3.this.f13736a.k().size() <= 0 && c3.this.f13736a.w().size() <= 0) {
                    a7.a("Complete Integrations", "Please complete integrations in order to access this.", c3.this);
                    return;
                } else if (c3.this.f13736a.t().s0().c()) {
                    a7.a("Restart Required", j2Var.b(), c3.this);
                    return;
                } else {
                    AbstractC1089d.a(c3.this, MaxDebuggerTestLiveNetworkActivity.class, this.f13742a, new e());
                    return;
                }
            }
            if (d2Var.a() != e3.b.SELECT_TEST_MODE_NETWORKS.ordinal()) {
                if (d2Var.a() == e3.b.INITIALIZATION_AD_UNITS.ordinal()) {
                    AbstractC1089d.a(c3.this, MaxDebuggerAdUnitsListActivity.class, this.f13742a, new g());
                }
            } else if (!c3.this.f13736a.t().s0().c()) {
                c3.this.getSdk().s0().a();
                a7.a("Restart Required", j2Var.b(), c3.this);
            } else if (c3.this.f13736a.v().size() > 0) {
                AbstractC1089d.a(c3.this, MaxDebuggerTestModeNetworkActivity.class, this.f13742a, new f());
            } else {
                a7.a("Complete Integrations", "Please complete integrations in order to access this.", c3.this);
            }
        }
    }

    private void c() {
        a();
        C1083a c1083a = new C1083a(this, 50, R.attr.progressBarStyleLarge);
        this.f13740e = c1083a;
        c1083a.setColor(-3355444);
        this.f13738c.addView(this.f13740e, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f13738c.bringChildToFront(this.f13740e);
        this.f13740e.a();
    }

    @Override // com.applovin.impl.d3
    public com.applovin.impl.sdk.k getSdk() {
        e3 e3Var = this.f13736a;
        if (e3Var != null) {
            return e3Var.t();
        }
        return null;
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Mediation Debugger");
        setContentView(com.applovin.sdk.R.layout.mediation_debugger_list_view);
        this.f13738c = (FrameLayout) findViewById(R.id.content);
        ListView listView = (ListView) findViewById(com.applovin.sdk.R.id.listView);
        this.f13739d = listView;
        listView.setAdapter((ListAdapter) this.f13736a);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.applovin.sdk.R.menu.mediation_debugger_activity_menu, menu);
        return true;
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e3 e3Var = this.f13736a;
        if (e3Var != null) {
            e3Var.unregisterDataSetObserver(this.f13737b);
            this.f13736a.a((k2.a) null);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (com.applovin.sdk.R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        b();
        return true;
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        e3 e3Var = this.f13736a;
        if (e3Var == null || e3Var.y()) {
            return;
        }
        c();
    }

    public void setListAdapter(e3 e3Var, C1087c c1087c) {
        DataSetObserver dataSetObserver;
        e3 e3Var2 = this.f13736a;
        if (e3Var2 != null && (dataSetObserver = this.f13737b) != null) {
            e3Var2.unregisterDataSetObserver(dataSetObserver);
        }
        this.f13736a = e3Var;
        this.f13737b = new a();
        b((Context) this);
        this.f13736a.registerDataSetObserver(this.f13737b);
        this.f13736a.a(new b(c1087c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        C1083a c1083a = this.f13740e;
        if (c1083a != null) {
            c1083a.b();
            this.f13738c.removeView(this.f13740e);
            this.f13740e = null;
        }
    }

    private void b() {
        e3 e3Var = this.f13736a;
        if (e3Var == null) {
            return;
        }
        String strP = e3Var.p();
        if (TextUtils.isEmpty(strP)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", strP);
        intent.putExtra("android.intent.extra.TITLE", "Mediation Debugger logs");
        intent.putExtra("android.intent.extra.SUBJECT", "MAX Mediation Debugger logs");
        startActivity(Intent.createChooser(intent, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context) {
        a7.a(this.f13736a.i(), this.f13736a.h(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context) {
        if (!StringUtils.isValidString(this.f13736a.h()) || this.f13736a.x()) {
            return;
        }
        this.f13736a.b(true);
        runOnUiThread(new E(5, this, context));
    }
}
