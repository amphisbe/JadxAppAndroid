package androidx.appcompat.app;

import B.AbstractC0332i;
import B.g0;
import B.h0;
import C.h;
import C1.G;
import F1.a;
import I.m;
import I4.d;
import N6.e;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.N;
import androidx.view.C0796ViewTreeViewModelStoreOwner;
import androidx.view.View;
import com.formal.shortsky.R;
import com.ss.ttm.player.C;
import i.AbstractC3647a;
import i.AbstractC3658l;
import i.C3641C;
import i.C3646H;
import i.C3654h;
import i.InterfaceC3648b;
import i.InterfaceC3655i;
import i.v;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import l.AbstractC3833b;
import l.InterfaceC3832a;
import l.j;
import n.C3990t;
import n.P0;
import n.p1;
import r.i;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatActivity extends N implements InterfaceC3655i, g0 {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private AbstractC3658l mDelegate;
    private Resources mResources;

    public AppCompatActivity() {
        initDelegate();
    }

    private void initDelegate() {
        getSavedStateRegistry().c(DELEGATE_TAG, new a(this));
        addOnContextAvailableListener(new C3654h(this));
    }

    private void initViewTreeOwners() {
        View.set(getWindow().getDecorView(), this);
        C0796ViewTreeViewModelStoreOwner.set(getWindow().getDecorView(), this);
        d.s(getWindow().getDecorView(), this);
        android.view.View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullParameter(decorView, "<this>");
        Intrinsics.checkNotNullParameter(this, "onBackPressedDispatcherOwner");
        decorView.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    private boolean performMenuItemShortcut(KeyEvent keyEvent) {
        return false;
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity
    public void addContentView(android.view.View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        v vVar = (v) getDelegate();
        vVar.w();
        ((ViewGroup) vVar.f33094A.findViewById(android.R.id.content)).addView(view, layoutParams);
        vVar.f33127m.a(vVar.f33126l.getCallback());
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0214 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00af  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void attachBaseContext(android.content.Context r12) {
        /*
            Method dump skipped, instruction units count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatActivity.attachBaseContext(android.content.Context):void");
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC3647a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // B.AbstractActivityC0336m, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC3647a supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.j(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends android.view.View> T findViewById(int i7) {
        v vVar = (v) getDelegate();
        vVar.w();
        return (T) vVar.f33126l.findViewById(i7);
    }

    public AbstractC3658l getDelegate() {
        if (this.mDelegate == null) {
            G g10 = AbstractC3658l.f33052a;
            this.mDelegate = new v(this, null, this, this);
        }
        return this.mDelegate;
    }

    public InterfaceC3648b getDrawerToggleDelegate() {
        ((v) getDelegate()).getClass();
        return new e(27);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        v vVar = (v) getDelegate();
        if (vVar.f33130p == null) {
            vVar.B();
            AbstractC3647a abstractC3647a = vVar.f33129o;
            vVar.f33130p = new j(abstractC3647a != null ? abstractC3647a.e() : vVar.k);
        }
        return vVar.f33130p;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.mResources;
        if (resources == null) {
            int i7 = p1.f34793a;
        }
        return resources == null ? super.getResources() : resources;
    }

    public AbstractC3647a getSupportActionBar() {
        v vVar = (v) getDelegate();
        vVar.B();
        return vVar.f33129o;
    }

    @Override // B.g0
    public Intent getSupportParentActivityIntent() {
        return AbstractC0332i.b(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().b();
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v vVar = (v) getDelegate();
        if (vVar.f33099F && vVar.f33140z) {
            vVar.B();
            AbstractC3647a abstractC3647a = vVar.f33129o;
            if (abstractC3647a != null) {
                abstractC3647a.g();
            }
        }
        C3990t c3990tA = C3990t.a();
        Context context = vVar.k;
        synchronized (c3990tA) {
            P0 p02 = c3990tA.f34820a;
            synchronized (p02) {
                i iVar = (i) p02.f34630b.get(context);
                if (iVar != null) {
                    iVar.a();
                }
            }
        }
        vVar.f33110R = new Configuration(vVar.k.getResources().getConfiguration());
        vVar.n(false, false);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(h0 h0Var) {
        h0Var.getClass();
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = AbstractC0332i.b(this);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            AppCompatActivity appCompatActivity = h0Var.f402b;
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(appCompatActivity.getPackageManager());
            }
            ArrayList arrayList = h0Var.f401a;
            int size = arrayList.size();
            try {
                for (Intent intentC = AbstractC0332i.c(appCompatActivity, component); intentC != null; intentC = AbstractC0332i.c(appCompatActivity, intentC.getComponent())) {
                    arrayList.add(size, intentC);
                }
                arrayList.add(supportParentActivityIntent);
            } catch (PackageManager.NameNotFoundException e2) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e2);
            }
        }
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().f();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i7, KeyEvent keyEvent) {
        if (performMenuItemShortcut(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i7, keyEvent);
    }

    public void onLocalesChanged(m mVar) {
    }

    @Override // androidx.fragment.app.N, d.AbstractActivityC3295p, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i7, MenuItem menuItem) {
        if (super.onMenuItemSelected(i7, menuItem)) {
            return true;
        }
        AbstractC3647a supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.d() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i7, Menu menu) {
        return super.onMenuOpened(i7, menu);
    }

    public void onNightModeChanged(int i7) {
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i7, Menu menu) {
        super.onPanelClosed(i7, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((v) getDelegate()).w();
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        v vVar = (v) getDelegate();
        vVar.B();
        AbstractC3647a abstractC3647a = vVar.f33129o;
        if (abstractC3647a != null) {
            abstractC3647a.n(true);
        }
    }

    public void onPrepareSupportNavigateUpTaskStack(h0 h0Var) {
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onStart() {
        super.onStart();
        ((v) getDelegate()).n(true, false);
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onStop() {
        super.onStop();
        v vVar = (v) getDelegate();
        vVar.B();
        AbstractC3647a abstractC3647a = vVar.f33129o;
        if (abstractC3647a != null) {
            abstractC3647a.n(false);
        }
    }

    @Override // i.InterfaceC3655i
    public void onSupportActionModeFinished(AbstractC3833b abstractC3833b) {
    }

    @Override // i.InterfaceC3655i
    public void onSupportActionModeStarted(AbstractC3833b abstractC3833b) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (supportShouldUpRecreateTask(supportParentActivityIntent)) {
            h0 h0Var = new h0(this);
            onCreateSupportNavigateUpTaskStack(h0Var);
            onPrepareSupportNavigateUpTaskStack(h0Var);
            ArrayList arrayList = h0Var.f401a;
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            AppCompatActivity appCompatActivity = h0Var.f402b;
            if (!h.startActivities(appCompatActivity, intentArr, null)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(C.ENCODING_PCM_MU_LAW);
                appCompatActivity.startActivity(intent);
            }
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        } else {
            supportNavigateUpTo(supportParentActivityIntent);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i7) {
        super.onTitleChanged(charSequence, i7);
        getDelegate().l(charSequence);
    }

    @Override // i.InterfaceC3655i
    public AbstractC3833b onWindowStartingSupportActionMode(InterfaceC3832a interfaceC3832a) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC3647a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.k()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity
    public void setContentView(int i7) {
        initViewTreeOwners();
        getDelegate().i(i7);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        v vVar = (v) getDelegate();
        if (vVar.j instanceof Activity) {
            vVar.B();
            AbstractC3647a abstractC3647a = vVar.f33129o;
            if (abstractC3647a instanceof C3646H) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            vVar.f33130p = null;
            if (abstractC3647a != null) {
                abstractC3647a.h();
            }
            vVar.f33129o = null;
            if (toolbar != null) {
                Object obj = vVar.j;
                C3641C c3641c = new C3641C(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : vVar.f33131q, vVar.f33127m);
                vVar.f33129o = c3641c;
                vVar.f33127m.f33067b = c3641c.f32958c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                vVar.f33127m.f33067b = null;
            }
            vVar.b();
        }
    }

    @Deprecated
    public void setSupportProgress(int i7) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z3) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z3) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z3) {
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i7) {
        super.setTheme(i7);
        ((v) getDelegate()).f33112T = i7;
    }

    public AbstractC3833b startSupportActionMode(InterfaceC3832a interfaceC3832a) {
        return getDelegate().m(interfaceC3832a);
    }

    @Override // androidx.fragment.app.N
    public void supportInvalidateOptionsMenu() {
        getDelegate().b();
    }

    public void supportNavigateUpTo(Intent intent) {
        navigateUpTo(intent);
    }

    public boolean supportRequestWindowFeature(int i7) {
        return getDelegate().h(i7);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return shouldUpRecreateTask(intent);
    }

    public AppCompatActivity(int i7) {
        super(i7);
        initDelegate();
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity
    public void setContentView(android.view.View view) {
        initViewTreeOwners();
        getDelegate().j(view);
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity
    public void setContentView(android.view.View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        getDelegate().k(view, layoutParams);
    }
}
