package com.applovin.impl;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class w6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Intent f16233a = new Intent();

    public w6 a(String str, String str2) {
        boolean zIsValidString = StringUtils.isValidString(str);
        boolean zIsValidString2 = StringUtils.isValidString(str2);
        if (zIsValidString && zIsValidString2) {
            this.f16233a.setDataAndType(Uri.parse(str), str2);
        } else if (zIsValidString) {
            this.f16233a.setData(Uri.parse(str));
        } else if (zIsValidString2) {
            this.f16233a.setType(str2);
        }
        return this;
    }

    public w6 b(String str) {
        if (StringUtils.isValidString(str)) {
            this.f16233a.addFlags(Integer.parseInt(str));
        }
        return this;
    }

    public Intent c(String str) {
        Intent intentCreateChooser = Intent.createChooser(this.f16233a, StringUtils.emptyIfNull(str));
        intentCreateChooser.addFlags(this.f16233a.getFlags());
        return intentCreateChooser;
    }

    public w6 d(String str) {
        if (StringUtils.isValidString(str)) {
            this.f16233a.setAction(str);
        }
        return this;
    }

    public w6 e(String str) {
        if (StringUtils.isValidString(str)) {
            this.f16233a.putExtras(JsonUtils.toBundle(JsonUtils.jsonObjectFromJsonString(str, new JSONObject())));
        }
        return this;
    }

    public w6 f(String str) {
        if (StringUtils.isValidString(str) && AbstractC1104k0.i()) {
            this.f16233a.setIdentifier(str);
        }
        return this;
    }

    public w6 g(String str) {
        if (StringUtils.isValidString(str)) {
            this.f16233a.setSelector(new Intent(str));
        }
        return this;
    }

    public w6 h(String str) {
        if (StringUtils.isValidString(str)) {
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length == 4) {
                this.f16233a.setSourceBounds(new Rect(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3])));
            }
        }
        return this;
    }

    public w6 b(String str, String str2, String str3) {
        if (StringUtils.isValidString(str)) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
            if (componentNameUnflattenFromString != null) {
                this.f16233a.setComponent(componentNameUnflattenFromString);
            }
        } else if (StringUtils.isValidString(str2) && StringUtils.isValidString(str3)) {
            this.f16233a.setClassName(str3, str2);
        } else if (StringUtils.isValidString(str3)) {
            this.f16233a.setPackage(str3);
        }
        return this;
    }

    public w6 a(String str) {
        if (StringUtils.isValidString(str)) {
            for (String str2 : str.split(",")) {
                this.f16233a.addCategory(str2);
            }
        }
        return this;
    }

    public w6 a(String str, String str2, String str3) {
        ClipData clipDataNewRawUri;
        if (StringUtils.isValidString(str)) {
            Uri uri = Uri.parse(str);
            if (StringUtils.isValidString(str2)) {
                clipDataNewRawUri = new ClipData(new ClipDescription(StringUtils.emptyIfNull(str3), new String[]{str2}), new ClipData.Item(uri));
            } else {
                clipDataNewRawUri = ClipData.newRawUri(StringUtils.emptyIfNull(str3), uri);
            }
            this.f16233a.setClipData(clipDataNewRawUri);
        }
        return this;
    }

    public Intent a() {
        return this.f16233a;
    }
}
