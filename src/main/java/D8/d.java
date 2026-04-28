package D8;

import android.text.TextUtils;
import com.bytedance.vodsetting.SettingsListener;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements SettingsListener {
    @Override // com.bytedance.vodsetting.SettingsListener
    public final void onNotify(String str, int i7) {
        if (TextUtils.equals("vod", str)) {
            b.a();
        }
    }
}
