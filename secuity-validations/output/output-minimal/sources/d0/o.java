package d0;

import i3.x;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference f1552a = new AtomicReference(p.f1555a);

    /* renamed from: b, reason: collision with root package name */
    private final Object f1553b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private Object f1554c;

    public final Object a() {
        long jA = t.a();
        return jA == s.a() ? this.f1554c : ((r) this.f1552a.get()).b(jA);
    }

    public final void b(Object obj) {
        long jA = t.a();
        if (jA == s.a()) {
            this.f1554c = obj;
            return;
        }
        synchronized (this.f1553b) {
            r rVar = (r) this.f1552a.get();
            if (rVar.d(jA, obj)) {
                return;
            }
            this.f1552a.set(rVar.c(jA, obj));
            x xVar = x.f2830a;
        }
    }
}
