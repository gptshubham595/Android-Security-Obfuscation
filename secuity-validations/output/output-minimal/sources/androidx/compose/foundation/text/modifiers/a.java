package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.layout.i;
import b1.o;
import b1.q;
import d1.b0;
import d1.e0;
import d1.l;
import d1.r;
import d1.t;
import java.util.List;
import n1.d;
import n1.o2;
import p.g;
import p0.a1;
import q1.h;
import r0.c;
import x1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a extends l implements b0, r, t {
    private g C;
    private u3.l D;
    private final b E;

    public /* synthetic */ a(d dVar, o2 o2Var, h.b bVar, u3.l lVar, int i5, boolean z4, int i6, int i7, List list, u3.l lVar2, g gVar, a1 a1Var, u3.l lVar3, v3.h hVar) {
        this(dVar, o2Var, bVar, lVar, i5, z4, i6, i7, list, lVar2, gVar, a1Var, lVar3);
    }

    public final void B1(d dVar, o2 o2Var, List list, int i5, int i6, boolean z4, h.b bVar, int i7, u3.l lVar, u3.l lVar2, g gVar, a1 a1Var) {
        b bVar2 = this.E;
        bVar2.D1(bVar2.M1(a1Var, o2Var), this.E.O1(dVar), this.E.N1(o2Var, list, i5, i6, z4, bVar, i7), this.E.L1(lVar, lVar2, gVar, this.D));
        this.C = gVar;
        e0.b(this);
    }

    @Override // d1.r
    public void F(c cVar) {
        this.E.E1(cVar);
    }

    @Override // d1.b0
    public q W(i iVar, o oVar, long j5) {
        return this.E.J1(iVar, oVar, j5);
    }

    public /* synthetic */ a(d dVar, o2 o2Var, h.b bVar, u3.l lVar, int i5, boolean z4, int i6, int i7, List list, u3.l lVar2, g gVar, a1 a1Var, u3.l lVar3, int i8, v3.h hVar) {
        this(dVar, o2Var, bVar, (i8 & 8) != 0 ? null : lVar, (i8 & 16) != 0 ? s.f6093a.a() : i5, (i8 & 32) != 0 ? true : z4, (i8 & 64) != 0 ? Integer.MAX_VALUE : i6, (i8 & 128) != 0 ? 1 : i7, (i8 & 256) != 0 ? null : list, (i8 & 512) != 0 ? null : lVar2, (i8 & 1024) != 0 ? null : gVar, (i8 & 2048) != 0 ? null : a1Var, (i8 & 4096) != 0 ? null : lVar3, null);
    }

    private a(d dVar, o2 o2Var, h.b bVar, u3.l lVar, int i5, boolean z4, int i6, int i7, List list, u3.l lVar2, g gVar, a1 a1Var, u3.l lVar3) {
        this.C = gVar;
        this.D = lVar3;
        this.E = (b) w1(new b(dVar, o2Var, bVar, lVar, i5, z4, i6, i7, list, lVar2, this.C, a1Var, this.D, null));
        throw new IllegalArgumentException("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
    }

    @Override // d1.t
    public void N0(b1.i iVar) {
    }
}
