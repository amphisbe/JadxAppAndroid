package com.facebook.login;

import F0.C0470q;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import com.facebook.internal.L;
import com.google.android.gms.common.Scopes;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f19860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J0.d f19861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0470q f19862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Messenger f19864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19868i;
    public final String j;

    public m(Context context, r request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        String applicationId = request.f19885d;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Context applicationContext = context.getApplicationContext();
        this.f19860a = applicationContext != null ? applicationContext : context;
        this.f19865f = 65536;
        this.f19866g = 65537;
        this.f19867h = applicationId;
        this.f19868i = 20121101;
        this.j = request.f19894o;
        this.f19861b = new J0.d(this, 2);
    }

    public final void a(Bundle result) {
        if (this.f19863d) {
            this.f19863d = false;
            C0470q c0470q = this.f19862c;
            if (c0470q == null) {
                return;
            }
            n this$0 = (n) c0470q.f2836b;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            r request = (r) c0470q.f2837c;
            Intrinsics.checkNotNullParameter(request, "$request");
            this$0.getClass();
            Intrinsics.checkNotNullParameter(request, "request");
            m mVar = this$0.f19869c;
            if (mVar != null) {
                mVar.f19862c = null;
            }
            this$0.f19869c = null;
            Z6.a aVar = this$0.d().f19915e;
            if (aVar != null) {
                View view = ((v) aVar.f8862b).f19924I;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    throw null;
                }
                view.setVisibility(8);
            }
            if (result != null) {
                List stringArrayList = result.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
                if (stringArrayList == null) {
                    stringArrayList = K9.w.f4882a;
                }
                Set<String> set = request.f19883b;
                if (set == null) {
                    set = K9.y.f4884a;
                }
                String string = result.getString("com.facebook.platform.extra.ID_TOKEN");
                if (set.contains(Scopes.OPEN_ID) && (string == null || string.length() == 0)) {
                    this$0.d().j();
                    return;
                }
                if (stringArrayList.containsAll(set)) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(result, "result");
                    String string2 = result.getString("com.facebook.platform.extra.USER_ID");
                    if (string2 != null && string2.length() != 0) {
                        this$0.t(request, result);
                        return;
                    }
                    Z6.a aVar2 = this$0.d().f19915e;
                    if (aVar2 != null) {
                        View view2 = ((v) aVar2.f8862b).f19924I;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                            throw null;
                        }
                        view2.setVisibility(0);
                    }
                    String string3 = result.getString("com.facebook.platform.extra.ACCESS_TOKEN");
                    if (string3 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    L.r(new a2.f(4, result, this$0, request), string3);
                    return;
                }
                HashSet hashSet = new HashSet();
                for (String str : set) {
                    if (!stringArrayList.contains(str)) {
                        hashSet.add(str);
                    }
                }
                if (!hashSet.isEmpty()) {
                    this$0.a("new_permissions", TextUtils.join(",", hashSet));
                }
                Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
                request.f19883b = hashSet;
            }
            this$0.d().j();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder service) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(service, "service");
        this.f19864e = new Messenger(service);
        Bundle data = new Bundle();
        data.putString("com.facebook.platform.extra.APPLICATION_ID", this.f19867h);
        String str = this.j;
        if (str != null) {
            data.putString("com.facebook.platform.extra.NONCE", str);
        }
        Intrinsics.checkNotNullParameter(data, "data");
        Message messageObtain = Message.obtain((Handler) null, this.f19865f);
        messageObtain.arg1 = this.f19868i;
        messageObtain.setData(data);
        messageObtain.replyTo = new Messenger(this.f19861b);
        try {
            Messenger messenger = this.f19864e;
            if (messenger == null) {
                return;
            }
            messenger.send(messageObtain);
        } catch (RemoteException unused) {
            a(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f19864e = null;
        try {
            this.f19860a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
