package g2;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static long f2289a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f2290b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f2291c;

    /* renamed from: d, reason: collision with root package name */
    private static Method f2292d;

    /* renamed from: e, reason: collision with root package name */
    private static Method f2293e;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f2289a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f2290b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f2291c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f2292d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f2293e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e5) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e5);
            }
        }
    }

    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }
}
