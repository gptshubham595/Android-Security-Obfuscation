package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a1 {

    /* renamed from: a, reason: collision with root package name */
    private static final h4.d0 f1416a = new h4.d0("REMOVED_TASK");

    /* renamed from: b, reason: collision with root package name */
    private static final h4.d0 f1417b = new h4.d0("CLOSED_EMPTY");

    public static final long c(long j5) {
        if (j5 <= 0) {
            return 0L;
        }
        if (j5 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j5 * 1000000;
    }
}
