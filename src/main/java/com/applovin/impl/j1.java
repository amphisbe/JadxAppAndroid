package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.applovin.sdk.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class j1 extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l1 f14124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.applovin.impl.sdk.k f14125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f14126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Button f14127d;

    private void b() {
        n2 n2Var = new n2();
        n2Var.a(this.f14125b.z().a(this.f14124a));
        String strB = this.f14125b.z().b(this.f14124a.a());
        if (strB != null) {
            n2Var.a("\nBid Response Preview:\n");
            n2Var.a(strB);
        }
        TextView textView = (TextView) findViewById(R.id.email_report_tv);
        this.f14126c = textView;
        textView.setText(n2Var.toString());
        this.f14126c.setTextColor(-16777216);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!a()) {
            finish();
            return;
        }
        setTitle(this.f14124a.c() + " - " + this.f14124a.d());
        setContentView(R.layout.creative_debugger_displayed_ad_detail_activity);
        b();
        r7.a(findViewById(android.R.id.content), this.f14125b);
        Button button = (Button) findViewById(R.id.report_ad_button);
        this.f14127d = button;
        button.setOnClickListener(new Q(this, 0));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.creative_debugger_displayed_ad_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (!a()) {
            finish();
            return false;
        }
        if (R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.f14125b.z().a(this.f14124a, (Context) this, false);
        return true;
    }

    public void a(l1 l1Var, com.applovin.impl.sdk.k kVar) {
        this.f14124a = l1Var;
        this.f14125b = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.f14125b.z().a(this.f14124a, (Context) this, true);
    }

    private boolean a() {
        return (this.f14124a == null || this.f14125b == null) ? false : true;
    }
}
