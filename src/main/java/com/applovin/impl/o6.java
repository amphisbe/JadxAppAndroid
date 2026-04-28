package com.applovin.impl;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import com.applovin.sdk.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class o6 extends d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.applovin.impl.sdk.k f15161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15163c;

    private void a() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", this.f15163c);
        intent.putExtra("android.intent.extra.TITLE", this.f15162b);
        intent.putExtra("android.intent.extra.SUBJECT", this.f15162b);
        startActivity(Intent.createChooser(intent, null));
    }

    @Override // com.applovin.impl.d3
    public com.applovin.impl.sdk.k getSdk() {
        return this.f15161a;
    }

    public void initialize(String str, String str2, com.applovin.impl.sdk.k kVar) {
        this.f15161a = kVar;
        this.f15162b = str;
        this.f15163c = str2;
    }

    @Override // com.applovin.impl.d3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_text_view_activity);
        setTitle(this.f15162b);
        ((TextView) findViewById(R.id.textView)).setText(this.f15163c);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mediation_debugger_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        a();
        return true;
    }
}
