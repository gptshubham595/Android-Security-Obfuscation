package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.l;
import b1.q;
import d1.b0;
import i0.k;
import i3.x;
import m.m;
import u3.l;
import v3.o;
import y1.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class c extends k.c implements b0 {
    private m A;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o implements l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.l f99n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ i f100o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ c f101p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.layout.l lVar, i iVar, c cVar) {
            super(1);
            this.f99n = lVar;
            this.f100o = iVar;
            this.f101p = cVar;
        }

        public final void c(l.a aVar) {
            l.a.L(aVar, this.f99n, this.f100o.o0(this.f101p.w1().d(this.f100o.getLayoutDirection())), this.f100o.o0(this.f101p.w1().c()), 0.0f, 4, null);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return x.f2830a;
        }
    }

    public c(m mVar) {
        this.A = mVar;
    }

    @Override // d1.b0
    public q W(i iVar, b1.o oVar, long j5) {
        float f5 = 0;
        if (h.d(this.A.d(iVar.getLayoutDirection()), h.e(f5)) < 0 || h.d(this.A.c(), h.e(f5)) < 0 || h.d(this.A.a(iVar.getLayoutDirection()), h.e(f5)) < 0 || h.d(this.A.b(), h.e(f5)) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int iO0 = iVar.o0(this.A.d(iVar.getLayoutDirection())) + iVar.o0(this.A.a(iVar.getLayoutDirection()));
        int iO02 = iVar.o0(this.A.c()) + iVar.o0(this.A.b());
        androidx.compose.ui.layout.l lVarF = oVar.F(y1.c.h(j5, -iO0, -iO02));
        return i.Z(iVar, y1.c.f(j5, lVarF.C0() + iO0), y1.c.e(j5, lVarF.s0() + iO02), null, new a(lVarF, iVar, this), 4, null);
    }

    public final m w1() {
        return this.A;
    }

    public final void x1(m mVar) {
        this.A = mVar;
    }
}
