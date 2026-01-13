package androidx.compose.ui.layout;

import android.graphics.Rect;
import androidx.compose.ui.layout.l;
import d1.b0;
import d1.c2;
import d1.e0;
import i.j0;
import i.w0;
import i0.k;
import java.util.List;
import v.t1;
import v.v1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class t extends k.c implements b0, c2 {
    private int A = -1;
    private f B;
    private final u3.l C;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ l f418n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l lVar) {
            super(1);
            this.f418n = lVar;
        }

        public final void c(l.a aVar) {
            l.a.L(aVar, this.f418n, 0, 0, 0.0f, 4, null);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ f f420o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar) {
            super(1);
            this.f420o = fVar;
        }

        public final void c(b1.r rVar) {
            t tVar = t.this;
            tVar.B1(tVar.y1().d());
            if (t.this.z1() > 0) {
                long jD0 = rVar.s().d0();
                w0 w0VarJ = this.f420o.j();
                int i5 = (int) (jD0 >> 32);
                int i6 = (int) (jD0 & 4294967295L);
                y[] yVarArr = a0.f314b;
                int length = yVarArr.length;
                int i7 = 0;
                while (i7 < length) {
                    y yVar = yVarArr[i7];
                    Object objE = w0VarJ.e(yVar);
                    v3.n.b(objE);
                    b1.v vVar = (b1.v) objE;
                    b1.r rVar2 = rVar;
                    a0.f(rVar2, yVar.a(), vVar.a(), i5, i6);
                    if (vVar.g()) {
                        a0.f(rVar2, vVar.c(), vVar.d(), i5, i6);
                        a0.f(rVar2, vVar.e(), vVar.f(), i5, i6);
                    }
                    a0.f(rVar2, yVar.b(), vVar.b(), i5, i6);
                    i7++;
                    rVar = rVar2;
                }
                b1.r rVar3 = rVar;
                if (t.this.w1().g()) {
                    j0 j0VarW1 = t.this.w1();
                    t tVar2 = t.this;
                    Object[] objArr = j0VarW1.f2643a;
                    int i8 = j0VarW1.f2644b;
                    for (int i9 = 0; i9 < i8; i9++) {
                        v1 v1Var = (v1) objArr[i9];
                        n nVar = (n) tVar2.x1().get(i9);
                        Rect rect = (Rect) v1Var.getValue();
                        rVar3.y0(nVar.a(), rect.left);
                        rVar3.y0(nVar.d(), rect.top);
                        rVar3.y0(nVar.c(), rect.right);
                        rVar3.y0(nVar.b(), rect.bottom);
                    }
                }
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((b1.r) obj);
            return i3.x.f2830a;
        }
    }

    public t(f fVar) {
        this.B = fVar;
        this.C = new b(fVar);
    }

    public final void A1(f fVar) {
        if (this.B != fVar) {
            this.B = fVar;
            e0.c(this);
        }
    }

    public final void B1(int i5) {
        this.A = i5;
    }

    @Override // d1.c2
    public Object L() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // d1.b0
    public b1.q W(i iVar, b1.o oVar, long j5) {
        l lVarF = oVar.F(j5);
        return i.z0(iVar, lVarF.C0(), lVarF.s0(), null, this.C, new a(lVarF), 4, null);
    }

    public final j0 w1() {
        return this.B.h();
    }

    public final List x1() {
        return this.B.g();
    }

    public final t1 y1() {
        return this.B.i();
    }

    public final int z1() {
        return this.A;
    }
}
