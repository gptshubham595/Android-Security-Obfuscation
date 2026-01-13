package w3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class p0 extends u0 {

    /* renamed from: f, reason: collision with root package name */
    public final boolean f3698f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(n0 n0Var) {
        super(true);
        boolean z4 = true;
        K(n0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u0.f3726e;
        j jVar = (j) atomicReferenceFieldUpdater.get(this);
        k kVar = jVar instanceof k ? (k) jVar : null;
        if (kVar == null) {
            z4 = false;
            break;
        }
        u0 u0VarJ = kVar.j();
        while (!u0VarJ.F()) {
            j jVar2 = (j) atomicReferenceFieldUpdater.get(u0VarJ);
            k kVar2 = jVar2 instanceof k ? (k) jVar2 : null;
            if (kVar2 == null) {
                z4 = false;
                break;
            }
            u0VarJ = kVar2.j();
        }
        this.f3698f = z4;
    }

    @Override // w3.u0
    public final boolean F() {
        return this.f3698f;
    }

    @Override // w3.u0
    public final boolean G() {
        return true;
    }
}
