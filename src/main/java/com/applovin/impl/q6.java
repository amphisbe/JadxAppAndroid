package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannedString;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.j2;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class q6 extends d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.applovin.impl.sdk.k f15329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f15330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f15331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k2 f15332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f15333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f15334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ListView f15335g;

    public class a extends k2 {
        public a(Context context) {
            super(context);
        }

        @Override // com.applovin.impl.k2
        public j2 a() {
            return new j2.b(j2.c.SECTION_CENTERED).d("Select a network to load ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").a();
        }

        @Override // com.applovin.impl.k2
        public int b() {
            return c.COUNT.ordinal();
        }

        @Override // com.applovin.impl.k2
        public List c(int i7) {
            return i7 == c.BIDDERS.ordinal() ? q6.this.f15333e : q6.this.f15334f;
        }

        @Override // com.applovin.impl.k2
        public int d(int i7) {
            return i7 == c.BIDDERS.ordinal() ? q6.this.f15333e.size() : q6.this.f15334f.size();
        }

        @Override // com.applovin.impl.k2
        public j2 e(int i7) {
            return i7 == c.BIDDERS.ordinal() ? new j4("BIDDERS") : new j4("WATERFALL");
        }
    }

    public class b extends o3 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ m2 f15337p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(v2 v2Var, Context context, m2 m2Var) {
            super(v2Var, context);
            this.f15337p = m2Var;
        }

        @Override // com.applovin.impl.o3, com.applovin.impl.j2
        public int d() {
            if (q6.this.f15329a.s0().b() == null || !q6.this.f15329a.s0().b().equals(this.f15337p.b())) {
                return 0;
            }
            return R.drawable.applovin_ic_check_mark_borderless;
        }

        @Override // com.applovin.impl.o3, com.applovin.impl.j2
        public int e() {
            if (q6.this.f15329a.s0().b() == null || !q6.this.f15329a.s0().b().equals(this.f15337p.b())) {
                return super.e();
            }
            return -16776961;
        }

        @Override // com.applovin.impl.j2
        public SpannedString k() {
            return StringUtils.createSpannedString(this.f15337p.a(), o() ? -16777216 : -7829368, 18, 1);
        }
    }

    public enum c {
        BIDDERS,
        WATERFALL,
        COUNT
    }

    public q6() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    @Override // com.applovin.impl.d3
    public com.applovin.impl.sdk.k getSdk() {
        return this.f15329a;
    }

    public void initialize(List<m2> list, List<m2> list2, com.applovin.impl.sdk.k kVar) {
        this.f15329a = kVar;
        this.f15330b = list;
        this.f15331c = list2;
        this.f15333e = a(list);
        this.f15334f = a(list2);
        a aVar = new a(this);
        this.f15332d = aVar;
        aVar.a(new E0(this, kVar));
        this.f15332d.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Live Network");
        setContentView(R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.f15335g = listView;
        listView.setAdapter((ListAdapter) this.f15332d);
    }

    @Override // com.applovin.impl.d3, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.f15333e = a(this.f15330b);
        this.f15334f = a(this.f15331c);
        this.f15332d.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.sdk.k kVar, d2 d2Var, j2 j2Var) {
        List listB = a(d2Var).b();
        if (listB.equals(kVar.s0().b())) {
            kVar.s0().a((List) null);
        } else {
            kVar.s0().a(listB);
        }
        this.f15332d.notifyDataSetChanged();
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m2 m2Var = (m2) it.next();
            arrayList.add(new b(m2Var.d(), this, m2Var));
        }
        return arrayList;
    }

    private m2 a(d2 d2Var) {
        if (d2Var.b() == c.BIDDERS.ordinal()) {
            return (m2) this.f15330b.get(d2Var.a());
        }
        return (m2) this.f15331c.get(d2Var.a());
    }
}
