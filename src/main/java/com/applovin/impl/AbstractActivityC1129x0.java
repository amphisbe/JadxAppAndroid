package com.applovin.impl;

import android.app.Activity;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.impl.AbstractC1089d;
import com.applovin.impl.C1131y0;
import com.applovin.impl.k2;
import com.applovin.sdk.R;

/* JADX INFO: renamed from: com.applovin.impl.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC1129x0 extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C1131y0 f16245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FrameLayout f16246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ListView f16247c;

    /* JADX INFO: renamed from: com.applovin.impl.x0$a */
    public class a implements k2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1087c f16248a;

        /* JADX INFO: renamed from: com.applovin.impl.x0$a$a, reason: collision with other inner class name */
        public class C0037a implements AbstractC1089d.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d2 f16250a;

            public C0037a(d2 d2Var) {
                this.f16250a = d2Var;
            }

            @Override // com.applovin.impl.AbstractC1089d.b
            public void a(MaxCreativeDebuggerDisplayedAdActivity maxCreativeDebuggerDisplayedAdActivity) {
                maxCreativeDebuggerDisplayedAdActivity.a((l1) AbstractActivityC1129x0.this.f16245a.d().get(this.f16250a.a()), AbstractActivityC1129x0.this.f16245a.e());
            }
        }

        public a(C1087c c1087c) {
            this.f16248a = c1087c;
        }

        @Override // com.applovin.impl.k2.a
        public void a(d2 d2Var, j2 j2Var) {
            if (d2Var.b() != C1131y0.a.RECENT_ADS.ordinal()) {
                return;
            }
            AbstractC1089d.a(AbstractActivityC1129x0.this, MaxCreativeDebuggerDisplayedAdActivity.class, this.f16248a, new C0037a(d2Var));
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Creative Debugger");
        setContentView(R.layout.mediation_debugger_list_view);
        this.f16246b = (FrameLayout) findViewById(android.R.id.content);
        this.f16247c = (ListView) findViewById(R.id.listView);
        r7.a(this.f16246b, com.applovin.impl.sdk.k.f15684C0);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C1131y0 c1131y0 = this.f16245a;
        if (c1131y0 != null) {
            c1131y0.a((k2.a) null);
            this.f16245a.g();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        C1131y0 c1131y0 = this.f16245a;
        if (c1131y0 == null) {
            finish();
            return;
        }
        this.f16247c.setAdapter((ListAdapter) c1131y0);
        C1131y0 c1131y02 = this.f16245a;
        if (c1131y02 != null && !c1131y02.e().z().g()) {
            a(R.string.applovin_creative_debugger_disabled_text);
            return;
        }
        C1131y0 c1131y03 = this.f16245a;
        if (c1131y03 == null || !c1131y03.f()) {
            return;
        }
        a(R.string.applovin_creative_debugger_no_ads_text);
    }

    public void a(C1131y0 c1131y0, C1087c c1087c) {
        this.f16245a = c1131y0;
        c1131y0.a(new a(c1087c));
    }

    private void a(int i7) {
        TextView textView = new TextView(this);
        textView.setGravity(17);
        textView.setTextSize(18.0f);
        textView.setText(i7);
        this.f16246b.addView(textView, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f16246b.bringChildToFront(textView);
    }
}
