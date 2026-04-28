package com.kwai.network.a;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LJ9/A;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 1})
public final class l6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f22580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f22581b;

    public static final class a extends Lambda implements W9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o6 f22582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l6 f22583b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(o6 o6Var, l6 l6Var) {
            super(0);
            this.f22582a = o6Var;
            this.f22583b = l6Var;
        }

        @Override // W9.a
        public Object invoke() {
            gc.a("AdSafeModeManager", "appBackGround release flag.");
            Context context = this.f22583b.f22581b;
            if (!n6.f22821b) {
                n6.f22821b = true;
                gc.a("AdSafeModeManager", "onAppStartSuccess");
                Intrinsics.checkNotNullParameter(context, "context");
                SharedPreferences sharedPreferences = context.getSharedPreferences("safe_mode_sp", 0);
                if (sharedPreferences != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putBoolean("safe_mode_safe_flg", false);
                    editorEdit.commit();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(context, "context");
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("safe_mode_sp", 0);
                if (sharedPreferences2 != null) {
                    SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                    editorEdit2.putInt("safe_mode_crash_count", 0);
                    editorEdit2.commit();
                }
            }
            this.f22583b.f22580a.unregisterActivityLifecycleCallbacks(this.f22582a);
            return J9.A.f4453a;
        }
    }

    public l6(Application application, Context context) {
        this.f22580a = application;
        this.f22581b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gc.a("AdSafeModeManager", "registerActivityLifecycleCallbacks");
        Application application = this.f22580a;
        o6 o6Var = new o6();
        o6Var.f22903c = new a(o6Var, this);
        application.registerActivityLifecycleCallbacks(o6Var);
    }
}
