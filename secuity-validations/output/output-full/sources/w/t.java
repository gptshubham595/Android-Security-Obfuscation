package w;

import b1.d1;
import v.c2;
import v.f2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final t f3621c = new t(0, 3, 1);

    @Override // w.i0
    public final void a(k0 k0Var, v.c cVar, f2 f2Var, d0.l lVar, j0 j0Var) {
        d1 d1Var;
        c2 c2Var = (c2) k0Var.b(1);
        v.a aVar = (v.a) k0Var.b(0);
        c cVar2 = (c) k0Var.b(2);
        f2 f2VarD = c2Var.d();
        if (j0Var != null) {
            try {
                d1Var = new d1(15, j0Var, f2Var);
            } catch (Throwable th) {
                f2VarD.e(false);
                throw th;
            }
        } else {
            d1Var = null;
        }
        if (!cVar2.f3582b.D()) {
            v.s.c("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        cVar2.f3581a.C(cVar, f2VarD, lVar, d1Var);
        f2VarD.e(true);
        f2Var.d();
        aVar.getClass();
        f2Var.z(c2Var, c2Var.a(aVar));
        f2Var.k();
    }
}
