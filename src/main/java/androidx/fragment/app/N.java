package androidx.fragment.app;

import B.AbstractC0325b;
import B.InterfaceC0329f;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.view.Lifecycle;
import androidx.view.LifecycleRegistry;
import d.AbstractActivityC3295p;
import e.InterfaceC3344b;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class N extends AbstractActivityC3295p implements InterfaceC0329f {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final LifecycleRegistry mFragmentLifecycleRegistry;
    final S mFragments;
    boolean mResumed;
    boolean mStopped;

    public N() {
        this.mFragments = new S(new M(this));
        this.mFragmentLifecycleRegistry = new LifecycleRegistry(this);
        this.mStopped = true;
        f();
    }

    public static boolean g(AbstractC0766i0 abstractC0766i0, Lifecycle.State state) {
        boolean zG = false;
        for (Fragment fragment : abstractC0766i0.f10049c.f()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zG |= g(fragment.getChildFragmentManager(), state);
                }
                E0 e02 = fragment.mViewLifecycleOwner;
                if (e02 != null) {
                    e02.b();
                    if (e02.f9894e.getState().isAtLeast(Lifecycle.State.STARTED)) {
                        fragment.mViewLifecycleOwner.f9894e.setCurrentState(state);
                        zG = true;
                    }
                }
                if (fragment.mLifecycleRegistry.getState().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.mLifecycleRegistry.setCurrentState(state);
                    zG = true;
                }
            }
        }
        return zG;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f9969a.f9973d.f10052f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                w0.b.a(this).b(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.f9969a.f9973d.v(str, fileDescriptor, printWriter, strArr);
        }
    }

    public final void f() {
        getSavedStateRegistry().c(LIFECYCLE_TAG, new J(this, 0));
        final int i7 = 0;
        addOnConfigurationChangedListener(new L.a(this) { // from class: androidx.fragment.app.K

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ N f9947b;

            {
                this.f9947b = this;
            }

            @Override // L.a
            public final void accept(Object obj) {
                switch (i7) {
                    case 0:
                        this.f9947b.mFragments.a();
                        break;
                    default:
                        this.f9947b.mFragments.a();
                        break;
                }
            }
        });
        final int i9 = 1;
        addOnNewIntentListener(new L.a(this) { // from class: androidx.fragment.app.K

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ N f9947b;

            {
                this.f9947b = this;
            }

            @Override // L.a
            public final void accept(Object obj) {
                switch (i9) {
                    case 0:
                        this.f9947b.mFragments.a();
                        break;
                    default:
                        this.f9947b.mFragments.a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new InterfaceC3344b() { // from class: androidx.fragment.app.L
            @Override // e.InterfaceC3344b
            public final void a(AbstractActivityC3295p abstractActivityC3295p) {
                M m3 = this.f9953a.mFragments.f9969a;
                m3.f9973d.b(m3, m3, null);
            }
        });
    }

    public AbstractC0766i0 getSupportFragmentManager() {
        return this.mFragments.f9969a.f9973d;
    }

    @Deprecated
    public w0.b getSupportLoaderManager() {
        return w0.b.a(this);
    }

    public void markFragmentsCreated() {
        while (g(getSupportFragmentManager(), Lifecycle.State.CREATED)) {
        }
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity
    public void onActivityResult(int i7, int i9, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i7, i9, intent);
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        C0768j0 c0768j0 = this.mFragments.f9969a.f9973d;
        c0768j0.H = false;
        c0768j0.f10039I = false;
        c0768j0.f10045O.f10090f = false;
        c0768j0.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f9969a.f9973d.l();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i7, MenuItem menuItem) {
        if (super.onMenuItemSelected(i7, menuItem)) {
            return true;
        }
        if (i7 == 6) {
            return this.mFragments.f9969a.f9973d.j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f9969a.f9973d.u(5);
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i7, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f9969a.f9973d.z(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        C0768j0 c0768j0 = this.mFragments.f9969a.f9973d;
        c0768j0.H = false;
        c0768j0.f10039I = false;
        c0768j0.f10045O.f10090f = false;
        c0768j0.u(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            C0768j0 c0768j0 = this.mFragments.f9969a.f9973d;
            c0768j0.H = false;
            c0768j0.f10039I = false;
            c0768j0.f10045O.f10090f = false;
            c0768j0.u(4);
        }
        this.mFragments.f9969a.f9973d.z(true);
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
        C0768j0 c0768j02 = this.mFragments.f9969a.f9973d;
        c0768j02.H = false;
        c0768j02.f10039I = false;
        c0768j02.f10045O.f10090f = false;
        c0768j02.u(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        C0768j0 c0768j0 = this.mFragments.f9969a.f9973d;
        c0768j0.f10039I = true;
        c0768j0.f10045O.f10090f = true;
        c0768j0.u(4);
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public void setEnterSharedElementCallback(B.f0 f0Var) {
        AbstractC0325b.c(this, null);
    }

    public void setExitSharedElementCallback(B.f0 f0Var) {
        AbstractC0325b.d(this, null);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i7, Bundle bundle) {
        if (i7 == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i7, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i7, Intent intent, int i9, int i10, int i11, Bundle bundle) throws IntentSender.SendIntentException {
        if (i7 == -1) {
            startIntentSenderForResult(intentSender, i7, intent, i9, i10, i11, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i7, intent, i9, i10, i11, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        AbstractC0325b.a(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        AbstractC0325b.b(this);
    }

    public void supportStartPostponedEnterTransition() {
        AbstractC0325b.e(this);
    }

    @Override // B.InterfaceC0329f
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i7) {
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i7) {
        startActivityFromFragment(fragment, intent, i7, (Bundle) null);
    }

    public N(int i7) {
        super(i7);
        this.mFragments = new S(new M(this));
        this.mFragmentLifecycleRegistry = new LifecycleRegistry(this);
        this.mStopped = true;
        f();
    }
}
