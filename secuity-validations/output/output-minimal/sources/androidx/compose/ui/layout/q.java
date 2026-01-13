package androidx.compose.ui.layout;

import androidx.compose.ui.layout.l;
import d1.g0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class q extends g0.f {

    /* renamed from: b, reason: collision with root package name */
    public static final q f413b = new q();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ l f415n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l lVar) {
            super(1);
            this.f415n = lVar;
        }

        public final void c(l.a aVar) {
            l.a.W(aVar, this.f415n, 0, 0, 0.0f, null, 12, null);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ List f416n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List list) {
            super(1);
            this.f416n = list;
        }

        public final void c(l.a aVar) {
            List list = this.f416n;
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                l.a.W(aVar, (l) list.get(i5), 0, 0, 0.0f, null, 12, null);
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return i3.x.f2830a;
        }
    }

    private q() {
        super("Undefined intrinsics block and it is required");
    }

    @Override // b1.p
    public b1.q a(i iVar, List list, long j5) {
        int size = list.size();
        if (size == 0) {
            return i.Z(iVar, y1.b.n(j5), y1.b.m(j5), null, a.f414n, 4, null);
        }
        if (size == 1) {
            l lVarF = ((b1.o) list.get(0)).F(j5);
            return i.Z(iVar, y1.c.f(j5, lVarF.C0()), y1.c.e(j5, lVarF.s0()), null, new b(lVarF), 4, null);
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i5 = 0; i5 < size2; i5++) {
            l lVarF2 = ((b1.o) list.get(i5)).F(j5);
            iMax = Math.max(lVarF2.C0(), iMax);
            iMax2 = Math.max(lVarF2.s0(), iMax2);
            arrayList.add(lVarF2);
        }
        return i.Z(iVar, y1.c.f(j5, iMax), y1.c.e(j5, iMax2), null, new c(arrayList), 4, null);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final a f414n = new a();

        a() {
            super(1);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return i3.x.f2830a;
        }

        public final void c(l.a aVar) {
        }
    }
}
