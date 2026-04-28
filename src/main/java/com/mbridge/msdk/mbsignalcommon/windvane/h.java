package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.mbsignalcommon.mapping.b;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class h implements b, Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Pattern f26732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f26733b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f26735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected WindVaneWebView f26736e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f26734c = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Handler f26737f = new Handler(Looper.getMainLooper(), this);

    public h(Context context) {
        this.f26735d = context;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.b
    public void a(WindVaneWebView windVaneWebView) {
        this.f26736e = windVaneWebView;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.b
    public boolean b(String str) {
        if (!i.f(str)) {
            return false;
        }
        a(i.c(str));
        d(str);
        return true;
    }

    public a c(String str) {
        if (str == null) {
            return null;
        }
        a aVarA = com.mbridge.msdk.mbsignalcommon.mraid.c.a(this.f26736e, str);
        if (aVarA != null) {
            aVarA.f26708b = this.f26736e;
            return aVarA;
        }
        Matcher matcher = this.f26732a.matcher(str);
        if (matcher.matches()) {
            a aVar = new a();
            int iGroupCount = matcher.groupCount();
            if (iGroupCount >= 5) {
                aVar.f26712f = matcher.group(5);
            }
            if (iGroupCount >= 3) {
                aVar.f26710d = matcher.group(1);
                aVar.f26713g = matcher.group(2);
                String strGroup = matcher.group(3);
                aVar.f26711e = strGroup;
                HashMap<String, String> map = com.mbridge.msdk.mbsignalcommon.base.e.k;
                if (map != null && map.containsKey(strGroup)) {
                    aVar.f26711e = com.mbridge.msdk.mbsignalcommon.base.e.k.get(aVar.f26711e);
                }
                aVar.f26708b = this.f26736e;
                return aVar;
            }
        }
        return null;
    }

    public void d(String str) {
        this.f26733b = str;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        a aVar = (a) message.obj;
        if (aVar == null) {
            return false;
        }
        try {
            if (message.what == 1) {
                Object obj = aVar.f26709c;
                b.C0243b c0243b = aVar.f26707a;
                if (c0243b != null && obj != null) {
                    c0243b.a(obj, aVar, TextUtils.isEmpty(aVar.f26712f) ? JsonUtils.EMPTY_JSON : aVar.f26712f);
                }
                return true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.b
    public void a(String str) {
        a aVarC;
        if (TextUtils.isEmpty(str) || (aVarC = c(str)) == null) {
            return;
        }
        a(aVarC);
    }

    public void a(a aVar) {
        WindVaneWebView windVaneWebView = aVar.f26708b;
        Object jsObject = windVaneWebView == null ? null : windVaneWebView.getJsObject(aVar.f26710d);
        if (jsObject == null) {
            return;
        }
        try {
            b.C0243b c0243bA = com.mbridge.msdk.mbsignalcommon.mapping.b.a(this.f26735d.getClassLoader(), jsObject.getClass().getName()).a(aVar.f26711e, Object.class, String.class);
            c0243bA.a();
            if (jsObject instanceof g) {
                aVar.f26707a = c0243bA;
                aVar.f26709c = jsObject;
                a(1, aVar);
            }
        } catch (com.mbridge.msdk.mbsignalcommon.mapping.a e2) {
            e2.printStackTrace();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void a(int i7, a aVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i7;
        messageObtain.obj = aVar;
        this.f26737f.sendMessage(messageObtain);
    }

    public void a(Pattern pattern) {
        this.f26732a = pattern;
    }
}
