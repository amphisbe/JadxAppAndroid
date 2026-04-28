package com.bytedance.bdtracker;

import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class v3 extends a4 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ArrayList<String> f18014A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ArrayList<String> f18015B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f18016C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f18017D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f18018E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f18019F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f18020v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f18021w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f18022x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f18023y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f18024z;

    public v3(String str, String str2, String str3, String str4, String str5, int i7, int i9, int i10, int i11, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        super(null, "bav2b_click", true, null);
        this.f18020v = str;
        this.f18021w = str2;
        this.f18022x = str3;
        this.f18023y = str4;
        this.f18024z = str5;
        this.f18014A = arrayList;
        this.f18015B = arrayList2;
        this.f18016C = i7;
        this.f18017D = i9;
        this.f18018E = i10;
        this.f18019F = i11;
    }

    @Override // com.bytedance.bdtracker.a4
    public void k() throws JSONException {
        if (this.f17398s == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element_path", this.f18022x);
            jSONObject.put("page_key", this.f18020v);
            ArrayList<String> arrayList = this.f18015B;
            if (arrayList != null && arrayList.size() > 0) {
                jSONObject.put("positions", new JSONArray((Collection) this.f18015B));
            }
            ArrayList<String> arrayList2 = this.f18014A;
            if (arrayList2 != null && arrayList2.size() > 0) {
                jSONObject.put("texts", new JSONArray((Collection) this.f18014A));
            }
            jSONObject.put("element_width", this.f18016C);
            jSONObject.put("element_height", this.f18017D);
            jSONObject.put("touch_x", this.f18018E);
            jSONObject.put("touch_y", this.f18019F);
            jSONObject.put("page_title", this.f18021w);
            jSONObject.put("element_id", this.f18023y);
            jSONObject.put("element_type", this.f18024z);
            this.f17398s = jSONObject.toString();
        }
    }
}
