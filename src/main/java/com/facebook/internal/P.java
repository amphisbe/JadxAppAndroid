package com.facebook.internal;

import android.app.ProgressDialog;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import com.facebook.C1135a;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class P extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f19656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Exception[] f19657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T f19658d;

    public P(T this$0, String action, Bundle parameters) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.f19658d = this$0;
        this.f19655a = action;
        this.f19656b = parameters;
        this.f19657c = new Exception[0];
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [com.facebook.internal.O] */
    public final String[] a(Void... p02) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            if (Y4.a.b(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(p02, "p0");
                String[] stringArray = this.f19656b.getStringArray("media");
                if (stringArray == null) {
                    return null;
                }
                final String[] strArr = new String[stringArray.length];
                this.f19657c = new Exception[stringArray.length];
                final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                Date date = C1135a.f19453l;
                C1135a c1135aU = android.support.v4.media.session.a.u();
                try {
                    int length = stringArray.length - 1;
                    if (length >= 0) {
                        final int i7 = 0;
                        while (true) {
                            int i9 = i7 + 1;
                            if (isCancelled()) {
                                Iterator it = concurrentLinkedQueue.iterator();
                                while (it.hasNext()) {
                                    ((com.facebook.D) it.next()).cancel(true);
                                }
                                return null;
                            }
                            Uri uri = Uri.parse(stringArray[i7]);
                            if (L.E(uri)) {
                                strArr[i7] = uri.toString();
                                countDownLatch.countDown();
                            } else {
                                ?? r10 = new com.facebook.z() { // from class: com.facebook.internal.O
                                    @Override // com.facebook.z
                                    public final void a(com.facebook.F response) {
                                        com.facebook.t tVar;
                                        String str;
                                        int i10 = i7;
                                        String[] results = strArr;
                                        Intrinsics.checkNotNullParameter(results, "$results");
                                        P this$0 = this;
                                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                                        CountDownLatch latch = countDownLatch;
                                        Intrinsics.checkNotNullParameter(latch, "$latch");
                                        Intrinsics.checkNotNullParameter(response, "response");
                                        try {
                                            tVar = response.f19417c;
                                            str = "Error staging photo.";
                                        } catch (Exception e2) {
                                            this$0.f19657c[i10] = e2;
                                        }
                                        if (tVar != null) {
                                            String strA = tVar.a();
                                            if (strA != null) {
                                                str = strA;
                                            }
                                            throw new com.facebook.q(response, str);
                                        }
                                        JSONObject jSONObject = response.f19416b;
                                        if (jSONObject == null) {
                                            throw new com.facebook.p("Error staging photo.");
                                        }
                                        String strOptString = jSONObject.optString(VideoThumbInfo.KEY_URI);
                                        if (strOptString == null) {
                                            throw new com.facebook.p("Error staging photo.");
                                        }
                                        results[i10] = strOptString;
                                        latch.countDown();
                                    }
                                };
                                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                                concurrentLinkedQueue.add(Yb.l.Z(c1135aU, uri, r10).d());
                            }
                            if (i9 > length) {
                                break;
                            }
                            i7 = i9;
                        }
                    }
                    countDownLatch.await();
                    return strArr;
                } catch (Exception unused) {
                    Iterator it2 = concurrentLinkedQueue.iterator();
                    while (it2.hasNext()) {
                        ((com.facebook.D) it2.next()).cancel(true);
                    }
                    return null;
                }
            } catch (Throwable th) {
                Y4.a.a(this, th);
                return null;
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return null;
        }
    }

    public final void b(String[] strArr) {
        Bundle bundle = this.f19656b;
        T t10 = this.f19658d;
        if (Y4.a.b(this)) {
            return;
        }
        try {
            if (Y4.a.b(this)) {
                return;
            }
            try {
                ProgressDialog progressDialog = t10.f19665e;
                if (progressDialog != null) {
                    progressDialog.dismiss();
                }
                Exception[] excArr = this.f19657c;
                int length = excArr.length;
                int i7 = 0;
                while (i7 < length) {
                    Exception exc = excArr[i7];
                    i7++;
                    if (exc != null) {
                        t10.e(exc);
                        return;
                    }
                }
                if (strArr == null) {
                    t10.e(new com.facebook.p("Failed to stage photos for web dialog"));
                    return;
                }
                List listI = Yb.d.I(strArr);
                if (listI.contains(null)) {
                    t10.e(new com.facebook.p("Failed to stage photos for web dialog"));
                    return;
                }
                L.J(bundle, new JSONArray((Collection) listI));
                t10.f19661a = L.b(L.q(), com.facebook.v.d() + "/dialog/" + this.f19655a, bundle).toString();
                ImageView imageView = t10.f19666f;
                if (imageView == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                t10.f((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
            } catch (Throwable th) {
                Y4.a.a(this, th);
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            if (Y4.a.b(this)) {
                return null;
            }
            try {
                return a((Void[]) objArr);
            } catch (Throwable th) {
                Y4.a.a(this, th);
                return null;
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            if (Y4.a.b(this)) {
                return;
            }
            try {
                b((String[]) obj);
            } catch (Throwable th) {
                Y4.a.a(this, th);
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }
}
