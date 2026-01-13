package d4;

import b4.v;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1096a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f1097b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f1098c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f1099d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f1100e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f1101f;

    static {
        String property;
        int i4 = v.f636a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f1096a = property;
        f1097b = b4.a.i("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i5 = v.f636a;
        if (i5 < 2) {
            i5 = 2;
        }
        f1098c = b4.a.j(i5, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f1099d = b4.a.j(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f1100e = TimeUnit.SECONDS.toNanos(b4.a.i("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f1101f = g.f1091a;
    }
}
