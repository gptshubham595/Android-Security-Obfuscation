package j3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: e, reason: collision with root package name */
    public final h3.i f1845e;

    /* renamed from: f, reason: collision with root package name */
    public transient h3.d f1846f;

    public c(h3.d dVar, h3.i iVar) {
        super(dVar);
        this.f1845e = iVar;
    }

    @Override // h3.d
    public h3.i j() {
        h3.i iVar = this.f1845e;
        p3.g.b(iVar);
        return iVar;
    }

    @Override // j3.a
    public void m() {
        h3.d dVar = this.f1846f;
        if (dVar != null && dVar != this) {
            h3.g gVarC = j().c(h3.e.f1456d);
            p3.g.b(gVarC);
            b4.f fVar = (b4.f) dVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b4.f.f601k;
            while (atomicReferenceFieldUpdater.get(fVar) == b4.a.f591c) {
            }
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            w3.g gVar = obj instanceof w3.g ? (w3.g) obj : null;
            if (gVar != null) {
                gVar.o();
            }
        }
        this.f1846f = b.f1844d;
    }

    public c(h3.d dVar) {
        this(dVar, dVar != null ? dVar.j() : null);
    }
}
