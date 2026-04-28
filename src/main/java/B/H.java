package B;

import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class H {
    public static J a(Notification.BubbleMetadata bubbleMetadata) {
        I i7;
        if (bubbleMetadata == null) {
            return null;
        }
        if (bubbleMetadata.getShortcutId() != null) {
            String shortcutId = bubbleMetadata.getShortcutId();
            i7 = new I();
            if (TextUtils.isEmpty(shortcutId)) {
                throw new NullPointerException("Bubble requires a non-null shortcut id");
            }
            i7.f347a = shortcutId;
        } else {
            PendingIntent intent = bubbleMetadata.getIntent();
            Icon icon = bubbleMetadata.getIcon();
            PorterDuff.Mode mode = IconCompat.k;
            IconCompat iconCompatA = F.c.a(icon);
            i7 = new I();
            if (intent == null) {
                throw new NullPointerException("Bubble requires non-null pending intent");
            }
            i7.f351e = intent;
            i7.f353g = iconCompatA;
        }
        i7.c(1, bubbleMetadata.getAutoExpandBubble());
        i7.f352f = bubbleMetadata.getDeleteIntent();
        i7.c(2, bubbleMetadata.isNotificationSuppressed());
        if (bubbleMetadata.getDesiredHeight() != 0) {
            i7.f348b = Math.max(bubbleMetadata.getDesiredHeight(), 0);
            i7.f349c = 0;
        }
        if (bubbleMetadata.getDesiredHeightResId() != 0) {
            i7.f349c = bubbleMetadata.getDesiredHeightResId();
            i7.f348b = 0;
        }
        PendingIntent pendingIntent = (PendingIntent) i7.f351e;
        String str = i7.f347a;
        if (str == null && pendingIntent == null) {
            throw new NullPointerException("Must supply pending intent or shortcut to bubble");
        }
        IconCompat iconCompat = (IconCompat) i7.f353g;
        if (str == null && iconCompat == null) {
            throw new NullPointerException("Must supply an icon or shortcut for the bubble");
        }
        return new J();
    }
}
