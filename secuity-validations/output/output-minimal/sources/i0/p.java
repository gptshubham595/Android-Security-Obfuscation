package i0;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class p {
    public static AtomicReference a() {
        return b(new AtomicReference(null));
    }

    public static final Object c(AtomicReference atomicReference) {
        e.b.a(atomicReference.get());
        return null;
    }

    private static AtomicReference b(AtomicReference atomicReference) {
        return atomicReference;
    }
}
