package z1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends o.d {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3972a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3973b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3974c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3975d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3976e;

    public d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f3972a = atomicReferenceFieldUpdater;
        this.f3973b = atomicReferenceFieldUpdater2;
        this.f3974c = atomicReferenceFieldUpdater3;
        this.f3975d = atomicReferenceFieldUpdater4;
        this.f3976e = atomicReferenceFieldUpdater5;
    }

    @Override // o.d
    public final boolean b(g gVar, c cVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3975d;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, cVar, c.f3970b)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == cVar);
        return false;
    }

    @Override // o.d
    public final boolean c(g gVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3976e;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == obj);
        return false;
    }

    @Override // o.d
    public final boolean d(g gVar, f fVar, f fVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3974c;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, fVar, fVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == fVar);
        return false;
    }

    @Override // o.d
    public final void v(f fVar, f fVar2) {
        this.f3973b.lazySet(fVar, fVar2);
    }

    @Override // o.d
    public final void w(f fVar, Thread thread) {
        this.f3972a.lazySet(fVar, thread);
    }
}
