package a4;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference f54a;

    public a(d dVar) {
        n.e(dVar, "sequence");
        this.f54a = new AtomicReference(dVar);
    }

    @Override // a4.d
    public Iterator iterator() {
        d dVar = (d) this.f54a.getAndSet(null);
        if (dVar != null) {
            return dVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
