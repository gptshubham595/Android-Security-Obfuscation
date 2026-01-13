package w;

import u3.p;
import v.l3;
import v.v;
import v.x3;
import v3.d0;
import v3.n;
import w.d;
import w.i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c extends j {

    /* renamed from: a, reason: collision with root package name */
    private final i f5643a = new i();

    /* renamed from: b, reason: collision with root package name */
    private final i f5644b = new i();

    public final void a() {
        this.f5644b.a();
        this.f5643a.a();
    }

    public final void b(u3.a aVar, int i5, v.b bVar) {
        i iVar = this.f5643a;
        d.o oVar = d.o.f5671c;
        iVar.j(oVar);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), aVar);
        iVarA.f5689c[iVarA.f5690d - iVarA.f5687a[iVarA.f5688b - 1].d()] = i5;
        i.b.b(iVarA, d.t.a(1), bVar);
        iVar.c(oVar);
        i iVar2 = this.f5644b;
        d.u uVar = d.u.f5676c;
        iVar2.j(uVar);
        i iVarA2 = i.b.a(iVar2);
        iVarA2.f5689c[iVarA2.f5690d - iVarA2.f5687a[iVarA2.f5688b - 1].d()] = i5;
        i.b.b(iVarA2, d.t.a(0), bVar);
        iVar2.c(uVar);
    }

    public final void c() {
        if (!this.f5644b.g()) {
            v.t("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.f5644b.h(this.f5643a);
    }

    public final void d(v.d dVar, x3 x3Var, l3 l3Var, f fVar) {
        if (!this.f5644b.f()) {
            v.t("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.f5643a.d(dVar, x3Var, l3Var, fVar);
    }

    public final boolean e() {
        return this.f5643a.f();
    }

    public final void f(Object obj, p pVar) {
        i iVar = this.f5643a;
        d.g0 g0Var = d.g0.f5660c;
        iVar.j(g0Var);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), obj);
        int iA = d.t.a(1);
        n.c(pVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        i.b.b(iVarA, iA, (p) d0.c(pVar, 2));
        iVar.c(g0Var);
    }
}
