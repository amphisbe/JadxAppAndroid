package com.hjq.gson.factory.data;

import com.google.gson.H;
import com.google.gson.internal.bind.Y;
import com.google.gson.r;
import com.google.gson.s;
import g7.C3517a;
import g7.C3519c;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class JSONArrayTypeAdapter extends H {
    private static final H PROXY = Y.f20574z;

    @Override // com.google.gson.H
    public JSONArray read(C3517a c3517a) throws IOException {
        s sVar = (s) PROXY.read(c3517a);
        sVar.getClass();
        if (!(sVar instanceof r)) {
            return null;
        }
        try {
            return new JSONArray(sVar.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.google.gson.H
    public void write(C3519c c3519c, JSONArray jSONArray) throws IOException {
        if (jSONArray == null) {
            c3519c.q();
        } else {
            H h9 = PROXY;
            h9.write(c3519c, h9.fromJson(jSONArray.toString()));
        }
    }
}
