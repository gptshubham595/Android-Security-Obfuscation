package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.l;
import b1.q;
import d1.b0;
import i0.k;
import i3.x;
import m.g;
import u3.l;
import v3.o;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class a extends k.c implements b0 {
    private g A;
    private float B;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: androidx.compose.foundation.layout.a$a, reason: collision with other inner class name */
    static final class C0003a extends o implements l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.l f97n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0003a(androidx.compose.ui.layout.l lVar) {
            super(1);
            this.f97n = lVar;
        }

        public final void c(l.a aVar) {
            l.a.T(aVar, this.f97n, 0, 0, 0.0f, 4, null);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return x.f2830a;
        }
    }

    public a(g gVar, float f5) {
        this.A = gVar;
        this.B = f5;
    }

    @Override // d1.b0
    public q W(i iVar, b1.o oVar, long j5) {
        int iN;
        int iL;
        int iK;
        int iL2;
        if (!y1.b.h(j5) || this.A == g.Vertical) {
            iN = y1.b.n(j5);
            iL = y1.b.l(j5);
        } else {
            iN = y3.g.l(Math.round(y1.b.l(j5) * this.B), y1.b.n(j5), y1.b.l(j5));
            iL = iN;
        }
        if (!y1.b.g(j5) || this.A == g.Horizontal) {
            int iM = y1.b.m(j5);
            iK = y1.b.k(j5);
            iL2 = iM;
        } else {
            iL2 = y3.g.l(Math.round(y1.b.k(j5) * this.B), y1.b.m(j5), y1.b.k(j5));
            iK = iL2;
        }
        androidx.compose.ui.layout.l lVarF = oVar.F(y1.c.a(iN, iL, iL2, iK));
        return i.Z(iVar, lVarF.C0(), lVarF.s0(), null, new C0003a(lVarF), 4, null);
    }

    public final void w1(g gVar) {
        this.A = gVar;
    }

    public final void x1(float f5) {
        this.B = f5;
    }
}
