package B;

import android.app.Person;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z {
    public static a0 a(Person person) {
        IconCompat iconCompatA;
        CharSequence name = person.getName();
        if (person.getIcon() != null) {
            Icon icon = person.getIcon();
            PorterDuff.Mode mode = IconCompat.k;
            iconCompatA = F.c.a(icon);
        } else {
            iconCompatA = null;
        }
        String uri = person.getUri();
        String key = person.getKey();
        boolean zIsBot = person.isBot();
        boolean zIsImportant = person.isImportant();
        a0 a0Var = new a0();
        a0Var.f374a = name;
        a0Var.f375b = iconCompatA;
        a0Var.f376c = uri;
        a0Var.f377d = key;
        a0Var.f378e = zIsBot;
        a0Var.f379f = zIsImportant;
        return a0Var;
    }

    public static Person b(a0 a0Var) {
        Person.Builder name = new Person.Builder().setName(a0Var.f374a);
        Icon iconG = null;
        IconCompat iconCompat = a0Var.f375b;
        if (iconCompat != null) {
            iconCompat.getClass();
            iconG = F.c.g(iconCompat, null);
        }
        return name.setIcon(iconG).setUri(a0Var.f376c).setKey(a0Var.f377d).setBot(a0Var.f378e).setImportant(a0Var.f379f).build();
    }
}
