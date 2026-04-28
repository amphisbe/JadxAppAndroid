package Ob;

import android.graphics.Paint;
import android.graphics.Rect;
import android.widget.TextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends TextView implements Mb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6176b;

    @Override // Mb.b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) (((fontMetrics.bottom - fontMetrics.top) / 2.0f) + (getHeight() / 2));
    }

    @Override // Mb.b
    public int getContentLeft() {
        String string;
        Rect rect = new Rect();
        if (getText().toString().contains("\n")) {
            string = "";
            for (String str : getText().toString().split("\\n")) {
                if (str.length() > string.length()) {
                    string = str;
                }
            }
        } else {
            string = getText().toString();
        }
        getPaint().getTextBounds(string, 0, string.length(), rect);
        return ((getWidth() / 2) + getLeft()) - (rect.width() / 2);
    }

    @Override // Mb.b
    public int getContentRight() {
        String string;
        Rect rect = new Rect();
        if (getText().toString().contains("\n")) {
            string = "";
            for (String str : getText().toString().split("\\n")) {
                if (str.length() > string.length()) {
                    string = str;
                }
            }
        } else {
            string = getText().toString();
        }
        getPaint().getTextBounds(string, 0, string.length(), rect);
        return (rect.width() / 2) + (getWidth() / 2) + getLeft();
    }

    @Override // Mb.b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public int getNormalColor() {
        return this.f6176b;
    }

    public int getSelectedColor() {
        return this.f6175a;
    }

    public void setNormalColor(int i7) {
        this.f6176b = i7;
    }

    public void setSelectedColor(int i7) {
        this.f6175a = i7;
    }
}
