package w3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class r0 extends b4.k implements b0, k0 {

    /* renamed from: g, reason: collision with root package name */
    public u0 f3701g;

    @Override // w3.b0
    public final void a() {
        u0 u0VarJ = j();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u0.f3725d;
            Object obj = atomicReferenceFieldUpdater.get(u0VarJ);
            if (obj instanceof r0) {
                if (obj != this) {
                    return;
                }
                c0 c0Var = u.f3724j;
                while (!atomicReferenceFieldUpdater.compareAndSet(u0VarJ, obj, c0Var)) {
                    if (atomicReferenceFieldUpdater.get(u0VarJ) != obj) {
                        break;
                    }
                }
                return;
            }
            if (!(obj instanceof k0) || ((k0) obj).d() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b4.k.f616d;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof b4.p) {
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                p3.g.c(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                b4.k kVar = (b4.k) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = b4.k.f618f;
                b4.p pVar = (b4.p) atomicReferenceFieldUpdater3.get(kVar);
                if (pVar == null) {
                    pVar = new b4.p(kVar);
                    atomicReferenceFieldUpdater3.set(kVar, pVar);
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, pVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        break;
                    }
                }
                kVar.f();
                return;
            }
        }
    }

    @Override // w3.k0
    public final boolean b() {
        return true;
    }

    @Override // w3.k0
    public final w0 d() {
        return null;
    }

    public n0 getParent() {
        return j();
    }

    public final u0 j() {
        u0 u0Var = this.f3701g;
        if (u0Var != null) {
            return u0Var;
        }
        p3.g.i("job");
        throw null;
    }

    public abstract boolean k();

    public abstract void l(Throwable th);

    @Override // b4.k
    public final String toString() {
        return getClass().getSimpleName() + '@' + u.e(this) + "[job@" + u.e(j()) + ']';
    }
}
