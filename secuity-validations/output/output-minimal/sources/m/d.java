package m;

import androidx.compose.ui.layout.l;
import i3.x;
import java.util.List;
import v3.y;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class d implements b1.p {

    /* renamed from: a, reason: collision with root package name */
    private final i0.d f3443a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f3444b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.l f3446n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ b1.o f3447o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.i f3448p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f3449q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f3450r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ d f3451s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.layout.l lVar, b1.o oVar, androidx.compose.ui.layout.i iVar, int i5, int i6, d dVar) {
            super(1);
            this.f3446n = lVar;
            this.f3447o = oVar;
            this.f3448p = iVar;
            this.f3449q = i5;
            this.f3450r = i6;
            this.f3451s = dVar;
        }

        public final void c(l.a aVar) {
            m.c.h(aVar, this.f3446n, this.f3447o, this.f3448p.getLayoutDirection(), this.f3449q, this.f3450r, this.f3451s.f3443a);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.l[] f3452n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ List f3453o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.i f3454p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ y f3455q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ y f3456r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ d f3457s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.ui.layout.l[] lVarArr, List list, androidx.compose.ui.layout.i iVar, y yVar, y yVar2, d dVar) {
            super(1);
            this.f3452n = lVarArr;
            this.f3453o = list;
            this.f3454p = iVar;
            this.f3455q = yVar;
            this.f3456r = yVar2;
            this.f3457s = dVar;
        }

        public final void c(l.a aVar) {
            androidx.compose.ui.layout.l[] lVarArr = this.f3452n;
            List list = this.f3453o;
            androidx.compose.ui.layout.i iVar = this.f3454p;
            y yVar = this.f3455q;
            y yVar2 = this.f3456r;
            d dVar = this.f3457s;
            int length = lVarArr.length;
            int i5 = 0;
            int i6 = 0;
            while (i5 < length) {
                androidx.compose.ui.layout.l lVar = lVarArr[i5];
                v3.n.c(lVar, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                m.c.h(aVar, lVar, (b1.o) list.get(i6), iVar.getLayoutDirection(), yVar.f5626m, yVar2.f5626m, dVar.f3443a);
                i5++;
                i6++;
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return x.f2830a;
        }
    }

    public d(i0.d dVar, boolean z4) {
        this.f3443a = dVar;
        this.f3444b = z4;
    }

    @Override // b1.p
    public b1.q a(androidx.compose.ui.layout.i iVar, List list, long j5) {
        long j6;
        int iN;
        int iM;
        androidx.compose.ui.layout.l lVarF;
        if (list.isEmpty()) {
            return androidx.compose.ui.layout.i.Z(iVar, y1.b.n(j5), y1.b.m(j5), null, a.f3445n, 4, null);
        }
        if (this.f3444b) {
            j6 = j5;
        } else {
            j6 = j5;
            j5 = y1.b.d(j6, 0, 0, 0, 0, 10, null);
        }
        if (list.size() == 1) {
            b1.o oVar = (b1.o) list.get(0);
            if (m.c.f(oVar)) {
                iN = y1.b.n(j6);
                iM = y1.b.m(j6);
                lVarF = oVar.F(y1.b.f6116b.c(y1.b.n(j6), y1.b.m(j6)));
            } else {
                lVarF = oVar.F(j5);
                iN = Math.max(y1.b.n(j6), lVarF.C0());
                iM = Math.max(y1.b.m(j6), lVarF.s0());
            }
            int i5 = iN;
            int i6 = iM;
            return androidx.compose.ui.layout.i.Z(iVar, i5, i6, null, new b(lVarF, oVar, iVar, i5, i6, this), 4, null);
        }
        androidx.compose.ui.layout.l[] lVarArr = new androidx.compose.ui.layout.l[list.size()];
        y yVar = new y();
        yVar.f5626m = y1.b.n(j6);
        y yVar2 = new y();
        yVar2.f5626m = y1.b.m(j6);
        int size = list.size();
        boolean z4 = false;
        for (int i7 = 0; i7 < size; i7++) {
            b1.o oVar2 = (b1.o) list.get(i7);
            if (m.c.f(oVar2)) {
                z4 = true;
            } else {
                androidx.compose.ui.layout.l lVarF2 = oVar2.F(j5);
                lVarArr[i7] = lVarF2;
                yVar.f5626m = Math.max(yVar.f5626m, lVarF2.C0());
                yVar2.f5626m = Math.max(yVar2.f5626m, lVarF2.s0());
            }
        }
        if (z4) {
            int i8 = yVar.f5626m;
            int i9 = i8 != Integer.MAX_VALUE ? i8 : 0;
            int i10 = yVar2.f5626m;
            long jA = y1.c.a(i9, i8, i10 != Integer.MAX_VALUE ? i10 : 0, i10);
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                b1.o oVar3 = (b1.o) list.get(i11);
                if (m.c.f(oVar3)) {
                    lVarArr[i11] = oVar3.F(jA);
                }
            }
        }
        return androidx.compose.ui.layout.i.Z(iVar, yVar.f5626m, yVar2.f5626m, null, new c(lVarArr, list, iVar, yVar, yVar2, this), 4, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return v3.n.a(this.f3443a, dVar.f3443a) && this.f3444b == dVar.f3444b;
    }

    public int hashCode() {
        return (this.f3443a.hashCode() * 31) + Boolean.hashCode(this.f3444b);
    }

    public String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f3443a + ", propagateMinConstraints=" + this.f3444b + ')';
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final a f3445n = new a();

        a() {
            super(1);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return x.f2830a;
        }

        public final void c(l.a aVar) {
        }
    }
}
