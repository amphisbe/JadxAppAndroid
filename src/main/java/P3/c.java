package P3;

import E4.C0405c;
import J9.j;
import J9.n;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import b4.X2;
import com.example.shortsky.App;
import com.example.shortsky.model.FeedbackImageModel;
import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import com.example.shortsky.modules.launch.LaunchActivity;
import com.gyf.immersionbar.OSUtils;
import com.gyf.immersionbar.h;
import com.gyf.immersionbar.m;
import com.hjq.language.MultiLanguages;
import com.ss.ttm.player.MediaPlayer;
import h0.AbstractC3565d;
import h0.AbstractC3574m;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC3574m f6306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6307b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f6308c = C8.a.l(new C0405c(4));

    public static /* synthetic */ void q(c cVar, View view, int i7) {
        if ((i7 & 2) != 0) {
            view = null;
        }
        cVar.p(view, false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(MultiLanguages.attach(context));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (AbstractC4667b.d().getResources().getConfiguration().orientation == 1) {
            Resources resources = super.getResources();
            AbstractC4667b.a(resources, (resources.getDisplayMetrics().widthPixels * 72.0f) / MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS);
            Intrinsics.checkNotNullExpressionValue(resources, "adaptWidth(...)");
            return resources;
        }
        Resources resources2 = super.getResources();
        AbstractC4667b.a(resources2, (resources2.getDisplayMetrics().widthPixels * 72.0f) / MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_SDK_DNS_IP);
        Intrinsics.checkNotNullExpressionValue(resources2, "adaptWidth(...)");
        return resources2;
    }

    public boolean h() {
        return false;
    }

    public abstract void i();

    public final AbstractC3574m j() {
        AbstractC3574m abstractC3574m = this.f6306a;
        if (abstractC3574m != null) {
            return abstractC3574m;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public abstract void k();

    public abstract e l();

    public abstract int m();

    public void n() {
    }

    public void o(boolean z3) {
    }

    @Override // androidx.fragment.app.N, d.AbstractActivityC3295p, android.app.Activity
    public void onActivityResult(int i7, int i9, Intent intent) {
        Uri data;
        n nVar = this.f6308c;
        Object obj = ((SparseArray) nVar.getValue()).get(i7);
        b bVar = (b) obj;
        if (obj == null) {
            super.onActivityResult(i7, i9, intent);
            return;
        }
        if (bVar != null) {
            switch (bVar.f6304a) {
                case 0:
                    ((A4.f) bVar.f6305b).invoke(Integer.valueOf(i9), intent);
                    break;
                default:
                    if (intent != null && (data = intent.getData()) != null) {
                        SubmitFeedbackActivity submitFeedbackActivity = (SubmitFeedbackActivity) bVar.f6305b;
                        ArrayList arrayList = submitFeedbackActivity.l().f35473d;
                        arrayList.add(new FeedbackImageModel(data));
                        RecyclerView rv = ((X2) submitFeedbackActivity.j()).f11063u;
                        Intrinsics.checkNotNullExpressionValue(rv, "rv");
                        fc.a.n(rv).q(arrayList);
                        if (submitFeedbackActivity.l().f35473d.size() == 3) {
                            ImageView add = ((X2) submitFeedbackActivity.j()).f11060r;
                            Intrinsics.checkNotNullExpressionValue(add, "add");
                            add.setVisibility(8);
                        }
                    }
                    break;
            }
        }
        ((SparseArray) nVar.getValue()).remove(i7);
    }

    @Override // androidx.fragment.app.N, d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z3;
        int i7 = 0;
        if (Build.VERSION.SDK_INT == 26 && com.facebook.appevents.g.s(this)) {
            try {
                Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
                declaredField.setAccessible(true);
                ((ActivityInfo) declaredField.get(this)).screenOrientation = -1;
                declaredField.setAccessible(false);
                z3 = true;
            } catch (Exception e2) {
                e2.printStackTrace();
                z3 = false;
            }
            y2.g.a("onCreate fixOrientation when Oreo, result = " + z3);
        }
        super.onCreate(bundle);
        int iM = m();
        DataBinderMapperImpl dataBinderMapperImpl = AbstractC3565d.f32501a;
        setContentView(iM);
        AbstractC3574m abstractC3574mB = AbstractC3565d.b((ViewGroup) getWindow().getDecorView().findViewById(R.id.content), 0, iM);
        Intrinsics.checkNotNullParameter(abstractC3574mB, "<set-?>");
        this.f6306a = abstractC3574mB;
        AbstractC3574m abstractC3574mJ = j();
        abstractC3574mJ.t(this);
        abstractC3574mJ.x(1, l());
        abstractC3574mJ.c();
        abstractC3574mJ.f32523d.setOnClickListener(new a(i7));
        if (h()) {
            return;
        }
        i();
        if (App.f19202a) {
            n();
            k();
            return;
        }
        j[] jVarArr = (j[]) Arrays.copyOf(new j[0], 0);
        Intent intent = new Intent(this, (Class<?>) LaunchActivity.class);
        if (jVarArr.length != 0) {
            com.bumptech.glide.d.A0(intent, (j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
        Intrinsics.checkNotNullParameter(intent, "<this>");
        intent.addFlags(32768);
        com.bumptech.glide.d.f0(intent);
        startActivity(intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.N, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j().y();
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onResume() {
        super.onResume();
        o(this.f6307b);
        this.f6307b = false;
    }

    public final void p(View view, boolean z3) {
        h hVarA = m.f20737a.a(this);
        Intrinsics.checkNotNullExpressionValue(hVarA, "this");
        hVarA.f20730h.f20702b = z3;
        if (z3 && !OSUtils.isMIUI6Later()) {
            OSUtils.isFlymeOS4Later();
        }
        hVarA.f20730h.getClass();
        hVarA.f20730h.getClass();
        if (view != null) {
            if (hVarA.f20732l == 0) {
                hVarA.f20732l = 1;
            }
            com.gyf.immersionbar.b bVar = hVarA.f20730h;
            bVar.f20705e = view;
            bVar.f20703c = true;
        }
        hVarA.d();
    }

    public final void r(Intent intent, b bVar) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        int iNextInt = new Random().nextInt((int) Math.pow(2.0d, 16.0d));
        ((SparseArray) this.f6308c.getValue()).put(iNextInt, bVar);
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, iNextInt, null);
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i7) {
        if (Build.VERSION.SDK_INT == 26 && com.facebook.appevents.g.s(this)) {
            y2.g.a("avoid calling setRequestedOrientation when Oreo.");
        } else {
            super.setRequestedOrientation(i7);
        }
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity
    public final void startActivityForResult(Intent intent, int i7, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, i7, bundle);
    }
}
