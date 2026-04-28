package com.bytedance.bdtracker;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class x1 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f18061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q1 f18062f;

    public x1(Context context, q1 q1Var) {
        super(false, false);
        this.f18061e = context;
        this.f18062f = q1Var;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "Gaid";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        if (!this.f18062f.f17881c.isGaidEnabled()) {
            return true;
        }
        String googleAid = this.f18062f.f17881c.getGoogleAid();
        if (TextUtils.isEmpty(googleAid)) {
            try {
                googleAid = p4.a(this.f18061e, this.f18062f);
            } catch (InterruptedException | ExecutionException | Exception unused) {
            } catch (TimeoutException e2) {
                LoggerImpl.global().error("Query Gaid Timeout", e2, new Object[0]);
            }
        }
        s1.a(jSONObject, "google_aid", googleAid);
        return true;
    }
}
