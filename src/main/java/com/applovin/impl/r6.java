package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannedString;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class r6 extends d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.applovin.impl.sdk.k f15425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f15426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k2 f15427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f15428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ListView f15429e;

    public class a extends k2 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f15430e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, List list) {
            super(context);
            this.f15430e = list;
        }

        @Override // com.applovin.impl.k2
        public j2 a() {
            return new j2.b(j2.c.SECTION_CENTERED).d("Select a network to load test ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").a();
        }

        @Override // com.applovin.impl.k2
        public int b() {
            return 1;
        }

        @Override // com.applovin.impl.k2
        public List c(int i7) {
            return r6.this.f15428d;
        }

        @Override // com.applovin.impl.k2
        public int d(int i7) {
            return this.f15430e.size();
        }

        @Override // com.applovin.impl.k2
        public j2 e(int i7) {
            return new j4("TEST MODE NETWORKS");
        }
    }

    public class b implements k2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f15432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.sdk.k f15433b;

        public b(List list, com.applovin.impl.sdk.k kVar) {
            this.f15432a = list;
            this.f15433b = kVar;
        }

        @Override // com.applovin.impl.k2.a
        public void a(d2 d2Var, j2 j2Var) {
            List listU = ((v2) this.f15432a.get(d2Var.a())).u();
            if (listU.equals(this.f15433b.s0().b())) {
                this.f15433b.s0().a((List) null);
            } else {
                this.f15433b.s0().a(listU);
            }
            r6.this.f15427c.notifyDataSetChanged();
        }
    }

    public class c extends o3 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ v2 f15435p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(v2 v2Var, Context context, v2 v2Var2) {
            super(v2Var, context);
            this.f15435p = v2Var2;
        }

        @Override // com.applovin.impl.o3, com.applovin.impl.j2
        public int d() {
            if (this.f15435p.u().equals(r6.this.f15425a.s0().b())) {
                return R.drawable.applovin_ic_check_mark_borderless;
            }
            return 0;
        }

        @Override // com.applovin.impl.o3, com.applovin.impl.j2
        public int e() {
            if (this.f15435p.u().equals(r6.this.f15425a.s0().b())) {
                return -16776961;
            }
            return super.e();
        }

        @Override // com.applovin.impl.j2
        public SpannedString k() {
            return StringUtils.createSpannedString(this.f15435p.g(), o() ? -16777216 : -7829368, 18, 1);
        }
    }

    public r6() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    @Override // com.applovin.impl.d3
    public com.applovin.impl.sdk.k getSdk() {
        return this.f15425a;
    }

    public void initialize(List<v2> list, com.applovin.impl.sdk.k kVar) {
        this.f15425a = kVar;
        this.f15426b = list;
        this.f15428d = a(list);
        a aVar = new a(this, list);
        this.f15427c = aVar;
        aVar.a(new b(list, kVar));
        this.f15427c.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Test Mode Network");
        setContentView(R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.f15429e = listView;
        listView.setAdapter((ListAdapter) this.f15427c);
    }

    @Override // com.applovin.impl.d3, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.f15428d = a(this.f15426b);
        this.f15427c.notifyDataSetChanged();
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v2 v2Var = (v2) it.next();
            arrayList.add(new c(v2Var, this, v2Var));
        }
        return arrayList;
    }
}
