package h4;

import i3.p;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    private static final StackTraceElement f2459a = new a.a().a();

    /* renamed from: b, reason: collision with root package name */
    private static final String f2460b;

    /* renamed from: c, reason: collision with root package name */
    private static final String f2461c;

    static {
        Object objA;
        Object objA2;
        try {
            p.a aVar = i3.p.f2818m;
            objA = i3.p.a(o3.a.class.getCanonicalName());
        } catch (Throwable th) {
            p.a aVar2 = i3.p.f2818m;
            objA = i3.p.a(i3.q.a(th));
        }
        if (i3.p.b(objA) != null) {
            objA = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f2460b = (String) objA;
        try {
            objA2 = i3.p.a(c0.class.getCanonicalName());
        } catch (Throwable th2) {
            p.a aVar3 = i3.p.f2818m;
            objA2 = i3.p.a(i3.q.a(th2));
        }
        if (i3.p.b(objA2) != null) {
            objA2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f2461c = (String) objA2;
    }

    public static final Throwable a(Throwable th) {
        return th;
    }
}
