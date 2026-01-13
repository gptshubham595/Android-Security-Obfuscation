package j4;

import h4.e0;
import h4.g0;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final String f3006a = e0.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* renamed from: b, reason: collision with root package name */
    public static final long f3007b = g0.f("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* renamed from: c, reason: collision with root package name */
    public static final int f3008c = g0.e("kotlinx.coroutines.scheduler.core.pool.size", y3.g.e(e0.a(), 2), 1, 0, 8, null);

    /* renamed from: d, reason: collision with root package name */
    public static final int f3009d = g0.e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);

    /* renamed from: e, reason: collision with root package name */
    public static final long f3010e = TimeUnit.SECONDS.toNanos(g0.f("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    /* renamed from: f, reason: collision with root package name */
    public static g f3011f = e.f2997a;

    public static final h b(Runnable runnable, long j5, boolean z4) {
        return new i(runnable, j5, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String c(boolean z4) {
        return z4 ? "Blocking" : "Non-blocking";
    }
}
