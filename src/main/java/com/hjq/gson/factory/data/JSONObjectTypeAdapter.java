package com.hjq.gson.factory.data;

import com.google.gson.H;
import com.google.gson.internal.bind.Y;
import com.google.gson.s;
import com.google.gson.v;
import g7.C3517a;
import g7.C3519c;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class JSONObjectTypeAdapter extends H {
    private static final H PROXY = Y.f20574z;

    @Override // com.google.gson.H
    public JSONObject read(C3517a c3517a) throws IOException {
        s sVar = (s) PROXY.read(c3517a);
        sVar.getClass();
        if (!(sVar instanceof v)) {
            return null;
        }
        try {
            return new JSONObject(sVar.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.google.gson.H
    public void write(C3519c c3519c, JSONObject jSONObject) throws IOException {
        if (jSONObject == null) {
            c3519c.q();
        } else {
            H h9 = PROXY;
            h9.write(c3519c, h9.fromJson(jSONObject.toString()));
        }
    }
}
