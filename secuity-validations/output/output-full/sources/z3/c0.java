package z3;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c0 extends a4.d {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f4007a = new AtomicReference(null);

    @Override // a4.d
    public final boolean a(a4.b bVar) {
        AtomicReference atomicReference = this.f4007a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(s.f4055b);
        return true;
    }

    @Override // a4.d
    public final h3.d[] b(a4.b bVar) {
        this.f4007a.set(null);
        return a4.c.f63a;
    }
}
