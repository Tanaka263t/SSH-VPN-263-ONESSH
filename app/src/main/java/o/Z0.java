package o;

import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import net.onessh.onex.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z0 {
    public static final ArrayDeque a = new ArrayDeque();
    public static final ArrayList b = new ArrayList();
    public static volatile String c = "stopped";
    public static volatile long d = 0L;
    public static final SimpleDateFormat e = new SimpleDateFormat("HH:mm:ss", Locale.US);

    public static synchronized String a() {
        StringBuilder sb;
        try {
            sb = new StringBuilder();
            Iterator it = a.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append('\n');
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    public static void b(String str) {
        String str2;
        synchronized (Z0.class) {
            try {
                str2 = e.format(new Date()) + "  " + str;
                a.addLast(str2);
                while (true) {
                    ArrayDeque arrayDeque = a;
                    if (arrayDeque.size() <= 300) {
                        break;
                    } else {
                        arrayDeque.removeFirst();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = d().iterator();
        while (it.hasNext()) {
            MainActivity mainActivity = (MainActivity) ((Y0) it.next());
            mainActivity.e.post(new RunnableC0011f0(mainActivity, str2, 1));
        }
    }

    public static void c(String str) {
        if ("connected".equals(str) && !"connected".equals(c)) {
            d = System.currentTimeMillis();
        }
        if (!"connected".equals(str)) {
            d = 0L;
        }
        c = str;
        Iterator it = d().iterator();
        while (it.hasNext()) {
            MainActivity mainActivity = (MainActivity) ((Y0) it.next());
            mainActivity.e.post(new RunnableC0011f0(mainActivity, str, 0));
        }
    }

    public static synchronized ArrayList d() {
        return new ArrayList(b);
    }
}
