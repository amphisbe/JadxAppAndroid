package com.applovin.impl;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o7 implements d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f15164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f15165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Uri f15167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f15168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h7 f15169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f15170g;

    private o7() {
        this.f15164a = Collections.emptyList();
        this.f15165b = Collections.emptyList();
        this.f15168e = new HashSet();
        this.f15170g = new HashMap();
    }

    public static o7 a(c8 c8Var, o7 o7Var, f7 f7Var, com.applovin.impl.sdk.k kVar) {
        c8 c8VarC;
        h7 h7VarA;
        List listA;
        c8 c8VarC2;
        List listA2;
        c8 c8VarC3;
        int iA;
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (f7Var == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (o7Var == null) {
            try {
                o7Var = new o7(f7Var);
            } catch (Throwable th) {
                kVar.O();
                if (com.applovin.impl.sdk.o.a()) {
                    kVar.O().a("VastVideoCreative", "Error occurred while initializing", th);
                }
                kVar.E().a("VastVideoCreative", th);
                return null;
            }
        }
        if (o7Var.f15166c == 0 && (c8VarC3 = c8Var.c("Duration")) != null && (iA = a(c8VarC3.d(), kVar)) > 0) {
            o7Var.f15166c = iA;
        }
        c8 c8VarC4 = c8Var.c("MediaFiles");
        if (c8VarC4 != null && (listA2 = a(c8VarC4, kVar)) != null && listA2.size() > 0) {
            List list = o7Var.f15164a;
            if (list != null) {
                listA2.addAll(list);
            }
            o7Var.f15164a = listA2;
        }
        c8 c8VarC5 = c8Var.c("VideoClicks");
        if (c8VarC5 != null) {
            if (o7Var.f15167d == null && (c8VarC2 = c8VarC5.c("ClickThrough")) != null) {
                String strD = c8VarC2.d();
                if (StringUtils.isValidString(strD)) {
                    o7Var.f15167d = Uri.parse(strD);
                }
            }
            n7.a(c8VarC5.a("ClickTracking"), o7Var.f15168e, f7Var, kVar);
        }
        c8 c8VarC6 = c8Var.c("Icons");
        if (c8VarC6 != null && (h7VarA = h7.a((c8VarC = c8VarC6.c("Icon")), kVar)) != null) {
            c8 c8VarC7 = c8VarC.c("IconClicks");
            if (c8VarC7 != null && (listA = c8VarC7.a("IconClickTracking")) != null) {
                n7.a(listA, h7VarA.f14079a, f7Var, kVar);
            }
            List listA3 = c8VarC.a("IconViewTracking");
            if (listA3 != null) {
                n7.a(listA3, h7VarA.f14080b, f7Var, kVar);
            }
            o7Var.f15169f = h7VarA;
        }
        n7.a(c8Var, o7Var.f15170g, f7Var, kVar);
        return o7Var;
    }

    public Uri c() {
        return this.f15167d;
    }

    public int d() {
        return this.f15166c;
    }

    public Map e() {
        return this.f15170g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o7)) {
            return false;
        }
        o7 o7Var = (o7) obj;
        if (this.f15166c != o7Var.f15166c) {
            return false;
        }
        List list = this.f15164a;
        if (list == null ? o7Var.f15164a != null : !list.equals(o7Var.f15164a)) {
            return false;
        }
        Uri uri = this.f15167d;
        if (uri == null ? o7Var.f15167d != null : !uri.equals(o7Var.f15167d)) {
            return false;
        }
        Set set = this.f15168e;
        if (set == null ? o7Var.f15168e != null : !set.equals(o7Var.f15168e)) {
            return false;
        }
        Map map = this.f15170g;
        Map map2 = o7Var.f15170g;
        return map != null ? map.equals(map2) : map2 == null;
    }

    public h7 f() {
        return this.f15169f;
    }

    public List g() {
        return this.f15164a;
    }

    public int hashCode() {
        List list = this.f15164a;
        int iHashCode = (((list != null ? list.hashCode() : 0) * 31) + this.f15166c) * 31;
        Uri uri = this.f15167d;
        int iHashCode2 = (iHashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        Set set = this.f15168e;
        int iHashCode3 = (iHashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map map = this.f15170g;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "VastVideoCreative{videoFiles=" + this.f15164a + ", durationSeconds=" + this.f15166c + ", destinationUri=" + this.f15167d + ", clickTrackers=" + this.f15168e + ", eventTrackers=" + this.f15170g + ", industryIcon=" + this.f15169f + '}';
    }

    public Set b() {
        return this.f15168e;
    }

    private o7(f7 f7Var) {
        this.f15164a = Collections.emptyList();
        this.f15165b = Collections.emptyList();
        this.f15168e = new HashSet();
        this.f15170g = new HashMap();
        this.f15165b = f7Var.f();
    }

    private static int a(String str, com.applovin.impl.sdk.k kVar) {
        try {
            List<String> listExplode = CollectionUtils.explode(str, ":");
            if (listExplode.size() == 3) {
                return (int) (TimeUnit.HOURS.toSeconds(StringUtils.parseInt(listExplode.get(0))) + TimeUnit.MINUTES.toSeconds(StringUtils.parseInt(listExplode.get(1))) + ((long) StringUtils.parseInt(listExplode.get(2))));
            }
        } catch (Throwable unused) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().b("VastVideoCreative", "Unable to parse duration from \"" + str + "\"");
            }
        }
        return 0;
    }

    private static List a(c8 c8Var, com.applovin.impl.sdk.k kVar) {
        List listA = c8Var.a("MediaFile");
        ArrayList arrayList = new ArrayList(listA.size());
        List<String> listExplode = CollectionUtils.explode((String) kVar.a(l4.f14585t4));
        List<String> listExplode2 = CollectionUtils.explode((String) kVar.a(l4.f14578s4));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            p7 p7VarA = p7.a((c8) it.next(), kVar);
            if (p7VarA != null) {
                try {
                    String strC = p7VarA.c();
                    if (StringUtils.isValidString(strC) && !listExplode.contains(strC)) {
                        arrayList.add(p7VarA);
                    } else {
                        if (((Boolean) kVar.a(l4.f14593u4)).booleanValue()) {
                            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(p7VarA.e().toString());
                            if (StringUtils.isValidString(fileExtensionFromUrl) && !listExplode2.contains(fileExtensionFromUrl)) {
                                arrayList.add(p7VarA);
                            }
                        }
                        kVar.O();
                        if (com.applovin.impl.sdk.o.a()) {
                            kVar.O().k("VastVideoCreative", "Video file not supported: " + p7VarA);
                        }
                    }
                } catch (Throwable th) {
                    kVar.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        kVar.O().a("VastVideoCreative", "Failed to validate video file: " + p7VarA, th);
                    }
                }
            }
        }
        return arrayList;
    }

    public p7 a(long j) {
        List list = this.f15164a;
        p7 p7Var = null;
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        for (String str : this.f15165b) {
            for (p7 p7Var2 : this.f15164a) {
                String strC = p7Var2.c();
                if (StringUtils.isValidString(strC) && str.equalsIgnoreCase(strC)) {
                    arrayList.add(p7Var2);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        List<p7> list2 = arrayList;
        if (zIsEmpty) {
            list2 = this.f15164a;
        }
        Collections.sort(list2, new B6.a(11));
        for (p7 p7Var3 : list2) {
            if (p7Var3.b() > j) {
                break;
            }
            p7Var = p7Var3;
        }
        return p7Var != null ? p7Var : (p7) list2.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(p7 p7Var, p7 p7Var2) {
        return Long.compare(p7Var.b(), p7Var2.b());
    }

    public static o7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        o7 o7Var = new o7();
        JSONArray jSONArrayU = Z1.a.u("video_files", jSONObject);
        o7Var.f15164a = new ArrayList();
        for (int i7 = 0; i7 < jSONArrayU.length(); i7++) {
            p7 p7VarA = p7.a(JsonUtils.getJSONObject(jSONArrayU, i7, (JSONObject) null), kVar);
            if (p7VarA != null) {
                o7Var.f15164a.add(p7VarA);
            }
        }
        o7Var.f15165b = JsonUtils.getStringList(jSONObject, "preferred_video_file_types", Collections.emptyList());
        o7Var.f15166c = JsonUtils.getInt(jSONObject, "duration_seconds", 0);
        String string = JsonUtils.getString(jSONObject, "destination_uri", null);
        o7Var.f15167d = StringUtils.isValidString(string) ? Uri.parse(string) : null;
        JSONArray jSONArrayU2 = Z1.a.u("click_trackers", jSONObject);
        for (int i9 = 0; i9 < jSONArrayU2.length(); i9++) {
            l7 l7VarA = l7.a(JsonUtils.getJSONObject(jSONArrayU2, i9, (JSONObject) null), kVar);
            if (l7VarA != null) {
                o7Var.f15168e.add(l7VarA);
            }
        }
        o7Var.f15169f = h7.a(JsonUtils.getJSONObject(jSONObject, "industry_icon", (JSONObject) null), kVar);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "event_trackers", new JSONObject());
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            HashSet hashSet = new HashSet();
            String next = itKeys.next();
            JSONArray jSONArrayU3 = Z1.a.u(next, jSONObject2);
            for (int i10 = 0; i10 < jSONArrayU3.length(); i10++) {
                l7 l7VarA2 = l7.a(JsonUtils.getJSONObject(jSONArrayU3, i10, (JSONObject) null), kVar);
                if (l7VarA2 != null) {
                    hashSet.add(l7VarA2);
                }
            }
            o7Var.f15170g.put(next, hashSet);
        }
        return o7Var;
    }

    @Override // com.applovin.impl.d4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        List list = this.f15164a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((p7) it.next()).a());
            }
        }
        JsonUtils.putJsonArray(jSONObject, "video_files", jSONArray);
        JsonUtils.putJsonArray(jSONObject, "preferred_video_file_types", new JSONArray((Collection) this.f15165b));
        JsonUtils.putInt(jSONObject, "duration_seconds", this.f15166c);
        Uri uri = this.f15167d;
        JsonUtils.putString(jSONObject, "destination_uri", uri == null ? null : uri.toString());
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = this.f15168e.iterator();
        while (it2.hasNext()) {
            jSONArray2.put(((l7) it2.next()).a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray2);
        h7 h7Var = this.f15169f;
        if (h7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "industry_icon", h7Var.a());
        }
        JSONObject jSONObject2 = new JSONObject();
        for (String str : this.f15170g.keySet()) {
            Set set = (Set) this.f15170g.get(str);
            if (set != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put(((l7) it3.next()).a());
                }
                JsonUtils.putJsonArray(jSONObject2, str, jSONArray3);
            }
        }
        JsonUtils.putJSONObject(jSONObject, "event_trackers", jSONObject2);
        return jSONObject;
    }
}
