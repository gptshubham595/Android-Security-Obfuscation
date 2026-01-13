package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.l;
import d1.b0;
import i0.k;
import i3.x;
import m.g;
import u3.l;
import u3.p;
import v3.o;
import y1.m;
import y1.q;
import y1.r;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class e extends k.c implements b0 {
    private g A;
    private boolean B;
    private p C;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o implements l {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f112o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.l f113p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f114q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ i f115r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i5, androidx.compose.ui.layout.l lVar, int i6, i iVar) {
            super(1);
            this.f112o = i5;
            this.f113p = lVar;
            this.f114q = i6;
            this.f115r = iVar;
        }

        public final void c(l.a aVar) {
            l.a.N(aVar, this.f113p, ((m) e.this.w1().f(q.b(r.a(this.f112o - this.f113p.C0(), this.f114q - this.f113p.s0())), this.f115r.getLayoutDirection())).m(), 0.0f, 2, null);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return x.f2830a;
        }
    }

    public e(g gVar, boolean z4, p pVar) {
        this.A = gVar;
        this.B = z4;
        this.C = pVar;
    }

    @Override // d1.b0
    public b1.q W(i iVar, b1.o oVar, long j5) {
        g gVar = this.A;
        g gVar2 = g.Vertical;
        int iN = gVar != gVar2 ? 0 : y1.b.n(j5);
        g gVar3 = this.A;
        g gVar4 = g.Horizontal;
        androidx.compose.ui.layout.l lVarF = oVar.F(y1.c.a(iN, (this.A == gVar2 || !this.B) ? y1.b.l(j5) : Integer.MAX_VALUE, gVar3 == gVar4 ? y1.b.m(j5) : 0, (this.A == gVar4 || !this.B) ? y1.b.k(j5) : Integer.MAX_VALUE));
        int iL = y3.g.l(lVarF.C0(), y1.b.n(j5), y1.b.l(j5));
        int iL2 = y3.g.l(lVarF.s0(), y1.b.m(j5), y1.b.k(j5));
        return i.Z(iVar, iL, iL2, null, new a(iL, lVarF, iL2, iVar), 4, null);
    }

    public final p w1() {
        return this.C;
    }

    public final void x1(p pVar) {
        this.C = pVar;
    }

    public final void y1(g gVar) {
        this.A = gVar;
    }

    public final void z1(boolean z4) {
        this.B = z4;
    }
}
