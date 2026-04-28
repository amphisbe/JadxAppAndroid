package com.chuckerteam.chucker.internal.ui.transaction;

import C4.i;
import R0.G;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.AbstractC0766i0;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelLazy;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.c;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.formal.shortsky.R;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.tabs.TabLayout;
import h4.C3596a;
import i.AbstractC3647a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import o3.v;
import o3.x;
import ob.AbstractC4133C;
import p3.AbstractActivityC4193a;
import q3.C4258d;
import q3.C4259e;
import q3.C4260f;
import q3.C4262h;
import q3.C4263i;
import q3.H;
import q3.MenuItemOnMenuItemClickListenerC4257c;
import q3.j;
import q3.q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/chuckerteam/chucker/internal/ui/transaction/TransactionActivity;", "Lp3/a;", "<init>", "()V", "com.github.ChuckerTeam.Chucker.library"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransactionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransactionActivity.kt\ncom/chuckerteam/chucker/internal/ui/transaction/TransactionActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,187:1\n75#2,13:188\n*S KotlinDebug\n*F\n+ 1 TransactionActivity.kt\ncom/chuckerteam/chucker/internal/ui/transaction/TransactionActivity\n*L\n29#1:188,13\n*E\n"})
public final class TransactionActivity extends AbstractActivityC4193a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f19141c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewModelLazy f19142a = new ViewModelLazy(Reflection.getOrCreateKotlinClass(H.class), new j(this, 0), new i(this, 14), new j(this, 1));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public G f19143b;

    public final H i() {
        return (H) this.f19142a.getValue();
    }

    @Override // p3.AbstractActivityC4193a, androidx.fragment.app.N, d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.chucker_activity_transaction, (ViewGroup) null, false);
        int i7 = R.id.tabLayout;
        TabLayout tabLayout = (TabLayout) c.l(R.id.tabLayout, viewInflate);
        if (tabLayout != null) {
            i7 = R.id.toolbar;
            MaterialToolbar materialToolbar = (MaterialToolbar) c.l(R.id.toolbar, viewInflate);
            if (materialToolbar != null) {
                i7 = R.id.toolbarTitle;
                TextView textView = (TextView) c.l(R.id.toolbarTitle, viewInflate);
                if (textView != null) {
                    i7 = R.id.viewPager;
                    ViewPager viewPager = (ViewPager) c.l(R.id.viewPager, viewInflate);
                    if (viewPager != null) {
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                        this.f19143b = new G(coordinatorLayout, tabLayout, materialToolbar, textView, viewPager);
                        setContentView(coordinatorLayout);
                        setSupportActionBar(materialToolbar);
                        Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
                        AbstractC0766i0 supportFragmentManager = getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        viewPager.setAdapter(new q(this, supportFragmentManager));
                        viewPager.addOnPageChangeListener(new C4260f());
                        viewPager.setCurrentItem(f19141c);
                        tabLayout.setupWithViewPager(viewPager);
                        AbstractC3647a supportActionBar = getSupportActionBar();
                        if (supportActionBar != null) {
                            supportActionBar.m(true);
                        }
                        i().f36188c.observe(this, new C3596a(this, 1));
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i7)));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R.menu.chucker_transaction, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.encode_url);
        menuItemFindItem.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC4257c(this, 0));
        i().f36187b.observe(this, new C3596a(menuItemFindItem, 2));
        return super.onCreateOptionsMenu(menu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == R.id.share_text) {
            HttpTransaction transaction = (HttpTransaction) i().f36191f.getValue();
            if (transaction == null) {
                String string = getString(R.string.chucker_request_not_ready);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                AbstractActivityC4193a.h(this, string);
                return true;
            }
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            T value = i().f36187b.getValue();
            Intrinsics.checkNotNull(value);
            AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C4263i(new x(transaction, ((Boolean) value).booleanValue()), this, null), 3);
            return true;
        }
        if (itemId != R.id.share_curl) {
            if (itemId == R.id.share_file) {
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C4262h(this, new C4258d(this, null), "transaction.txt", null), 3);
                return true;
            }
            if (itemId != R.id.share_har) {
                return super.onOptionsItemSelected(item);
            }
            AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C4262h(this, new C4259e(this, null), "transaction.har", null), 3);
            return true;
        }
        HttpTransaction transaction2 = (HttpTransaction) i().f36191f.getValue();
        if (transaction2 == null) {
            String string2 = getString(R.string.chucker_request_not_ready);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            AbstractActivityC4193a.h(this, string2);
            return true;
        }
        Intrinsics.checkNotNullParameter(transaction2, "transaction");
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C4263i(new v(transaction2), this, null), 3);
        return true;
    }
}
