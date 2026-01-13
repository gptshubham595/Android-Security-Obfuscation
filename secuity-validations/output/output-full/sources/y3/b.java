package y3;

import b4.t;
import b4.u;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import w3.i1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b implements i1 {

    /* renamed from: d, reason: collision with root package name */
    public Object f3778d = e.f3807p;

    /* renamed from: e, reason: collision with root package name */
    public w3.g f3779e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f3780f;

    public b(c cVar) {
        this.f3780f = cVar;
    }

    @Override // w3.i1
    public final void a(k kVar, int i4) {
        w3.g gVar = this.f3779e;
        if (gVar != null) {
            gVar.a(kVar, i4);
        }
    }

    public final Object b(j3.c cVar) {
        k kVarM;
        Boolean bool;
        Object obj = this.f3778d;
        boolean z4 = true;
        if (obj == e.f3807p || obj == e.f3803l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f3786j;
            c cVar2 = this.f3780f;
            k kVar = (k) atomicReferenceFieldUpdater.get(cVar2);
            while (true) {
                cVar2.getClass();
                if (cVar2.r(c.f3781e.get(cVar2), true)) {
                    this.f3778d = e.f3803l;
                    Throwable thN = cVar2.n();
                    if (thN != null) {
                        int i4 = t.f633a;
                        throw thN;
                    }
                    z4 = false;
                } else {
                    long andIncrement = c.f3782f.getAndIncrement(cVar2);
                    long j4 = e.f3793b;
                    long j5 = andIncrement / j4;
                    int i5 = (int) (andIncrement % j4);
                    if (kVar.f632c != j5) {
                        kVarM = cVar2.m(j5, kVar);
                        if (kVarM == null) {
                            continue;
                        }
                    } else {
                        kVarM = kVar;
                    }
                    Object objZ = cVar2.z(kVarM, i5, andIncrement, null);
                    u uVar = e.f3804m;
                    if (objZ == uVar) {
                        throw new IllegalStateException("unreachable");
                    }
                    u uVar2 = e.f3806o;
                    if (objZ == uVar2) {
                        if (andIncrement < cVar2.p()) {
                            kVarM.a();
                        }
                        kVar = kVarM;
                    } else {
                        if (objZ == e.f3805n) {
                            c cVar3 = this.f3780f;
                            w3.g gVarF = w3.u.f(r3.a.D(cVar));
                            try {
                                this.f3779e = gVarF;
                                Object objZ2 = cVar3.z(kVarM, i5, andIncrement, this);
                                if (objZ2 == uVar) {
                                    a(kVarM, i5);
                                } else {
                                    if (objZ2 == uVar2) {
                                        if (andIncrement < cVar3.p()) {
                                            kVarM.a();
                                        }
                                        k kVar2 = (k) c.f3786j.get(cVar3);
                                        while (true) {
                                            if (cVar3.r(c.f3781e.get(cVar3), true)) {
                                                w3.g gVar = this.f3779e;
                                                p3.g.b(gVar);
                                                this.f3779e = null;
                                                this.f3778d = e.f3803l;
                                                Throwable thN2 = cVar2.n();
                                                if (thN2 == null) {
                                                    gVar.n(Boolean.FALSE);
                                                } else {
                                                    gVar.n(r3.a.o(thN2));
                                                }
                                            } else {
                                                long andIncrement2 = c.f3782f.getAndIncrement(cVar3);
                                                long j6 = e.f3793b;
                                                long j7 = andIncrement2 / j6;
                                                int i6 = (int) (andIncrement2 % j6);
                                                if (kVar2.f632c != j7) {
                                                    k kVarM2 = cVar3.m(j7, kVar2);
                                                    if (kVarM2 != null) {
                                                        kVar2 = kVarM2;
                                                    }
                                                }
                                                Object objZ3 = cVar3.z(kVar2, i6, andIncrement2, this);
                                                if (objZ3 == e.f3804m) {
                                                    a(kVar2, i6);
                                                    break;
                                                }
                                                if (objZ3 == e.f3806o) {
                                                    if (andIncrement2 < cVar3.p()) {
                                                        kVar2.a();
                                                    }
                                                } else {
                                                    if (objZ3 == e.f3805n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    kVar2.a();
                                                    this.f3778d = objZ3;
                                                    this.f3779e = null;
                                                    bool = Boolean.TRUE;
                                                }
                                            }
                                        }
                                    } else {
                                        kVarM.a();
                                        this.f3778d = objZ2;
                                        this.f3779e = null;
                                        bool = Boolean.TRUE;
                                    }
                                    gVarF.y(bool, gVarF.f3733f, null);
                                }
                                return gVarF.q();
                            } catch (Throwable th) {
                                gVarF.x();
                                throw th;
                            }
                        }
                        kVarM.a();
                        this.f3778d = objZ;
                    }
                }
            }
        }
        return Boolean.valueOf(z4);
    }

    public final Object c() {
        Object obj = this.f3778d;
        u uVar = e.f3807p;
        if (obj == uVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f3778d = uVar;
        if (obj != e.f3803l) {
            return obj;
        }
        Throwable thN = this.f3780f.n();
        if (thN == null) {
            thN = new l("Channel was closed");
        }
        int i4 = t.f633a;
        throw thN;
    }
}
